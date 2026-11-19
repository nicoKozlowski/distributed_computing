
package io;

import fpinjava.Nothing;
import fpinjava.Result;
import inout.Input;
import inout.Output;
import tuple.Tuple;

public class Input2OutputIO implements Input, Output {

    private final Input in;
    private final Output out;

    public Input2OutputIO(Input in, Output out) {
        this.in = in;
        this.out = out;
    }

    static Runnable input2outputRunnable(Input in, Output out) {
        return in.readLine()
                .<Runnable>map(tuple -> () -> {
                    out.printLine(tuple.fst);
                    input2outputRunnable(tuple.snd, out).run();
                })
                .getOrElse(out::shutdownOutput);
    }

    static IO<Nothing> input2outputFromRunnable(Input in, Output out) {
        return IO.fromRunnable(() ->
                input2outputRunnable(in, out).run()
        );
    }

    static IO<Nothing> input2outputIO(Input in, Output out) {
        return IO.defer(() ->
                in.readLine()
                        .map(tuple ->
                                IO.fromRunnable(() ->
                                        out.printLine(tuple.fst)
                                ).append(
                                        input2outputIO(tuple.snd, out)
                                )
                        )
                        .getOrElse(() ->
                                IO.fromRunnable(out::shutdownOutput)
                        )
        );
    }

    @Override
    public Result<Tuple<String, Input>> readLine() {
        return this.in.readLine();
    }

    @Override
    public void shutdownInput() {
        this.in.shutdownInput();
    }

    @Override
    public void print(String s) {
        this.out.print(s);
    }

    @Override
    public void shutdownOutput() {
        this.out.shutdownOutput();
    }
}
