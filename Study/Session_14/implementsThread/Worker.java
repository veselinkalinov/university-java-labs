package Study.Session_14.implementsThread;

public class Worker implements Runnable {

    @Override
    public void run() {
        System.out.println("Worker is running");
    }
}
