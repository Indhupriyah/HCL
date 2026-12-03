abstract class MarketplaceItem {
    String name;
    double price;

    MarketplaceItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    abstract void showCategory();

    void showDetails() {
        System.out.println("Item: " + name);
        System.out.println("Price: Rs. " + price);
    }
}

interface Searchable {
    void search(String keyword);
}

class Book extends MarketplaceItem implements Searchable {
    Book(String name, double price) {
        super(name, price);
    }

    @Override
    void showCategory() {
        System.out.println("Category: Books");
    }

    @Override
    public void search(String keyword) {
        System.out.println("Searching books for: " + keyword);
    }
}

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Basics", 250);
        book.showDetails();
        book.showCategory();
        book.search("Java");
    }
}
