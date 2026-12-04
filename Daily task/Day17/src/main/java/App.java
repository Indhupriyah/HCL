public class App {

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        int sum = add(a, b);
        int difference = subtract(a, b);

        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);

        if (sum > 20) {
            System.out.println("Sum is greater than 20");
        }
    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static int subtract(int x, int y) {
        return x - y;
    }
}
