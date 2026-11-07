import java.util.Random;
public class Doctor extends Thread {
    private int doctorid;
    private WaitingRoom waitingRoom;
    private TreatmentRooms treatmentRooms;
    private static final int ROOM_TIMEOUT_MS = 3000;
    private static final int MIN_TREATMENT_MS = 1000;
    private static final int TREATMENT_RANGE_MS = 2000;
    private final Random random;

    public Doctor(int doctorid, WaitingRoom waitingRoom, TreatmentRooms treatmentRooms) {
        this.doctorid = doctorid;
        this.waitingRoom = waitingRoom;
        this.treatmentRooms = treatmentRooms;
        this.random = new Random();
    }

    @Override
    public void run() {
        try {

            while (true) {
                Patient patient = waitingRoom.getnextpatient();
                if (patient == null) {
                    break;
                }
                System.out.println("Doctor " + doctorid + " is assigned to " + patient.getname());
                System.out.println("Doctor " + doctorid + " is trying to acquire a treatment room");
                boolean Acquired = treatmentRooms.tryEnter(ROOM_TIMEOUT_MS);

                if (Acquired) {
                    try {
                        System.out.println("Doctor " + doctorid + " acquired a treatment room");
                        System.out.println("Doctor " + doctorid + " begins treating " + patient.getname());
                        int treatmentTime = MIN_TREATMENT_MS + random.nextInt(TREATMENT_RANGE_MS);
                        Thread.sleep(treatmentTime);
                    }
                    finally {
                        System.out.println("Doctor " + doctorid+" finished treating "+patient.getname() );
                        System.out.println( "Doctor " + doctorid + " released the treatment room.");
                        System.out.println("Doctor " + doctorid + " is now available");
                        System.out.println(patient.getname()+" left");
                        treatmentRooms.leave();
                    }

                }
                else {
                    System.out.println("Doctor " + doctorid + " could not acquire a treatment room");
                    System.out.println("Doctor " + doctorid + " is sending " + patient.getname() + " back to the waiting room");
                    waitingRoom.returnpatient(patient);
                }
            }
        } catch (InterruptedException e){System.out.println("Doctor " + doctorid + " was interrupted");
            Thread.currentThread().interrupt();


        }
    }
}
