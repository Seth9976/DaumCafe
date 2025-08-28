package com.google.common.cache;

import java.util.concurrent.Callable;

public final class t implements Callable {
    public final Object b;
    public final Object c;
    public final u d;

    public t(u u0, Object object0, Object object1) {
        super();
        this.d = u0;
        this.b = object0;
        this.c = object1;
    }

    @Override
    public Object call() {
        return this.d.b.reload(this.b, this.c).get();
    }
}

