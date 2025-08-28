package com.google.common.util.concurrent;

import com.google.common.base.j0;

public final class a extends c {
    @Override  // com.google.common.util.concurrent.c
    public final Object n(Object object0, Throwable throwable0) {
        Object object1 = ((B)object0).apply(throwable0);
        j0.checkNotNull(object1, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", ((B)object0));
        return object1;
    }

    @Override  // com.google.common.util.concurrent.c
    public final void o(Object object0) {
        this.setFuture(((l1)object0));
    }
}

