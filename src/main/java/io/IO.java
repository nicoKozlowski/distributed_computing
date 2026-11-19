
package io;

import fpinjava.Nothing;

import java.util.function.Function;
import java.util.function.Supplier;

public abstract class IO<A> {

    protected abstract A unsafeRun();

    public A run() {
        return unsafeRun();
    }

    public static <A> IO<A> defer(Supplier<IO<A>> action) {
        return new IO<A>() {
            @Override
            protected A unsafeRun() {
                return action.get().run();
            }
        };
    }

    public static IO<Nothing> fromRunnable(Runnable action) {
        return defer(() -> {
            action.run();
            return unit(() -> Nothing.instance);
        });
    }

    public static <A> IO<A> unit(Supplier<A> action) {
        return new IO<A>() {
            @Override
            protected A unsafeRun() {
                return action.get();
            }
        };
    }

    public <B> IO<B> map(Function<A, B> f) {
        return flatMap(a -> unit(() -> f.apply(a)));
    }

    public <B> IO<B> flatMap(Function<A, IO<B>> f) {
        return defer(() -> f.apply(this.run()));
    }

    public <B> IO<B> append(IO<B> next) {
        return flatMap(ignored -> next);
    }
}
