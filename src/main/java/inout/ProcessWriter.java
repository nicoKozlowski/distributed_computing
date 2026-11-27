package inout;

import java.io.PrintWriter;

public class ProcessWriter extends AbstractWriter {

    private ProcessWriter(PrintWriter writer) {
        super(writer);
    }

    public static Output processWriter(Process process) {
        return new ProcessWriter(new PrintWriter(process.outputWriter()));
    }
}
