
import java.util.Scanner;

public class Hospital {

    // reads an integer greater than zero.
    private static int readPositiveInt(Scanner scanner, String prompt) {
        int value;

        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNextInt()) { // hasNextInt() checks whether the input is a valid Java int.
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next(); scanner.next(); //consumes invalid text so the loop can continue.
                continue;
            }

            value = scanner.nextInt(); //nextInt() reads the integer.

            if (value > 0) {
                return value;
            }

            System.out.println("Value must be greater than zero.");
        }
    }

    // identical to readPositiveInt() except it allows zero as a valid input.
    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        int value;

        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
                continue;
            }

            value = scanner.nextInt();

            if (value >= 0) {
                return value;
            }

            System.out.println("Value cannot be negative.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int waitingRoomCapacity =
                    readPositiveInt(scanner, "Waiting room capacity: ");

            int numberOfDoctors =
                    readPositiveInt(scanner, "Number of doctors: ");

            int numberOfPatients =
                    readNonNegativeInt(scanner, "Number of patients: ");

            System.out.println("\nSimulation configuration:");
            System.out.println("Waiting room capacity: " + waitingRoomCapacity);
            System.out.println("Number of doctors: " + numberOfDoctors);
            System.out.println("Number of patients: " + numberOfPatients);

            // The simulation setup will be added here.
        }
    }
}
