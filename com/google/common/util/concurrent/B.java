package com.google.common.util.concurrent;

import com.google.common.base.Q;

public final class b extends c {
    @Override  // com.google.common.util.concurrent.c
    public final Object n(Object object0, Throwable throwable0) {
        return ((Q)object0).apply(throwable0);
    }

    @Override  // com.google.common.util.concurrent.c
    public final void o(Object object0) {
        this.set(object0);
    }
}

