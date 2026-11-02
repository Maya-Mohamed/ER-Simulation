



/**
 * Manages access to the hospital's two treatment rooms.
 * A semaphore ensures that no more than two doctors can
 * use the treatment rooms at the same time.
 */
public class TreatmentRooms {

    private final Semaphore semaphore;

    public TreatmentRooms() {
        semaphore = new Semaphore(2);
    }

     // Attempts to enter a treatment room within the given time limit.
    public boolean tryEnter(long timeoutMillis)
            throws InterruptedException {
        return semaphore.tryAcquire(timeoutMillis);
    }

     // Releases a treatment room when a doctor finishes treatment.
    public void leave() {
        semaphore.release();
    }
}
