package Study.Session_14.implementsThread;

public class Main {
    public static void main(String[] args) {

        Worker worker = new Worker();

        Thread thread = new Thread(worker);

        thread.start();

        System.out.println("Main is running");
    }
}
