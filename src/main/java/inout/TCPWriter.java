package inout;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;

public class TCPWriter extends AbstractWriter {

    private final Socket socket;

    private TCPWriter(Socket socket) throws Exception {
        super(new PrintWriter(new OutputStreamWriter(socket.getOutputStream())));
        this.socket = socket;
        socket.shutdownInput();
    }

    public static Callable<Output> accept(int localPort) {
        return () -> {
            try (ServerSocket serverSocket = new ServerSocket(localPort)) {
                Socket socket = serverSocket.accept();
                return new TCPWriter(socket);
            }
        };
    }

    public static Callable<Output> connectTo(String remoteHost, int remotePort) {
        return () -> {
            Socket socket = new Socket(remoteHost, remotePort);
            return new TCPWriter(socket);
        };
    }

    @Override
    public void shutdownOutput() {
        try {
            writer.flush();
            socket.shutdownOutput();
        } catch (Exception e) {
            throw new IllegalStateException("failed to shut down socket output", e);
        }
    }
}