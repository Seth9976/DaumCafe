package com.google.common.cache;

import com.google.common.util.concurrent.l1;
import com.google.common.util.concurrent.m1;
import java.util.Map;
import java.util.concurrent.Executor;

public final class u extends v {
    public final v b;
    public final Executor c;

    public u(v v0, Executor executor0) {
        this.b = v0;
        this.c = executor0;
        super();
    }

    @Override  // com.google.common.cache.v
    public Object load(Object object0) {
        return this.b.load(object0);
    }

    @Override  // com.google.common.cache.v
    public Map loadAll(Iterable iterable0) {
        return this.b.loadAll(iterable0);
    }

    @Override  // com.google.common.cache.v
    public l1 reload(Object object0, Object object1) {
        l1 l10 = m1.create(new t(this, object0, object1));
        this.c.execute(((Runnable)l10));
        return l10;
    }
}

