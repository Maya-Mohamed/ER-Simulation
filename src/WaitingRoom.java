import java.util.LinkedList;
import java.util.Queue;
public class WaitingRoom {

    private volatile boolean closed = false;

    private final Queue<Patient> patients;
    private final Semaphore spaces;
    private final Semaphore elements;
    private final Semaphore mutex;

    public WaitingRoom(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }

        this.patients = new LinkedList<>();
        spaces = new Semaphore(capacity);
        elements = new Semaphore(0);
        mutex = new Semaphore(1);
    }

    public void addpatient(Patient patient) throws InterruptedException {
        if (!spaces.tryAcquire()) {
            System.out.println("The waiting room is full.");
            System.out.println(patient.getname() + " is waiting outside for an available seat.");
            spaces.acquire();
        }
        System.out.println(patient.getname() + " entered the waiting room.");
        boolean locked = false;
        boolean added = false;

        try {
            mutex.acquire();
            locked = true;
            patients.add(patient);
            added = true;

        } finally {
            if (locked) {
                mutex.release();
            }
            if (added) {
                elements.release();
            } else {
                spaces.release();
            }
        }
    }

    public Patient getnextpatient() throws InterruptedException {
        elements.acquire();
        mutex.acquire();
        try {

            if (closed && patients.isEmpty()) {
                return null;
            }
            Patient patient = patients.remove();
            spaces.release();
            return patient;
        } finally {
            mutex.release();
        }
    }
    public void returnpatient(Patient patient) throws InterruptedException {
        if (!spaces.tryAcquire()) {
            System.out.println("The waiting room is full.");
            System.out.println(patient.getname() + " is waiting outside for an available seat.");
            spaces.acquire();
        }
        boolean locked = false;
        boolean added = false;
        try {
            mutex.acquire();
            locked = true;
            patients.add(patient);
            added = true;
            System.out.println(patient.getname() + " entered the waiting room.");
        } finally {
            if (locked) {
                mutex.release();
            }
            if (added) {
                elements.release();
            } else {
                spaces.release();
            }
        }
    }

    public void close(int numOfDoctors) {
        closed = true;
        for(int i = 0; i < numOfDoctors; i++) {
            elements.release();
        }
    }
}