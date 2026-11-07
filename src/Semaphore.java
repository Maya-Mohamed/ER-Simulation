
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

    // takes one permit, sleeps if there are none left
    public synchronized void acquire() throws InterruptedException { 
        while (permits == 0) {
            wait();
        }
        permits--;
    }

    // same as acquire() but gives up after timeoutMillis.
    // returns true if we got a permit, false if the time ran out.
    // wait() can wake up early (someone else may grab the permit first),
    // so we keep checking how much time is left instead of waiting the full time again.
    public synchronized boolean tryAcquire(long timeoutMillis)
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

    public synchronized boolean tryAcquire() {
        if (permits == 0) {
            return false;
        }
        permits--;
        return true;
    }

    // gives a permit back and wakes up the waiting threads
    public synchronized void release() {
        permits++;
        notifyAll();
    }
    public synchronized int getValue() {
        return permits;
    }

}
