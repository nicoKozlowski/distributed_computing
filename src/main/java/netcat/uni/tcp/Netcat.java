package netcat.uni.tcp;

import actor.Writer;
import inout.*;

import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;

public class Netcat {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: Netcat <-l/ip> <port>");
            return;
        }

        if (args[0].equals("-l")) {
            try {
                CountDownLatch latch = new CountDownLatch(1);
                Input in = TCPReader.accept(Integer.parseInt(args[1])).call();
                Output console = new ConsoleWriter(new PrintWriter(System.out));

                Output out = new Output() {
                    @Override
                    public void print(String text) {
                        console.print(text);
                    }

                    @Override
                    public void shutdownOutput() {
                        try {
                            console.shutdownOutput();
                        } finally {
                            latch.countDown();
                        }
                    }
                };
                Writer writer = new Writer("writer", in, out);
                writer.start();
                latch.await();
            } catch (Exception e) {
                System.err.println("Server Error: " + e.getMessage());
            }
        } else {
            try {
                CountDownLatch latch = new CountDownLatch(1);
                Output tcpOutput = TCPWriter.connectTo(args[0], Integer.parseInt(args[1])).call();
                Input in = ConsoleReader.stdin();

                Output out = new Output() {
                    @Override
                    public void print(String text) {
                        tcpOutput.print(text);
                    }

                    @Override
                    public void shutdownOutput() {
                        try {
                            tcpOutput.shutdownOutput();
                        } finally {
                            latch.countDown();
                        }
                    }
                };
                Writer writer = new Writer("writer", in, out);
                writer.start();
                latch.await();
            } catch (Exception e) {
                System.err.println("Client Error: " + e.getMessage());
            }
        }
    }
}
