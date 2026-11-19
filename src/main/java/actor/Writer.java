package actor;

import fpinjava.Result;
import inout.Input;
import inout.Output;

public class Writer extends AbstractActor<String> {

    private final Input input;
    private final Output output;
    private final Reader reader;

    public Writer(String id, Input input, Output output) {
        super(id, Type.SERIAL);
        this.input = input;
        this.output = output;
        this.reader = new Reader("reader", input, this);
    }

    @Override
    public void onReceive(String message, Result<Actor<String>> sender) {

        if (message.equals("\u0004")) {
            output.shutdownOutput();
        } else {
            output.print(message);
        }
    }

    @Override
    public void shutdown() {
        reader.shutdown();
    }

    public void start() {
        reader.tell("", this);
    }
}
