package echo.tcp;

import java.io.*;
import java.net.Socket;

public class EchoClient {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: Java EchoClient <host> <port>");
            return;
        } else {
            try (
                    Socket socket = new Socket(args[0], Integer.parseInt(args[1]));
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            )
            {
                out.println("Hello Server");

                String echo = in.readLine();
                System.out.println(echo);
            } catch (Exception e) {
                System.err.println(e);
            }

            }
    }
}
