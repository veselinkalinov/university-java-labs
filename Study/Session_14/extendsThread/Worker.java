package Study.Session_14.extendsThread;

public class Worker extends Thread {

    @Override
    public void run() {
        System.out.println("Worker is running");
    }
}
