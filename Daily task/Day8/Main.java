import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Integer, String> products = new LinkedHashMap<>();
        products.put(101, "Java Book");
        products.put(102, "Calculator");
        products.put(103, "Backpack");

        System.out.println("Product 101: " + products.get(101));

        List<Integer> prices = new ArrayList<>(
                Arrays.asList(500, 200, 800, 350));
        Collections.sort(prices);
        System.out.println("Ascending prices: " + prices);

        prices.sort(Comparator.reverseOrder());
        System.out.println("Descending prices: " + prices);
    }
}
