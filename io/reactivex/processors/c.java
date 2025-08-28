package io.reactivex.processors;

import oe.a;
import oe.d;
import v7.j;
import v7.o;

public abstract class c extends j implements a, o {
    public c() {
        super();
    }

    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasSubscribers();

    public abstract boolean hasThrowable();

    @Override  // oe.a, v7.o
    public abstract void onComplete();

    @Override  // oe.a, v7.o
    public abstract void onError(Throwable arg1);

    @Override  // oe.a, v7.o
    public abstract void onNext(Object arg1);

    @Override  // oe.a, v7.o
    public abstract void onSubscribe(d arg1);

    public final c toSerialized() {
        return this instanceof k ? this : new k(this);
    }
}

