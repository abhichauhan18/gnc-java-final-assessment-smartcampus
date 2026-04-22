
public class EnrollmentProcessor extends Thread {
    public void run() {
        try {
            System.out.println("\n[SYSTEM]: Processing enrollment in background...");
            // Simulate processing delay 
            Thread.sleep(2000); 
            System.out.println("[SYSTEM]: Enrollment process completed successfully!");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }
    }
}