public class ConcurrencyCounter {

    public static void main(String[] args) {
        // First thread: Counts up from 1 to 20
        Thread countUpThread = new Thread(() -> {
            System.out.println("Starting Count Up Thread...");
            for (int i = 1; i <= 20; i++) {
                System.out.println("Count Up: " + i);
            }
            System.out.println("Count Up Thread Finished.\n");
        });

        // Second thread: Counts down from 20 to 0
        Thread countDownThread = new Thread(() -> {
            System.out.println("Starting Count Down Thread...");
            for (int i = 20; i >= 0; i--) {
                System.out.println("Count Down: " + i);
            }
            System.out.println("Count Down Thread Finished.");
        });

        try {
            // Start the first thread
            countUpThread.start();
            
            // The join() method ensures the program waits for countUpThread to finish 
            // before moving on to the next line of code.
            countUpThread.join(); 
            
            // Start the second thread only after the first has completed
            countDownThread.start();
            countDownThread.join();
            
        } catch (InterruptedException e) {
            // Exception handling is critical for reliability and security 
            System.err.println("A thread was interrupted: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restore interrupted status
        }
    }
}