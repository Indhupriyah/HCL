"use strict";

const $ = id => document.getElementById(id);

let currentUser = null;
let categories = [];
let currentPage = "marketplace";
let productPage = 0;
let requestTab = "incoming";
let previewUrl = null;
let toastTimer;
let marketplaceSequence = 0;

const pageSize = 12;

const money = value => new Intl.NumberFormat("en-IN", {
    style: "currency",
    currency: "INR",
    maximumFractionDigits: 2
}).format(Number(value || 0));

function escapeHtml(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

const e = escapeHtml;

function readable(value) {
    return String(value || "")
        .toLowerCase()
        .replaceAll("_", " ")
        .replace(/\b\w/g, char => char.toUpperCase());
}

function dateText(value) {
    if (!value) return "—";

    const date = new Date(value);

    return Number.isNaN(date.getTime())
        ? "—"
        : date.toLocaleDateString("en-IN", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });
}

function notify(message, error = false) {

    clearTimeout(toastTimer);

    $("toast").textContent = message;
    $("toast").className = error ? "toast error" : "toast";
    $("toast").hidden = false;

    toastTimer = setTimeout(() => {
        $("toast").hidden = true;
    }, 5000);
}

function handleError(error) {

    if (error.status === 401 && currentUser) {
        window.location.href = "/login.html";
        return;
    }

    notify(error.message || "Something went wrong.", true);
}

function emptyState(title, message, icon = "📦") {
    return `
        <div class="empty-state">
            <span>${icon}</span>
            <h3>${e(title)}</h3>
            <p>${e(message)}</p>
        </div>
    `;
}

function badge(status) {
    return `
        <span class="badge badge-${e(String(status).toLowerCase())}">
            ${e(readable(status))}
        </span>
    `;
}

function categoryIcon(name) {

    const text = String(name || "").toLowerCase();

    if (text.includes("book")) return "��";
    if (text.includes("electronic")) return "��";
    if (text.includes("hostel")) return "🛏️";
    if (text.includes("clothing")) return "👕";
    if (text.includes("sport")) return "🏸";
    if (text.includes("stationery")) return "✏️";
    if (text.includes("lab")) return "🔬";
    if (text.includes("cycle")) return "🚲";

    return "📦";
}

function imageMarkup(product) {

    const url = product.imageUrl || "";

    if (/^\/uploads\/[a-zA-Z0-9._-]+$/.test(url)) {
        return `
            <img class="product-image"
                 src="${e(url)}"
                 alt="${e(product.title || product.productTitle)}"
                 loading="lazy">
        `;
    }

    return `
        <div class="product-image image-placeholder">
            ${categoryIcon(product.categoryName)}
        </div>
    `;
}

function isOwner(product) {
    return Number(product.sellerId) ===
           Number(currentUser?.studentId);
}

// ==========================================
// INITIALIZATION
// ==========================================

async function initialize() {

    try {
        currentUser = await API.get("/api/auth/me");

    } catch (error) {

        if (error.status !== 401 && error.status !== 403) {
            notify(error.message, true);
        }

        $("landing").hidden = false;
        return;
    }

    if (!currentUser) {
        $("landing").hidden = false;
        return;
    }

    $("guest-actions").hidden = true;
    $("student-actions").hidden = false;
    $("main-nav").hidden = false;

    $("avatar").textContent =
        (currentUser.name || "S").charAt(0).toUpperCase();

    try {
        await loadCategories();
    } catch (error) {
        handleError(error);
    }

    await navigate("marketplace");
}

// ==========================================
// NAVIGATION
// ==========================================

async function navigate(page, editProduct = null) {

    if (!currentUser) {
        window.location.href = "/login.html";
        return;
    }

    currentPage = page;

    $("landing").hidden = true;

    document.querySelectorAll(".page").forEach(section => {
        section.hidden = section.id !== page;
    });

    document.querySelectorAll(".navigation button")
        .forEach(button => {
            button.classList.toggle(
                "active",
                button.dataset.page === page
            );
        });

    window.scrollTo({ top: 0, behavior: "smooth" });

    try {

        if (page === "marketplace") {
            await loadProducts();
        }

        if (page === "listings") {
            await loadMyListings();
        }

        if (page === "sell") {
            prepareProductForm(editProduct);
        }

        if (page === "requests") {
            await loadRequests();
        }

        if (page === "exchanges") {
            await loadExchanges();
        }

        if (page === "profile") {
            renderProfile();
        }

    } catch (error) {
        handleError(error);
    }
}

// ==========================================
// CATEGORIES
// ==========================================

async function loadCategories() {

    categories = await API.get("/api/categories");

    $("category-filter").innerHTML =
        '<option value="">All categories</option>' +
        categories.map(category => `
            <option value="${Number(category.categoryId)}">
                ${e(category.categoryName)}
            </option>
        `).join("");

    $("product-category").innerHTML =
        '<option value="">Select category</option>' +
        categories.map(category => `
            <option value="${Number(category.categoryId)}">
                ${e(category.categoryName)}
            </option>
        `).join("");

    $("category-grid").innerHTML = categories.map(category => `
        <button class="category-card"
                data-category="${Number(category.categoryId)}">
            <span class="category-icon">
                ${categoryIcon(category.categoryName)}
            </span>
            ${e(category.categoryName)}
        </button>
    `).join("");
}

// ==========================================
// MARKETPLACE
// ==========================================

async function loadProducts() {

    const sequence = ++marketplaceSequence;

    const params = new URLSearchParams({
        page: String(productPage),
        size: String(pageSize)
    });

    const fields = {
        search: $("search").value.trim(),
        categoryId: $("category-filter").value,
        condition: $("condition-filter").value,
        minPrice: $("min-price").value,
        maxPrice: $("max-price").value
    };

    if (fields.minPrice !== "" &&
        fields.maxPrice !== "" &&
        Number(fields.minPrice) > Number(fields.maxPrice)) {

        throw new Error("Minimum price cannot exceed maximum price.");
    }

    Object.entries(fields).forEach(([key, value]) => {
        if (value !== "") params.set(key, value);
    });

    $("product-grid").innerHTML =
        '<p class="muted">Loading products...</p>';

    const products = await API.get(
        "/api/products?" + params.toString()
    );

    if (sequence !== marketplaceSequence) return;

    $("result-count").textContent =
        products.length + " listings on this page";

    $("product-grid").innerHTML = products.length
        ? products.map(product => productCard(product)).join("")
        : emptyState(
            "No products found",
            "Try different filters or create a new listing."
        );

    $("page-number").textContent = "Page " + (productPage + 1);
    $("prev-page").disabled = productPage === 0;
    $("next-page").disabled = products.length < pageSize;

    document.querySelectorAll("[data-category]")
        .forEach(button => {
            button.classList.toggle(
                "active",
                button.dataset.category === fields.categoryId
            );
        });
}

function productCard(product, listing = false) {

    const id = Number(product.productId);

    const editable = product.status === "AVAILABLE";

    return `
        <article class="product-card">
            ${imageMarkup(product)}

            <div class="product-info">

                <div class="product-meta">
                    ${e(product.categoryName)}
                </div>

                <h3>${e(product.title)}</h3>

                <span class="price">${money(product.price)}</span>

                ${product.originalPrice != null &&
                  Number(product.originalPrice) > Number(product.price)
                    ? `<span class="original-price">
                         ${money(product.originalPrice)}
                       </span>`
                    : ""}

                <p class="product-meta">
                    ${e(readable(product.productCondition))}
                    · ${e(product.pickupLocation)}
                </p>

                ${badge(product.status)}

                <div class="product-bottom">

                    ${listing ? `
                        <div class="card-actions">
                            <button class="btn btn-outline btn-small"
                                    data-view="${id}">
                                View
                            </button>

                            ${editable ? `
                                <button class="btn btn-outline btn-small"
                                        data-edit="${id}">
                                    Edit
                                </button>

                                <button class="btn btn-danger btn-small"
                                        data-delete="${id}">
                                    Remove
                                </button>
                            ` : ""}
                        </div>
                    ` : `
                        <button class="btn btn-primary full-btn"
                                data-view="${id}">
                            View details →
                        </button>
                    `}
                </div>
            </div>
        </article>
    `;
}

// ==========================================
// PRODUCT DETAILS
// ==========================================

async function showProduct(id) {

    const product = await API.get("/api/products/" + id);

    const ownProduct = isOwner(product);

    $("product-detail").innerHTML = `
        <div class="detail-layout">

            <div>${imageMarkup(product)}</div>

            <div>
                <span class="kicker">${e(product.categoryName)}</span>
                <h2>${e(product.title)}</h2>

                <div class="price">${money(product.price)}</div>

                ${badge(product.status)}

                <div class="details-grid">
                    <div class="detail-item">
                        <small>Condition</small>
                        ${e(readable(product.productCondition))}
                    </div>
                    <div class="detail-item">
                        <small>Seller</small>
                        ${e(product.sellerName)}
                    </div>
                    <div class="detail-item full">
                        <small>Pickup location</small>
                        ${e(product.pickupLocation)}
                    </div>
                </div>
            </div>
        </div>

        <h3 style="margin-top:24px">About this item</h3>

        <p class="description">${e(product.description)}</p>

        ${ownProduct
            ? '<div class="notice">This is your own listing.</div>'
            : product.status === "AVAILABLE"
                ? `
                    <label class="field">
                        Message to seller (optional)
                        <textarea id="purchase-message"
                                  maxlength="500" rows="3"
                                  placeholder="Hi! I am interested in this item."></textarea>
                    </label>

                    <button class="btn btn-primary full-btn"
                            style="margin-top:16px"
                            data-purchase="${Number(product.productId)}">
                        Send purchase request
                    </button>

                    <p class="muted" style="margin-top:10px">
                        Payment and item exchange take place offline.
                    </p>
                `
                : '<div class="notice">This product is not available.</div>'
        }
    `;

    if (!$("product-dialog").open) {
        $("product-dialog").showModal();
    }
}

async function sendPurchaseRequest(id) {

    await API.post("/api/requests", {
        productId: id,
        message: $("purchase-message")?.value.trim() || ""
    });

    $("product-dialog").close();

    notify("Purchase request sent successfully.");

    requestTab = "outgoing";

    await navigate("requests");
}

// ==========================================
// CREATE AND EDIT LISTINGS
// ==========================================

function prepareProductForm(product = null) {

    $("product-form").reset();
    $("edit-id").value = "";
    $("image-preview").hidden = true;
    $("image-preview").removeAttribute("src");

    if (previewUrl) {
        URL.revokeObjectURL(previewUrl);
        previewUrl = null;
    }

    $("sell-heading").textContent =
        product ? "Edit your listing" : "Sell an item";

    $("publish-button").textContent =
        product ? "Save changes" : "Publish listing";

    if (!product) return;

    $("edit-id").value = product.productId;
    $("product-title").value = product.title;
    $("product-category").value = product.categoryId;
    $("product-condition").value = product.productCondition;
    $("product-price").value = product.price;
    $("original-price").value = product.originalPrice ?? "";
    $("product-description").value = product.description;
    $("pickup-location").value = product.pickupLocation;

    if (/^\/uploads\/[a-zA-Z0-9._-]+$/.test(product.imageUrl || "")) {
        $("image-preview").src = product.imageUrl;
        $("image-preview").hidden = false;
    }
}

function validateImage(file) {

    if (!file) return;

    if (!["image/jpeg", "image/png"].includes(file.type)) {
        throw new Error("Please select a JPG or PNG image.");
    }

    if (file.size > 5 * 1024 * 1024) {
        throw new Error("Image must be smaller than 5 MB.");
    }
}

async function saveProduct(event) {

    event.preventDefault();

    const button = $("publish-button");
    const id = $("edit-id").value;

    const file = $("product-image").files[0];

    const payload = {
        title: $("product-title").value.trim(),
        description: $("product-description").value.trim(),
        price: Number($("product-price").value),

        originalPrice: $("original-price").value === ""
            ? null
            : Number($("original-price").value),

        categoryId: Number($("product-category").value),

        productCondition: $("product-condition").value,

        pickupLocation: $("pickup-location").value.trim()
    };

    button.disabled = true;
    button.textContent = "Saving...";

    try {

        validateImage(file);

        if (payload.originalPrice !== null &&
            payload.originalPrice < payload.price) {

            throw new Error(
                "Original price must be greater than or equal to selling price."
            );
        }

        const product = id
            ? await API.put("/api/products/" + id, payload)
            : await API.post("/api/products", payload);

        // Preserve the saved product ID if image upload fails.
        $("edit-id").value = product.productId;
        $("sell-heading").textContent = "Edit your listing";

        if (file) {

            const formData = new FormData();
            formData.append("file", file);

            try {
                await API.post(
                    "/api/products/" + product.productId + "/image",
                    formData
                );
            } catch (error) {
                notify(
                    "Listing saved, but image upload failed: " +
                    error.message +
                    " Select an image and save again.",
                    true
                );
                return;
            }
        }

        notify(id
            ? "Listing updated successfully."
            : "Your listing has been published!");

        await navigate("listings");

    } catch (error) {
        handleError(error);
    } finally {
        button.disabled = false;
        button.textContent = $("edit-id").value
            ? "Save changes"
            : "Publish listing";
    }
}

async function loadMyListings() {

    $("my-listings").innerHTML =
        '<p class="muted">Loading your listings...</p>';

    const products = await API.get("/api/products/my");

    $("my-listings").innerHTML = products.length
        ? products.map(product => productCard(product, true)).join("")
        : emptyState(
            "No listings yet",
            "Use Sell an item to create your first listing."
        );
}

async function editListing(id) {

    const product = await API.get("/api/products/" + id);

    if (!isOwner(product)) {
        throw new Error("You can only edit your own listings.");
    }

    await navigate("sell", product);
}

async function deleteListing(id) {

    if (!window.confirm("Remove this listing from CampusLoop?")) {
        return;
    }

    await API.delete("/api/products/" + id);

    notify("Listing removed.");

    await loadMyListings();
}

// ==========================================
// PURCHASE REQUESTS
// ==========================================

async function loadRequests() {

    const tab = requestTab;

    $("incoming-tab").classList.toggle(
        "active", tab === "incoming"
    );

    $("outgoing-tab").classList.toggle(
        "active", tab === "outgoing"
    );

    $("request-list").innerHTML =
        '<p class="muted">Loading requests...</p>';

    const requests = await API.get("/api/requests/" + tab);

    if (tab !== requestTab) return;

    $("request-list").innerHTML = requests.length
        ? requests.map(request => requestCard(request, tab)).join("")
        : emptyState(
            "No " + tab + " requests",
            "Purchase requests will appear here.",
            "🤝"
        );
}

function requestCard(request, tab) {

    const id = Number(request.requestId);
    const incoming = tab === "incoming";
    const pending = request.status === "PENDING";

    let actions = "";

    if (pending && incoming) {

        actions = `
            <button class="btn btn-primary btn-small"
                    data-request-action="accept"
                    data-id="${id}"
                    ${request.productStatus !== "AVAILABLE"
                        ? "disabled" : ""}>
                Accept & reserve
            </button>

            <button class="btn btn-danger btn-small"
                    data-request-action="reject"
                    data-id="${id}">
                Reject
            </button>
        `;

    } else if (pending) {

        actions = `
            <button class="btn btn-outline btn-small"
                    data-request-action="cancel"
                    data-id="${id}">
                Cancel request
            </button>
        `;

    } else if (request.status === "ACCEPTED") {

        actions = `
            <button class="btn btn-primary btn-small"
                    data-page="exchanges">
                View exchange →
            </button>
        `;
    }

    return `
        <article class="record-card">
            <div class="record-heading">
                <div>
                    <span class="kicker">REQUEST #${id}</span>
                    <h3>${e(request.productTitle)}</h3>
                    <p class="muted">${dateText(request.createdAt)}</p>
                </div>

                ${badge(request.status)}
            </div>

            <p>
                ${incoming ? "Buyer" : "Seller"}:
                <strong>
                    ${e(incoming ? request.buyerName : request.sellerName)}
                </strong>
            </p>

            <p>Current listing price:
                <strong>${money(request.price)}</strong>
            </p>

            <p>Product status: ${badge(request.productStatus)}</p>

            ${request.message
                ? `<div class="detail-item">
                     <small>Message</small>
                     ${e(request.message)}
                   </div>`
                : ""}

            <div class="card-actions">${actions}</div>
        </article>
    `;
}

async function requestAction(id, action) {

    if (action === "accept") {

        const confirmed = window.confirm(
            "Accept this request? The item will be reserved " +
            "and other pending requests will be rejected."
        );

        if (!confirmed) return;

    } else {

        if (!window.confirm("Confirm " + action + "?")) return;
    }

    await API.post("/api/requests/" + id + "/" + action);

    notify("Request " + (
        action === "accept" ? "accepted."
        : action === "reject" ? "rejected."
        : "cancelled."
    ));

    if (action === "accept") {
        await navigate("exchanges");
    } else {
        await loadRequests();
    }
}

// ==========================================
// OFFLINE EXCHANGES
// ==========================================

async function loadExchanges() {

    $("exchange-list").innerHTML =
        '<p class="muted">Loading exchanges...</p>';

    const exchanges = await API.get("/api/exchanges/my");

    $("exchange-list").innerHTML = exchanges.length
        ? exchanges.map(exchange => exchangeCard(exchange)).join("")
        : emptyState(
            "No exchanges yet",
            "Accepted purchase requests will appear here.",
            "🤝"
        );
}

function exchangeCard(exchange) {

    const id = Number(exchange.exchangeId);

    const buyer = Number(exchange.buyerId) ===
                  Number(currentUser.studentId);

    const alreadyConfirmed = buyer
        ? exchange.buyerConfirmed
        : exchange.sellerConfirmed;

    const pending = exchange.status === "PENDING";

    return `
        <article class="record-card">

            <div class="record-heading">
                <div>
                    <span class="kicker">
                        EXCHANGE #${id} · ${buyer ? "BUYING" : "SELLING"}
                    </span>
                    <h3>${e(exchange.productTitle)}</h3>
                </div>
                ${badge(exchange.status)}
            </div>

            <div class="price">${money(exchange.agreedPrice)}</div>

            <div class="details-grid">
                <div class="detail-item">
                    <small>${buyer ? "Seller" : "Buyer"}</small>
                    ${e(buyer ? exchange.sellerName : exchange.buyerName)}
                </div>

                <div class="detail-item">
                    <small>College email</small>
                    ${e(buyer ? exchange.sellerEmail : exchange.buyerEmail)}
                </div>

                <div class="detail-item">
                    <small>Pickup location</small>
                    ${e(exchange.pickupLocation)}
                </div>

                <div class="detail-item">
                    <small>Created on</small>
                    ${dateText(exchange.createdAt)}
                </div>
            </div>

            <div class="confirmation">

                <span class="${exchange.buyerConfirmed ? "confirmed" : ""}">
                    ${exchange.buyerConfirmed ? "✓" : "○"}
                    Buyer ${exchange.buyerConfirmed ? "confirmed" : "pending"}
                </span>

                <span class="${exchange.sellerConfirmed ? "confirmed" : ""}">
                    ${exchange.sellerConfirmed ? "✓" : "○"}
                    Seller ${exchange.sellerConfirmed ? "confirmed" : "pending"}
                </span>
            </div>

            ${exchange.status === "COMPLETED"
                ? `<div class="notice">
                    Exchange completed on ${dateText(exchange.completedAt)}.
                   </div>`
                : ""}

            <div class="card-actions">

                ${pending && !alreadyConfirmed ? `
                    <button class="btn btn-primary"
                            data-confirm-exchange="${id}">
                        Confirm exchange
                    </button>
                ` : ""}

                ${pending &&
                  !exchange.buyerConfirmed &&
                  !exchange.sellerConfirmed ? `
                    <button class="btn btn-danger"
                            data-cancel-exchange="${Number(exchange.requestId)}">
                        Cancel reservation
                    </button>
                ` : ""}

                <button class="btn btn-outline"
                        data-refresh-exchange="${id}">
                    Refresh status
                </button>

            </div>
        </article>
    `;
}

async function confirmExchange(id) {

    if (!window.confirm(
        "Confirm only if you have completed your part " +
        "of the offline exchange. Continue?"
    )) return;

    const exchange = await API.post(
        "/api/exchanges/" + id + "/confirm"
    );

    notify(exchange.status === "COMPLETED"
        ? "Exchange completed! The product is now sold."
        : "Confirmation recorded. Waiting for the other student.");

    await loadExchanges();
}

async function cancelExchange(requestId) {

    if (!window.confirm(
        "Cancel this reservation? The product will become available again."
    )) return;

    await API.post("/api/requests/" + requestId + "/cancel");

    notify("Reservation cancelled.");

    await loadExchanges();
}

// ==========================================
// PROFILE AND LOGOUT
// ==========================================

function renderProfile() {

    $("profile-content").innerHTML = `

        <div class="avatar" style="
            display:grid;
            place-items:center;
            width:72px;
            height:72px;
            font-size:30px;
            margin-bottom:18px">

            ${e((currentUser.name || "S").charAt(0).toUpperCase())}

        </div>

        <h2>${e(currentUser.name)}</h2>

        <div class="details-grid">

            <div class="detail-item full">
                <small>College email</small>
                ${e(currentUser.email)}
            </div>

            <div class="detail-item">
                <small>Student ID</small>
                ${e(currentUser.studentId)}
            </div>

            <div class="detail-item">
                <small>Account role</small>
                ${e(readable(currentUser.role))}
            </div>

            <div class="detail-item full">
                <small>Email verification</small>
                ${currentUser.emailVerified
                    ? "Verified"
                    : "Not verified — local demo account"}
            </div>
        </div>

        <button class="btn btn-danger" id="logout-button">
            Sign out
        </button>
    `;
}

async function logout() {

    await API.post("/api/auth/logout");

    currentUser = null;

    window.location.href = "/login.html";
}

// ==========================================
// EVENT HANDLERS
// ==========================================

document.addEventListener("click", async event => {

    const button = event.target.closest("button");

    if (!button || button.disabled) return;

    const data = button.dataset;

    try {

        button.disabled = true;

        if (data.page) {
            await navigate(data.page);
        }

        if (data.category) {

            $("category-filter").value = data.category;
            productPage = 0;

            await loadProducts();

            $("filter-form").scrollIntoView({
                behavior: "smooth",
                block: "center"
            });
        }

        if (data.view) {
            await showProduct(Number(data.view));
        }

        if (data.edit) {
            await editListing(Number(data.edit));
        }

        if (data.delete) {
            await deleteListing(Number(data.delete));
        }

        if (data.purchase) {
            await sendPurchaseRequest(Number(data.purchase));
        }

        if (data.requestTab) {
            requestTab = data.requestTab;
            await loadRequests();
        }

        if (data.requestAction) {
            await requestAction(
                Number(data.id),
                data.requestAction
            );
        }

        if (data.confirmExchange) {
            await confirmExchange(Number(data.confirmExchange));
        }

        if (data.cancelExchange) {
            await cancelExchange(Number(data.cancelExchange));
        }

        if (data.refreshExchange) {

            const exchange = await API.get(
                "/api/exchanges/" + Number(data.refreshExchange)
            );

            button.closest(".record-card").outerHTML =
                exchangeCard(exchange);

            notify("Exchange status refreshed.");
        }

        if (button.id === "logout-button") {
            await logout();
        }

    } catch (error) {
        handleError(error);
    } finally {

        // Pagination state is controlled by loadProducts.
        if (!["prev-page", "next-page"].includes(button.id)) {
            button.disabled = false;
        }
    }
});

$("hero-search").addEventListener("submit", async event => {

    event.preventDefault();

    $("search").value = $("hero-search-input").value;
    productPage = 0;

    try {
        await loadProducts();
        $("filter-form").scrollIntoView({ behavior: "smooth" });
    } catch (error) {
        handleError(error);
    }
});

$("filter-form").addEventListener("submit", async event => {

    event.preventDefault();
    productPage = 0;

    try {
        await loadProducts();
    } catch (error) {
        handleError(error);
    }
});

$("clear-filters").addEventListener("click", async () => {

    $("filter-form").reset();
    $("hero-search-input").value = "";
    productPage = 0;

    try {
        await loadProducts();
    } catch (error) {
        handleError(error);
    }
});

$("prev-page").addEventListener("click", async () => {

    if (productPage === 0) return;

    productPage--;

    try {
        await loadProducts();
    } catch (error) {
        productPage++;
        handleError(error);
    }
});

$("next-page").addEventListener("click", async () => {

    productPage++;

    try {
        await loadProducts();
    } catch (error) {
        productPage--;
        handleError(error);
    }
});

$("product-form").addEventListener("submit", saveProduct);

$("product-image").addEventListener("change", event => {

    const file = event.target.files[0];

    if (previewUrl) {
        URL.revokeObjectURL(previewUrl);
        previewUrl = null;
    }

    $("image-preview").hidden = true;

    if (!file) return;

    try {
        validateImage(file);

        previewUrl = URL.createObjectURL(file);

        $("image-preview").src = previewUrl;
        $("image-preview").hidden = false;

    } catch (error) {
        event.target.value = "";
        handleError(error);
    }
});

$("close-dialog").addEventListener("click", () => {
    $("product-dialog").close();
});

initialize();
