package io.reactivex.internal.util;

import v7.H;

public interface k {
    void accept(H arg1, Object arg2);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int arg1);
}

