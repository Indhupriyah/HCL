import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

// Day 38 - SOLID principles and common design patterns
public class Day38 {

    public static void main(String[] args) {
        // Strategy pattern: switch algorithms without changing the caller.
        ShippingService shipping = new ShippingService(new StandardShipping());
        System.out.println("Standard shipping: " + shipping.cost(2));
        shipping.setStrategy(new ExpressShipping());
        System.out.println("Express shipping: " + shipping.cost(2));

        // Factory pattern: centralize object creation.
        Notification notification = NotificationFactory.create("email");
        notification.send("Order confirmed");

        // Adapter pattern: make a vendor API fit the application's interface.
        PaymentGateway gateway = new VendorPaymentAdapter(new VendorPaymentSdk());
        gateway.pay(500);

        // Repository pattern: service uses an abstraction for data access.
        StudentRepository repository = new InMemoryStudentRepository();
        repository.save(101, "Anu");
        System.out.println("Student: " + repository.findById(101));

        // Builder pattern: readable construction with optional fields.
        Report report = new Report.Builder("Monthly Sales")
                .author("Admin")
                .includeCharts(true)
                .build();
        System.out.println("Report: " + report.title + ", charts=" + report.includeCharts);

        // Singleton pattern: one shared instance.
        System.out.println("Same singleton instance: " +
                (AppSettings.getInstance() == AppSettings.getInstance()));
    }

    // SRP: this class validates only; persistence and notification are separate.
    static class OrderValidator {
        boolean isValid(String orderId) {
            return orderId != null && !orderId.isBlank();
        }
    }

    // OCP + DIP: checkout depends on a payment abstraction.
    interface PaymentMethod {
        void pay(double amount);
    }

    static class CardPayment implements PaymentMethod {
        public void pay(double amount) {
            System.out.println("Card payment processed: " + amount);
        }
    }

    static class CheckoutService {
        private final PaymentMethod paymentMethod;

        CheckoutService(PaymentMethod paymentMethod) {
            this.paymentMethod = Objects.requireNonNull(paymentMethod);
        }

        void checkout(double amount) {
            paymentMethod.pay(amount);
        }
    }

    // LSP: both strategies honor the same contract and accept positive weights.
    interface ShippingStrategy {
        double calculate(double weightKg);
    }

    static class StandardShipping implements ShippingStrategy {
        public double calculate(double weightKg) {
            if (weightKg <= 0) throw new IllegalArgumentException("Weight must be positive");
            return 40 + weightKg * 10;
        }
    }

    static class ExpressShipping implements ShippingStrategy {
        public double calculate(double weightKg) {
            if (weightKg <= 0) throw new IllegalArgumentException("Weight must be positive");
            return 80 + weightKg * 20;
        }
    }

    static class ShippingService {
        private ShippingStrategy strategy;

        ShippingService(ShippingStrategy strategy) {
            this.strategy = Objects.requireNonNull(strategy);
        }

        void setStrategy(ShippingStrategy strategy) {
            this.strategy = Objects.requireNonNull(strategy);
        }

        double cost(double weightKg) {
            return strategy.calculate(weightKg);
        }
    }

    // ISP: focused interfaces prevent classes implementing unrelated operations.
    interface Printable {
        void print();
    }

    interface Scannable {
        void scan();
    }

    static class OfficePrinter implements Printable, Scannable {
        public void print() { System.out.println("Printing document"); }
        public void scan() { System.out.println("Scanning document"); }
    }

    // Factory pattern.
    interface Notification {
        void send(String message);
    }

    static class EmailNotification implements Notification {
        public void send(String message) {
            System.out.println("Email: " + message);
        }
    }

    static class SmsNotification implements Notification {
        public void send(String message) {
            System.out.println("SMS: " + message);
        }
    }

    static class NotificationFactory {
        static Notification create(String type) {
            if ("email".equalsIgnoreCase(type)) return new EmailNotification();
            if ("sms".equalsIgnoreCase(type)) return new SmsNotification();
            throw new IllegalArgumentException("Unsupported notification type");
        }
    }

    // Adapter pattern.
    interface PaymentGateway {
        void pay(double amount);
    }

    static class VendorPaymentSdk {
        void makeVendorPaymentInRupees(double amount) {
            System.out.println("Vendor SDK payment: Rs." + amount);
        }
    }

    static class VendorPaymentAdapter implements PaymentGateway {
        private final VendorPaymentSdk sdk;

        VendorPaymentAdapter(VendorPaymentSdk sdk) {
            this.sdk = sdk;
        }

        public void pay(double amount) {
            sdk.makeVendorPaymentInRupees(amount);
        }
    }

    // Repository pattern.
    interface StudentRepository {
        void save(int id, String name);
        String findById(int id);
    }

    static class InMemoryStudentRepository implements StudentRepository {
        private final Map<Integer, String> students = new HashMap<>();

        public void save(int id, String name) {
            students.put(id, name);
        }

        public String findById(int id) {
            return students.get(id);
        }
    }

    // Builder pattern.
    static class Report {
        final String title;
        final String author;
        final boolean includeCharts;

        private Report(Builder builder) {
            this.title = builder.title;
            this.author = builder.author;
            this.includeCharts = builder.includeCharts;
        }

        static class Builder {
            private final String title;
            private String author = "Unknown";
            private boolean includeCharts;

            Builder(String title) {
                if (title == null || title.isBlank()) {
                    throw new IllegalArgumentException("Title is required");
                }
                this.title = title;
            }

            Builder author(String author) {
                this.author = author;
                return this;
            }

            Builder includeCharts(boolean includeCharts) {
                this.includeCharts = includeCharts;
                return this;
            }

            Report build() {
                return new Report(this);
            }
        }
    }

    // Singleton pattern.
    static class AppSettings {
        private static final AppSettings INSTANCE = new AppSettings();

        private AppSettings() { }

        static AppSettings getInstance() {
            return INSTANCE;
        }
    }
}
