package echo.tcpsocket;

import fpinjava.Result;
import inout.InputOutput;
import inout.TCPReaderWriter;
import inout.Input;
import tuple.Tuple;

public class EchoServer {

    public static void main(String[] args) {
        int port = args.length == 1 ? Integer.parseInt(args[0]) : 7777;

        try {
            InputOutput connection = TCPReaderWriter.accept(port).call();
            System.out.println("Connection successful");

            try {
                while (true) {
                    Result<Tuple<String, Input>> result = connection.readLine();

                    if (result.isEmpty()) {
                        break;
                    }
                    if (result.isFailure()) {
                        throw result.failureValue();
                    }

                    connection.print(result.successValue().fst);
                }
            } finally {
                connection.close();
                System.out.println("shutdown Connection");
            }
        } catch (Exception e) {
            System.err.println("Echo-Server-Error: " + e.getMessage());
        }
    }
}