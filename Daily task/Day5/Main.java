class User {
    String name;

    User(String name) {
        this.name = name;
    }

    void displayRole() {
        System.out.println(name + " is a marketplace user");
    }
}

class Seller extends User {
    Seller(String name) {
        super(name);
    }

    @Override
    void displayRole() {
        System.out.println(name + " is a seller");
    }

    void listItem() {
        System.out.println(name + " listed a Java Book");
    }
}

class Buyer extends User {
    Buyer(String name) {
        super(name);
    }

    @Override
    void displayRole() {
        System.out.println(name + " is a buyer");
    }
}

public class Main {
    public static void main(String[] args) {
        User first = new Seller("Priya");
        User second = new Buyer("Arun");

        first.displayRole();
        second.displayRole();

        Seller seller = new Seller("Priya");
        seller.listItem();
    }
}
