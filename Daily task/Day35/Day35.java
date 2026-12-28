// Day 35 - Example service method for AI-generated test review

import java.util.Objects;

class EmailService {
    private final EmailGateway emailGateway;

    EmailService(EmailGateway emailGateway) {
        this.emailGateway = Objects.requireNonNull(emailGateway);
    }

    boolean sendWelcomeEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("A valid email is required");
        }

        return emailGateway.send(email, "Welcome to our application");
    }
}

interface EmailGateway {
    boolean send(String recipient, String message);
}

// Mockito test ideas to ask Copilot to generate:
// - Valid email: stub gateway.send(...) to return true and assert true.
// - Gateway failure: stub gateway.send(...) to return false and assert false.
// - Invalid email: assert IllegalArgumentException and verify the gateway was not called.
// - Verify the exact recipient and message passed to the gateway.
//
// Review AI-generated tests to ensure the stubbing arguments match the
// production call and that invalid input does not trigger an email send.
