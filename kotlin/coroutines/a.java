package kotlin.coroutines;

import U7.p;
import kotlin.jvm.internal.A;

public abstract class a implements k {
    private final l key;

    public a(l l0) {
        A.checkNotNullParameter(l0, "key");
        super();
        this.key = l0;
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
        return this.key;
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

