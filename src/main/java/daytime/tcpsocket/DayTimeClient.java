package daytime.tcpsocket;

import inout.Input;
import inout.TCPReader;

public class DayTimeClient {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: DayTimeClient <host> <port>");
            return;
        }

        try {
            String host = args[0];
            int port = Integer.parseInt(args[1]);

            Input input = TCPReader.connectTo(host, port).call();
            input.readLines().forEach(System.out::println);
            input.shutdownInput();
        } catch (Exception e) {
            System.err.println("Daytime-Client-Error: " + e.getMessage());
        }
    }
}