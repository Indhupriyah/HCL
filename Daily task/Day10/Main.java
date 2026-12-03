import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path file = Path.of("products.txt");

        try (FileWriter writer = new FileWriter(file.toFile())) {
            writer.write("Java Book - Rs. 250\n");
            writer.write("Calculator - Rs. 400\n");
            System.out.println("Product details saved.");
        } catch (IOException e) {
            System.out.println("Unable to write product details.");
            return;
        }

        try {
            System.out.println("Saved file content:");
            Files.readAllLines(file).forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("Unable to read product details.");
        }
    }
}
