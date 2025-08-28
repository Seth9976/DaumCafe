package com.google.common.util.concurrent;

import com.google.common.base.j0;

public final class t extends v {
    @Override  // com.google.common.util.concurrent.v
    public final Object n(Object object0, Object object1) {
        Object object2 = ((B)object0).apply(object1);
        j0.checkNotNull(object2, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", ((B)object0));
        return object2;
    }

    @Override  // com.google.common.util.concurrent.v
    public final void o(Object object0) {
        this.setFuture(((l1)object0));
    }
}

