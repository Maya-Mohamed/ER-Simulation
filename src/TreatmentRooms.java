



// the 2 treatment rooms. the semaphore starts at 2 so only
// 2 doctors can be treating at the same time
public class TreatmentRooms {

    private final Semaphore semaphore;

    public TreatmentRooms() {
        semaphore = new Semaphore(2);
    }

    // try to get a room, gives up after timeoutMillis
    public boolean tryEnter(long timeoutMillis)
            throws InterruptedException {
        return semaphore.tryAcquire(timeoutMillis);
    }

    // doctor is done, free the room
    public void leave() {
        semaphore.release();
    }
}
