# Day 38 - Design Patterns and SOLID Output

## Sample output

```text
Standard shipping: 60.0
Express shipping: 120.0
Email: Order confirmed
Vendor SDK payment: Rs.500.0
Student: Anu
Report: Monthly Sales, charts=true
Same singleton instance: true
```

## Concept mapping

| Concept | Example in Day38.java |
|---|---|
| SRP | OrderValidator handles validation only |
| OCP | CheckoutService works with PaymentMethod implementations |
| LSP | StandardShipping and ExpressShipping honor ShippingStrategy |
| ISP | Printable and Scannable are separate focused interfaces |
| DIP | CheckoutService receives PaymentMethod through its constructor |
| Strategy | ShippingService switches shipping algorithms |
| Factory | NotificationFactory creates EmailNotification or SmsNotification |
| Adapter | VendorPaymentAdapter wraps VendorPaymentSdk |
| Repository | StudentRepository hides in-memory storage |
| Builder | Report.Builder creates a report with optional fields |
| Singleton | AppSettings provides one shared instance |

## Conclusion
SOLID principles help organize responsibilities and dependencies. Patterns such as Strategy, Factory, Adapter, Repository, Builder, and Singleton solve different design problems. They should be used only when they improve clarity or flexibility.
