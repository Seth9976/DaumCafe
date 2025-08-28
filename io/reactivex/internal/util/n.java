package io.reactivex.internal.util;

import oe.c;

public interface n {
    boolean accept(c arg1, Object arg2);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int arg1);

    long produced(long arg1);

    long requested();
}

