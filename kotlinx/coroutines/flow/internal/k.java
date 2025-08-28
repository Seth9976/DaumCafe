package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.coroutines.l;
import kotlin.coroutines.m;

public final class k implements m {
    public final m b;
    public final Throwable e;

    public k(Throwable throwable0, m m0) {
        super();
        this.e = throwable0;
        this.b = m0;
    }

    @Override  // kotlin.coroutines.m
    public Object fold(Object object0, p p0) {
        return this.b.fold(object0, p0);
    }

    @Override  // kotlin.coroutines.m
    public kotlin.coroutines.k get(l l0) {
        return this.b.get(l0);
    }

    @Override  // kotlin.coroutines.m
    public m minusKey(l l0) {
        return this.b.minusKey(l0);
    }

    @Override  // kotlin.coroutines.m
    public m plus(m m0) {
        return this.b.plus(m0);
    }
}

