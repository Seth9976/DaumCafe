package io.reactivex.subjects;

import io.reactivex.disposables.b;
import v7.A;
import v7.H;

public abstract class k extends A implements H {
    public k() {
        super();
    }

    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasObservers();

    public abstract boolean hasThrowable();

    @Override  // v7.H
    public abstract void onComplete();

    @Override  // v7.H
    public abstract void onError(Throwable arg1);

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public abstract void onSubscribe(b arg1);

    public final k toSerialized() {
        return this instanceof i ? this : new i(this);
    }
}

