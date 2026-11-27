package inout;

import java.io.BufferedReader;

public class ProcessReader extends AbstractReader {

    private ProcessReader(BufferedReader reader) {
        super(reader);
    }

    public static Input processReader(Process process) {
        return new ProcessReader(process.inputReader());
    }
}
