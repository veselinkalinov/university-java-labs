package Study.Session_14.extendsThread;

public class Main {
    public static void main(String[] args) {

        Worker worker = new Worker();

        worker.start();

        System.out.println("Main is running");
    }
}
