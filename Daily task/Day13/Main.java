import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> prices = Arrays.asList(250, 600, 150, 800, 400);

        List<Integer> affordable = prices.stream()
                .filter(price -> price <= 500)
                .sorted()
                .collect(Collectors.toList());

        int total = prices.stream().mapToInt(Integer::intValue).sum();

        System.out.println("Affordable prices: " + affordable);
        System.out.println("Total listing value: Rs. " + total);
    }
}
