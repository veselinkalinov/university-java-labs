package Lab.Lab_9;

import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ClientDemo {

    public static void main(String args[]) throws IOException {

        int number;
        Socket s = new Socket("127.0.0.1", 1211);
        Scanner scan = new Scanner(System.in);
        Scanner scan2 = new Scanner(s.getInputStream());
        PrintStream printout = new PrintStream(s.getOutputStream());
        System.out.println("Enter some Value");
        try {
            number = scan.nextInt();
            printout.println(number);
            String input = scan2.nextLine();
            System.out.println(input);
        } catch (InputMismatchException e) {
            System.out.println("Enter a correct value");
        } finally {
            if (s != null)
                s.close();
            if (scan != null)
                scan.close();
            if (scan2 != null)
                scan2.close();
        }

        // String host = "127.0.0.1";
        // int port = 1211;
        //
        // try (Socket s = new Socket(host, port);
        // Scanner console = new Scanner(System.in, StandardCharsets.UTF_8);
        // PrintWriter out = new PrintWriter(new OutputStreamWriter(s.getOutputStream(),
        // StandardCharsets.UTF_8),
        // true);
        // BufferedReader in = new BufferedReader(
        // new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8))) {
        //
        // System.out.println("Свързан към сървъра. Въвеждайте цели числа или 'EXIT' за
        // изход.");
        //
        // while (true) {
        // System.out.print("Въведете число или EXIT: ");
        // String inputLine = console.nextLine();
        //
        // out.println(inputLine);
        //
        // String response = in.readLine();
        // if (response == null) {
        // System.out.println("Сървърът затвори връзката.");
        // break;
        // }
        //
        // System.out.println(response);
        //
        // String trimmedInput = inputLine.trim();
        // if ("EXIT".equalsIgnoreCase(trimmedInput) ||
        // "ИЗХОД".equalsIgnoreCase(trimmedInput)) {
        // break;
        // }
        // }
        //
        // } catch (IOException e) {
        // System.err.println("Грешка при връзка със сървъра: " + e.getMessage());
        // }
    }
}
