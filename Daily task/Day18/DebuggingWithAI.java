public class DebuggingWithAI {

    // This method can throw NumberFormatException
    // when the input is not a valid integer.
    public static int convertToAge(String input) {
        return Integer.parseInt(input);
    }

    // Corrected method: handles invalid input safely.
    public static Integer convertToAgeSafely(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid age. Please enter a number.");
            return null;
        }
    }

    public static void main(String[] args) {

        String invalidAge = "twenty";

        System.out.println("Trying the original method:");

        try {
            int age = convertToAge(invalidAge);
            System.out.println("Age: " + age);
        } catch (NumberFormatException e) {
            System.out.println("Exception: " + e);
            System.out.println("Stack trace:");
            e.printStackTrace(System.out);
        }

        System.out.println("\nTrying the corrected method:");

        Integer age = convertToAgeSafely(invalidAge);

        if (age != null) {
            System.out.println("Age: " + age);
        }
    }
}
