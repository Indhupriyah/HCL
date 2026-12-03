import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        items.add("Java Book");
        items.add("Calculator");
        items.add("Backpack");
        System.out.println("Item list: " + items);

        Set<String> categories = new LinkedHashSet<>();
        categories.add("Books");
        categories.add("Electronics");
        categories.add("Books");
        System.out.println("Categories: " + categories);

        Queue<String> waitlist = new ArrayDeque<>();
        waitlist.offer("Priya");
        waitlist.offer("Arun");
        System.out.println("Next buyer: " + waitlist.poll());
        System.out.println("Remaining waitlist: " + waitlist);
    }
}
