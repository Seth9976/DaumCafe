package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.s;

public final class c {
    public final AtomicInteger a;

    public c(int v) {
        super();
        this.a = new AtomicInteger(v);
    }

    public c(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    public final int decrementAndGet() {
        return this.a.decrementAndGet();
    }

    public final int get() {
        return this.a.get();
    }

    public final int getAndIncrement() {
        return this.a.getAndIncrement();
    }

    public final int incrementAndGet() {
        return this.a.incrementAndGet();
    }
}

