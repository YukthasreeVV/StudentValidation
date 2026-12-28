
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Validate student name
    public static String validateName() {
        while (true) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            try {
                if (name.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Name cannot be empty."
                    );
                }

                return name;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Validate student age
    public static int validateAge() {
        while (true) {
            System.out.print("Enter student age: ");
            String input = sc.nextLine();

            try {
                int age = Integer.parseInt(input);

                if (age < 1 || age > 120) {
                    throw new IllegalArgumentException(
                        "Age must be between 1 and 120."
                    );
                }

                return age;

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: Please enter a valid whole number."
                );

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Validate student marks
    public static double validateMarks() {
        while (true) {
            System.out.print("Enter student marks: ");
            String input = sc.nextLine();

            try {
                double marks = Double.parseDouble(input);

                if (marks < 0 || marks > 100) {
                    throw new IllegalArgumentException(
                        "Marks must be between 0 and 100."
                    );
                }

                return marks;

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: Please enter valid numeric marks."
                );

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("=== Student Registration System ===");

        try {
            String name = validateName();
            int age = validateAge();
            double marks = validateMarks();

            System.out.println("\nRegistration Successful!");
            System.out.println("Student Details");
            System.out.println("-------------------------");
            System.out.println("Name  : " + name);
            System.out.println("Age   : " + age);
            System.out.println("Marks : " + marks);

        } finally {
            System.out.println("\nProgram execution completed.");
            sc.close();
        }
    }
}
