# Design sketches and class relationships

## Refactored order workflow

~~~text
                 +----------------------+
                 | OrderApplication     |
                 | Service              |
                 +----------+-----------+
                            |
             +--------------+--------------+
             |                             |
             v                             v
   +-------------------+        +----------------------+
   | OrderRepository   |        | NotificationSender   |
   | (interface)       |        | (interface)          |
   +---------+---------+        +----------+-----------+
             ^                             ^
             |                             |
   +-------------------+        +----------------------+
   | InMemoryOrder     |        | EmailNotification    |
   | Repository        |        | Service              |
   +-------------------+        +----------------------+

   OrderApplicationService also uses OrderValidator.
~~~

## Strategy pattern

~~~text
             +------------------------+
             | ShippingCostStrategy   |
             | calculate(weight)      |
             +-----------+------------+
                         ^
                +--------+--------+
                |                 |
                v                 v
    +--------------------+  +--------------------+
    | StandardShipping   |  | ExpressShipping    |
    | Strategy           |  | Strategy           |
    +--------------------+  +--------------------+

             +--------------------+
             | ShippingService    |
             | uses Strategy      |
             +--------------------+
~~~

## Other pattern sketches

- **Factory:** Client -> NotificationFactory.create(channel) -> EmailSender / SmsSender.
- **Adapter:** Application -> PaymentGateway (expected interface) -> VendorPaymentAdapter -> ThirdPartyPaymentSdk.
- **Repository:** ApplicationService -> StudentRepository interface -> JpaStudentRepository -> Database.
- **Builder:** Client -> ReportRequest.builder() -> set optional fields -> build() -> immutable ReportRequest.
