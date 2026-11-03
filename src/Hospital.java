import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Hospital {

    private static int readInt(Scanner scanner, String prompt,int min) {

        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
                continue;
            }
            int value;

            value = scanner.nextInt();

            if (value > min) {
                return value;
            }
            else {
                System.out.println("Value must be at least " + min);
            }

            System.out.println("Value must be greater than zero.");
        }
    }
    private static List<Doctor> createDoctors(int num,WaitingRoom w_room,TreatmentRooms t_room){
        List <Doctor> Doctors=new ArrayList<>();
        for (int i=1;i<num;i++){
            Doctors.add(new Doctor(i,w_room,t_room));
        }
        return Doctors;
    }

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         int waitingRoomCapacity = readInt(scanner, "Waiting room capacity: ",1);

         int numOfDoctors = readInt(scanner, "Number of doctors: ",1);

         int numOfPatients = readInt(scanner, "Number of patients: ",0);

         WaitingRoom waitingRoom=new WaitingRoom(waitingRoomCapacity);
         TreatmentRooms treatmentRooms = new TreatmentRooms();

        List<Doctor> doctors = createDoctors(numOfDoctors, waitingRoom, treatmentRooms);

        System.out.println("Patients arriving:");
        for (int i = 1; i <= numOfPatients; i++) {
            System.out.print("P" + i + " ");
        }
        System.out.println();

        /*
        System.out.println("\nSimulation configuration:");
        System.out.println("Waiting room capacity: " + waitingRoomCapacity);
        System.out.println("Number of doctors: " + numOfDoctors);
        System.out.println("Number of patients: " + numOfPatients);
        */

        System.out.println("All patients have been treated.");
        System.out.println("Simulation completed.");

            // The simulation setup will be added here.

    }
}
