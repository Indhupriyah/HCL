public class Student {
    private final String registerNumber;
    private final String name;
    private final String department;
    private final int year;

    public Student(String registerNumber, String name,
                   String department, int year) {
        this.registerNumber = registerNumber;
        this.name = name;
        this.department = department;
        this.year = year;
    }

    public String getRegisterNumber() {
        return registerNumber;
    }

    public void display() {
        System.out.println("Register Number: " + registerNumber);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Year: " + year);
        System.out.println("-------------------------");
    }
}
