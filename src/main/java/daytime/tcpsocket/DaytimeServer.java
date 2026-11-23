package daytime.tcpsocket;

import inout.Output;
import inout.TCPWriter;

import java.time.LocalDateTime;

public class DaytimeServer {

    public static void main(String[] args) {
        int port = args.length == 1 ? Integer.parseInt(args[0]) : 8205;

        try {
            Output output = TCPWriter.accept(port).call();
            output.print(LocalDateTime.now().toString());
            output.shutdownOutput();
        } catch (Exception e) {
            System.err.println("Daytime-Server-Fehler: " + e.getMessage());
        }
    }
}