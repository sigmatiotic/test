class Counter {
    int count = 0;

    synchronized void increment() {
        count++;
    }
}

public class p5 {
    public static void main(String[] args)
            throws InterruptedException {

        Counter c = new Counter();
        System.out.println("Initial Counter = " + c.count);
        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 started");
            for (int i = 0; i < 1000; i++)
                c.increment();
            System.out.println("Thread 1 finished");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 started");
            for (int i = 0; i < 1000; i++)
                c.increment();
            System.out.println("Thread 2 finished");
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Counter = " + c.count);
    }
}