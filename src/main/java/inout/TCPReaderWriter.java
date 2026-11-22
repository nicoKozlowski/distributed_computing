package inout;

import fpinjava.Result;
import tuple.Tuple;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;

public class TCPReaderWriter implements InputOutput {

    private final Socket socket;
    private final AbstractReader reader;
    private final AbstractWriter writer;

    private TCPReaderWriter(Socket socket) throws Exception {
        this.socket = socket;
        this.reader = new AbstractReader(
                new BufferedReader(new InputStreamReader(socket.getInputStream())));
        this.writer = new AbstractWriter(
                new PrintWriter(new OutputStreamWriter(socket.getOutputStream())));
    }

    public static Callable<InputOutput> accept(int localPort) {
        return () -> {
            try (ServerSocket serverSocket = new ServerSocket(localPort)) {
                Socket socket = serverSocket.accept();
                return new TCPReaderWriter(socket);
            }
        };
    }

    public static Callable<InputOutput> connectTo(String remoteHost, int remotePort) {
        return () -> {
            Socket socket = new Socket(remoteHost, remotePort);
            return new TCPReaderWriter(socket);
        };
    }

    @Override
    public Result<Tuple<String, Input>> readLine() {
        return reader.readLine();
    }

    @Override
    public void print(String s) {
        writer.print(s);
    }

    @Override
    public void printLine(String s) {
        writer.printLine(s);
    }

    @Override
    public void shutdownInput() {
        try {
            socket.shutdownInput();
        } catch (Exception e) {
            throw new IllegalStateException("failed to shut down socket input", e);
        }
    }

    @Override
    public void shutdownOutput() {
        try {
            writer.writer.flush();
            socket.shutdownOutput();
        } catch (Exception e) {
            throw new IllegalStateException("failed to shut down socket output", e);
        }
    }
}