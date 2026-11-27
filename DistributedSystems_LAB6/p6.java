class DistributedMutex {
    private boolean locked = false;

    synchronized void requestAccess(String process)
            throws InterruptedException {
        while (locked) {
            wait();
        }

        locked = true;
        System.out.println(process + " entered critical section.");

        Thread.sleep(1000);

        System.out.println(process + " exited critical section.");
        locked = false;
        notifyAll();
    }
}

public class p6 {
    public static void main(String[] args) {
        DistributedMutex mutex = new DistributedMutex();

        Thread p1 = new Thread(() -> {
            try {
                mutex.requestAccess("Process 1");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread p2 = new Thread(() -> {
            try {
                mutex.requestAccess("Process 2");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        p1.start();
        p2.start();
    }
}