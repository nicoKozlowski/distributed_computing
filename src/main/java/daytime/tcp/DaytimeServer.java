package daytime.tcp;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;

public class DaytimeServer {
    public static void main(String[] args) throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(8205);
             Socket socket = serverSocket.accept();
             PrintWriter out = new PrintWriter(
                     socket.getOutputStream(), true)) {

            out.println(LocalDateTime.now());
        }
    }
}