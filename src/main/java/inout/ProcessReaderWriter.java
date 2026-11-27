package inout;

import fpinjava.Result;
import tuple.Tuple;

import java.io.BufferedReader;
import java.io.PrintWriter;

public class ProcessReaderWriter implements InputOutput {
    private final AbstractReader reader;
    private final AbstractWriter writer;

    private ProcessReaderWriter(AbstractReader reader, AbstractWriter writer) {
        this.reader = reader;
        this.writer = writer;
    }

    @Override
    public Result<Tuple<String, Input>> readLine() {
        return reader.readLine();
    }

    @Override
    public void shutdownInput() {
        reader.shutdownInput();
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
    public void shutdownOutput() {
        writer.shutdownOutput();
    }

    public static InputOutput processReaderWriter(Process process) {
        return new ProcessReaderWriter(
                new AbstractReader(
                        process.inputReader()
                ),
                new AbstractWriter(
                        new PrintWriter(
                                process.outputWriter()
                        )
                )
        );
    }
}
