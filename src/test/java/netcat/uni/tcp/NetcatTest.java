package netcat.uni.tcp;


import java.io.IOException;

import inout.InputOutput;
import inout.ProcessReaderWriter;
import list.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;



public class NetcatTest {

    @ParameterizedTest
    @CsvSource({"'Hallo1\nHallo2'",
            "'HalloHallo\njaja'"})

    public void NetcatTest(String s) throws IOException {
        ProcessBuilder serverProcess = new ProcessBuilder(
                "java",
                "-cp", "target/classes",
                "netcat.uni.tcp.Netcat",
                "-l", "5555"
        );
        Process server = serverProcess.start();

        ProcessBuilder clientProcess = new ProcessBuilder(
                "java",
                "-cp", "target/classes",
                "netcat.uni.tcp.Netcat",
                "127.0.0.1", "5555"
        );
        Process client = clientProcess.start();

        InputOutput clientIO = ProcessReaderWriter.processReaderWriter(client);
        InputOutput serverIO = ProcessReaderWriter.processReaderWriter(server);

        clientIO.print(s);
        clientIO.shutdownOutput();

        List<String> expected = List.list(s.split("\\R"));
        List<String> actual = serverIO.readLines().toList().reverse();

        assertEquals(expected, actual);
    }
}
