"use strict";

const loginForm = document.getElementById("login-form");
const registerForm = document.getElementById("register-form");
const errorBox = document.getElementById("auth-error");

function showError(message) {
    errorBox.textContent = message;
    errorBox.hidden = false;
}

function clearError() {
    errorBox.hidden = true;
    errorBox.textContent = "";
}

document.getElementById("show-password")
    ?.addEventListener("change", event => {

        const type = event.target.checked ? "text" : "password";

        document.getElementById("password").type = type;

        const confirmPassword =
            document.getElementById("confirm-password");

        if (confirmPassword) {
            confirmPassword.type = type;
        }
    });

loginForm?.addEventListener("submit", async event => {

    event.preventDefault();
    clearError();

    const button = loginForm.querySelector("button[type=submit]");

    button.disabled = true;
    button.textContent = "Signing in...";

    try {
        await API.post("/api/auth/login", {
            email: document.getElementById("email").value.trim(),
            password: document.getElementById("password").value
        });

        window.location.href = "/";

    } catch (error) {
        showError(error.message);
    } finally {
        button.disabled = false;
        button.textContent = "Sign in →";
    }
});

registerForm?.addEventListener("submit", async event => {

    event.preventDefault();
    clearError();

    const email = document.getElementById("email")
        .value.trim().toLowerCase();

    const password = document.getElementById("password").value;

    const confirmPassword =
        document.getElementById("confirm-password").value;

    if (!email.endsWith("@bitsathy.ac.in")) {
        showError("Please use your BIT college email address.");
        return;
    }

    if (password !== confirmPassword) {
        showError("Passwords do not match.");
        return;
    }

    if (new TextEncoder().encode(password).length > 72) {
        showError("Password exceeds the maximum supported length.");
        return;
    }

    const button =
        registerForm.querySelector("button[type=submit]");

    button.disabled = true;
    button.textContent = "Creating account...";

    try {
        await API.post("/api/auth/register", {

            name: document.getElementById("name").value.trim(),

            rollNumber: document.getElementById("roll-number")
                .value.trim(),

            department: document.getElementById("department")
                .value.trim(),

            yearOfStudy: Number(
                document.getElementById("year").value
            ),

            email,
            password
        });

        await API.post("/api/auth/login", { email, password });

        window.location.href = "/";

    } catch (error) {
        showError(error.message);
    } finally {
        button.disabled = false;
        button.textContent = "Create account →";
    }
});
