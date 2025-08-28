package com.google.firebase.crashlytics.internal.common;

import N4.c;
import N4.j;
import java.util.concurrent.Callable;

public final class n implements c {
    public final Callable b;

    public n(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // N4.c
    public Object then(j j0) {
        return this.b.call();
    }
}

