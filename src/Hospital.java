import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Hospital {

    private static int readInt(Scanner scanner, String prompt,int min) {

        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNext()) {
                throw new IllegalStateException("No more input available.");
            }
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
                continue;
            }
            int value;

            value = scanner.nextInt();

            if (value >= min) {
                return value;
            }
            else {
                System.out.println("Value must be at least " + min);
            }

        }
    }
    private static List<Doctor> createDoctors(int num,WaitingRoom w_room,TreatmentRooms t_room){
        List <Doctor> Doctors=new ArrayList<>();
        for (int i=1;i<=num;i++){
            Doctors.add(new Doctor(i,w_room,t_room));
        }
        return Doctors;
    }
    private static List<Patient> createPatients(int num ,WaitingRoom w_room ){
        List <Patient> Patients=new ArrayList<>();
        for (int i=1;i<=num;i++){
            Patients.add(new Patient("P"+i,w_room));
        }
        return Patients;
    }

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         int waitingRoomCapacity;
         int numOfDoctors;
         int numOfPatients;
         try {
             waitingRoomCapacity = readInt(scanner, "Waiting room capacity: ", 1);
             numOfDoctors = readInt(scanner, "Number of doctors: ", 1);
             numOfPatients = readInt(scanner, "Number of patients: ", 0);
         } catch (IllegalStateException e) {
             System.out.println();
             System.out.println("Input ended before all values were entered. Exiting.");
             scanner.close();
             return;
         }

         WaitingRoom waitingRoom=new WaitingRoom(waitingRoomCapacity);
         TreatmentRooms treatmentRooms = new TreatmentRooms();

        List<Doctor> doctors = createDoctors(numOfDoctors, waitingRoom, treatmentRooms);
        List<Patient> patients = createPatients(numOfPatients, waitingRoom);

        System.out.println("Patients arriving:");
        for (int i = 1; i <= numOfPatients; i++) {
            System.out.print("P" + i + " ");
        }
        System.out.println();

        try {
            for (Doctor d : doctors) {
                d.start();
            }
            for (Patient p : patients) {
                p.start();
                Thread.sleep(50);
            }

            for (Patient p : patients) {
                p.join();

            }

            waitingRoom.close(numOfDoctors);

            for (Doctor d : doctors) {
                d.join();
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            for (Doctor d : doctors) {
                d.interrupt();
            }
            for (Patient p : patients) {
                p.interrupt();
            }
            System.out.println("Simulation interrupted.");
            scanner.close();
            return;
        }

        System.out.println("All patients have been treated.");
        System.out.println("Simulation completed.");
        scanner.close();
    }
}
