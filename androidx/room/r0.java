package androidx.room;

import U7.p;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.g;
import kotlin.coroutines.j;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;

public final class r0 implements k {
    public static final q0 Key;
    public final g b;
    public final AtomicInteger c;

    static {
        r0.Key = new q0(null);
    }

    public r0(g g0) {
        A.checkNotNullParameter(g0, "transactionDispatcher");
        super();
        this.b = g0;
        this.c = new AtomicInteger(0);
    }

    public final void acquire() {
        this.c.incrementAndGet();
    }

    @Override  // kotlin.coroutines.k
    public Object fold(Object object0, p p0) {
        return j.fold(this, object0, p0);
    }

    @Override  // kotlin.coroutines.k
    public k get(l l0) {
        return j.get(this, l0);
    }

    @Override  // kotlin.coroutines.k
    public l getKey() {
        return r0.Key;
    }

    public final g getTransactionDispatcher$room_runtime_release() {
        return this.b;
    }

    @Override  // kotlin.coroutines.k
    public m minusKey(l l0) {
        return j.minusKey(this, l0);
    }

    @Override  // kotlin.coroutines.k
    public m plus(m m0) {
        return j.plus(this, m0);
    }

    public final void release() {
        if(this.c.decrementAndGet() < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
    }
}

