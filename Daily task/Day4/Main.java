class MarketplaceItem {
    private String name;
    private double price;

    MarketplaceItem(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("Price must be positive");
        }
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println(name + " - Rs. " + price);
    }
}

public class Main {
    static double applyDiscount(double price, double discount) {
        return price - discount;
    }

    static double applyDiscount(double price, int discountPercent) {
        return price - (price * discountPercent / 100.0);
    }

    public static void main(String[] args) {
        MarketplaceItem item = new MarketplaceItem("Backpack", 600);
        item.display();
        System.out.println("Price after Rs. 50 discount: Rs. "
                + applyDiscount(item.getPrice(), 50.0));
        System.out.println("Price after 10% discount: Rs. "
                + applyDiscount(item.getPrice(), 10));
    }
}
