package echo.tcpsocket;

import fpinjava.Result;
import inout.Input;
import inout.InputOutput;
import inout.TCPReaderWriter;
import tuple.Tuple;

public class EchoClient {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: EchoClient <host> <port>");
            return;
        }

        try {
            InputOutput connection =
                    TCPReaderWriter.connectTo(args[0], Integer.parseInt(args[1])).call();

            try {
                connection.print("Hello Server");

                Result<Tuple<String, Input>> result = connection.readLine();
                if (result.isSuccess()) {
                    System.out.println(result.successValue().fst);
                } else if (result.isFailure()) {
                    throw result.failureValue();
                }
            } finally {
                connection.close();
            }
        } catch (Exception e) {
            System.err.println("Echo-Client-Error: " + e.getMessage());
        }
    }
}