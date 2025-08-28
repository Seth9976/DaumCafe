package androidx.room.coroutines;

import U7.p;
import kotlin.coroutines.j;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;

public final class f implements k {
    public static final e Key;
    public final PooledConnectionImpl b;

    static {
        f.Key = new e(null);
    }

    public f(PooledConnectionImpl pooledConnectionImpl0) {
        A.checkNotNullParameter(pooledConnectionImpl0, "connectionWrapper");
        super();
        this.b = pooledConnectionImpl0;
    }

    @Override  // kotlin.coroutines.k
    public Object fold(Object object0, p p0) {
        return j.fold(this, object0, p0);
    }

    @Override  // kotlin.coroutines.k
    public k get(l l0) {
        return j.get(this, l0);
    }

    public final PooledConnectionImpl getConnectionWrapper() {
        return this.b;
    }

    @Override  // kotlin.coroutines.k
    public l getKey() {
        return f.Key;
    }

    @Override  // kotlin.coroutines.k
    public m minusKey(l l0) {
        return j.minusKey(this, l0);
    }

    @Override  // kotlin.coroutines.k
    public m plus(m m0) {
        return j.plus(this, m0);
    }
}

