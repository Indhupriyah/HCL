import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        String sellerName = null;
        Optional<String> name = Optional.ofNullable(sellerName);
        System.out.println("Seller: " + name.orElse("Name not provided"));

        LocalDate listedDate = LocalDate.of(2026, 12, 1);
        LocalDate today = LocalDate.of(2026, 12, 3);
        System.out.println("Listed date: " + listedDate);
        System.out.println("Today: " + today);
        System.out.println("Days since listing: "
                + Period.between(listedDate, today).getDays());
    }
}
