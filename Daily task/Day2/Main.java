public class Main {
    public static void main(String[] args) {
        String itemName = "Java Programming Book";
        int price = 250;
        boolean available = true;
        double discount = 50.0;

        System.out.println("Item: " + itemName);
        System.out.println("Price: Rs. " + price);
        System.out.println("After discount: Rs. " + (price - discount));
        System.out.println("Available: " + available);
    }
}
