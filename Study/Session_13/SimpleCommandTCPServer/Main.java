package Study.Session_13.SimpleCommandTCPServer;

import java.io.IOException;

public class Main {
    public static void main(String args[]) {
        CommandServer command = new CommandServer();

        try {
            command.start();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}
