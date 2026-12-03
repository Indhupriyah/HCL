class InvalidPriceException extends Exception {
    InvalidPriceException(String message) {
        super(message);
    }
}

public class Main {
    static void validatePrice(double price) throws InvalidPriceException {
        if (price <= 0) {
            throw new InvalidPriceException("Price must be greater than zero");
        }
        System.out.println("Valid price: Rs. " + price);
    }

    public static void main(String[] args) {
        try {
            validatePrice(250);
            validatePrice(-10);
        } catch (InvalidPriceException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Price validation completed");
        }
    }
}
