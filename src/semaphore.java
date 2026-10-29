
public class Semaphore {

    private int permits;
    public Semaphore(int permits) {
        if (permits < 0) {
            throw new IllegalArgumentException(
                "entered a negative number."
            );
        }
        this.permits = permits;
    }

    // Acquire one permit, waiting until one becomes available (synchronization).
    public synchronized void acquire() throws InterruptedException { 
        while (permits == 0) {
            wait();
        }
        permits--;
    }

    public synchronized boolean tryAcquire(long timeoutMillis)

    /**
     * Attempts to acquire one permit within the specified time limit.
     *
     * If no permits are available, the calling thread waits until a permit
     * becomes available or the timeout expires. The remaining time is
     * recalculated after each wait to ensure the total waiting time does
     * not exceed the specified timeout.
     *
     *new Semaphore(2) means there are 2 available permits initially.
     *acquire() takes one permit. If none are available, the thread waits.
     *release() returns a permit when a doctor finishes using a room.
     *tryAcquire(3000) tries to take a permit but waits for no more than 3 seconds.
     */

public synchronized boolean tryAcquire(long timeoutMillis)
        throws InterruptedException {
            throws InterruptedException {
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException(
                "Timeout cannot be negative."
            );
        }

        long timeoutNanos = timeoutMillis * 1_000_000L; 
        long startTime = System.nanoTime();

        while (permits == 0) {
            long timeWaited = System.nanoTime() - startTime;
            long timeLeft = timeoutNanos - timeWaited;

            if (timeLeft <= 0) {
                return false;
            }

            long millis = timeLeft / 1_000_000L;
            int nanos = (int) (timeLeft % 1_000_000L);

            wait(millis, nanos);
        }

        permits--;
        return true;
    }

    // Release one permit and notify waiting threads.
    public synchronized void release() {
        permits++;
        notifyAll();
    }
}
