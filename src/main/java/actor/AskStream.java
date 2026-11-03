package actor;

import stream.Stream;

public class AskStream {

    public static Stream<String> ask(Actor<String> actor, String message, long timeout) {
        ActorReaderWriter io = ActorReaderWriter.actorReaderWriter("ask", actor, timeout);

        io.print(message);

        return io.readLines();
    }
}
