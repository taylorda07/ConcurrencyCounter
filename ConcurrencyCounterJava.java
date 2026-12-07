package concurrencycounterjava;

public class ConcurrencyCounterJava {

    private static final int MIN_COUNT = 0;
    private static final int MAX_COUNT = 20;

    public static void main(String[] args) {

        System.out.println("Java Concurrency Counter");
        System.out.println("------------------------");

        // Thread 1: Count upward from 0 to 20
        Thread thread1 = new Thread(() -> {

            System.out.println("Thread 1: Counting Up");

            for (int i = MIN_COUNT; i <= MAX_COUNT; i++) {
                System.out.println("Thread 1: " + i);
            }

            System.out.println("Thread 1 completed.");

        }, "CountUpThread");

        // Thread 2: Count downward from 20 to 0
        Thread thread2 = new Thread(() -> {

            System.out.println("Thread 2: Counting Down");

            for (int i = MAX_COUNT; i >= MIN_COUNT; i--) {
                System.out.println("Thread 2: " + i);
            }

            System.out.println("Thread 2 completed.");

        }, "CountDownThread");

        try {

            // Start the first thread
            thread1.start();

            // Wait for the first thread to finish
            thread1.join();

            // Start the second thread
            thread2.start();

            // Wait for the second thread to finish
            thread2.join();

            System.out.println("------------------------");
            System.out.println("Program completed successfully.");

        } catch (InterruptedException e) {

            // Restore the interrupted status
            Thread.currentThread().interrupt();

            System.err.println("Thread execution interrupted.");
        }
    }
}
