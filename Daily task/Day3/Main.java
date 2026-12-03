public class Main {
    public static void main(String[] args) {
        int[] prices = {250, 400, 600, 800};
        int total = 0;
        int highest = prices[0];

        for (int price : prices) {
            if (price > highest) {
                highest = price;
            }
            total += price;
        }

        System.out.println("Marketplace prices:");
        for (int i = 0; i < prices.length; i++) {
            System.out.println("Item " + (i + 1) + ": Rs. " + prices[i]);
        }

        System.out.println("Total: Rs. " + total);
        System.out.println("Highest price: Rs. " + highest);
        System.out.println(total % 2 == 0 ? "Total is even" : "Total is odd");
    }
}
