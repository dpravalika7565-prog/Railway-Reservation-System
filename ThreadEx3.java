package tptyAITS;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
 class Task implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is executing a task.");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e);
        }
    }
}

public class ThreadEx3 {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 5; i++) {
            executor.execute(new Task());
        }
        executor.shutdown();
    }
}
