package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.io.Closeable;
import java.util.concurrent.Executor;

public final class u0 {
    public final ClosingFuture.CloseableList a;

    public u0(ClosingFuture.CloseableList closingFuture$CloseableList0) {
        super();
        this.a = closingFuture$CloseableList0;
    }

    public Object eventuallyClose(Object object0, Executor executor0) {
        j0.checkNotNull(executor0);
        if(object0 != null) {
            this.a.add(((Closeable)object0), executor0);
        }
        return object0;
    }
}

