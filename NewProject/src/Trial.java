public class Trial {
    public static void main(String[] args) {
        // Number of threads to create
        int threadCount = 5;

        // Create and start threads
        for (int i = 0; i < threadCount; i++) {
            Thread thread = new Thread(new Task(i));
            try {
            	thread.start();
            	thread.sleep(10);
            }
            catch(Exception e) {
            	
            }
            
        }

        System.out.println("All threads have been started.");
    }
}

// Task class implementing Runnable
class Task implements Runnable {
    private int threadId;

    public Task(int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {
        System.out.println("Thread " + threadId + " is running.");

        // Simulate some work
        try {
            Thread.sleep(2000); // Sleep for 2 seconds
        } catch (InterruptedException e) {
            System.out.println("Thread " + threadId + " was interrupted.");
        }

        System.out.println("Thread " + threadId + " has finished.");
    }
}