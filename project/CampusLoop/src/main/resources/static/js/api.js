"use strict";

const API = {

    async csrf() {
        const response = await fetch("/api/auth/csrf", {
            credentials: "same-origin",
            cache: "no-store"
        });

        if (!response.ok) {
            throw new Error("Unable to initialize security token.");
        }

        return response.json();
    },

    async request(path, options = {}) {

        const method = (options.method || "GET").toUpperCase();
        const headers = new Headers(options.headers || {});

        let body = options.body;

        if (!["GET", "HEAD", "OPTIONS"].includes(method)) {
            const csrf = await this.csrf();
            headers.set(csrf.headerName, csrf.token);
        }

        if (body !== undefined &&
            body !== null &&
            !(body instanceof FormData)) {

            headers.set("Content-Type", "application/json");

            if (typeof body !== "string") {
                body = JSON.stringify(body);
            }
        }

        let response;

        try {
            response = await fetch(path, {
                ...options,
                method,
                headers,
                body,
                credentials: "same-origin",
                cache: "no-store"
            });
        } catch {
            throw new Error(
                "Cannot connect to CampusLoop. Is Spring Boot running?"
            );
        }

        const text = await response.text();

        let data = null;

        if (text) {
            try {
                data = JSON.parse(text);
            } catch {
                data = text;
            }
        }

        if (!response.ok) {

            const messages = {
                400: "Please check the information you entered.",
                401: "Invalid login or session expired.",
                403: "You do not have permission for this action.",
                404: "The requested item was not found.",
                409: "This action conflicts with the current record.",
                413: "The uploaded file is too large.",
                500: "A server error occurred. Check the Spring Boot terminal."
            };

            let message = messages[response.status] ||
                          "Request failed: " + response.status;

            if (data && typeof data === "object") {
                if (data.detail && data.detail !== "No message available") {
                    message = data.detail;
                } else if (data.message &&
                           data.message !== "No message available") {
                    message = data.message;
                }
            }

            const error = new Error(message);
            error.status = response.status;
            throw error;
        }

        return data;
    },

    get(path) {
        return this.request(path);
    },

    post(path, body) {
        return this.request(path, { method: "POST", body });
    },

    put(path, body) {
        return this.request(path, { method: "PUT", body });
    },

    delete(path) {
        return this.request(path, { method: "DELETE" });
    }
};
