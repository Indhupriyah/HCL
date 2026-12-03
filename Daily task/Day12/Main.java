import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        Predicate<Integer> affordable = price -> price <= 500;
        Function<Integer, Integer> addDelivery = price -> price + 40;
        Consumer<String> showItem = item -> System.out.println("Item: " + item);
        Supplier<String> message = () -> "Campus Marketplace";

        int price = 400;
        showItem.accept("Calculator");
        System.out.println("Affordable: " + affordable.test(price));
        System.out.println("Price with delivery: Rs. " + addDelivery.apply(price));
        System.out.println(message.get());
    }
}
