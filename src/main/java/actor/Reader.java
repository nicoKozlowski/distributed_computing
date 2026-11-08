package actor;

import fpinjava.Result;
import inout.Input;

public class Reader extends AbstractActor<String> {

    private final Input input;
    private final Actor<String> producer;

    public Reader(String id, Input input, Actor<String> producer) {
        super(id, Type.SERIAL);
        this.input = input;
        this.producer = producer;

    }

    @Override
    public void onReceive(String message, Result<Actor<String>> sender) {
        input.readLines().forEach(line -> {
            sender.forEach(actor -> {
                producer.tell(line, this);
            });
        });

        producer.tell("\u0004", this);
    }
}
