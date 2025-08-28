package androidx.compose.runtime;

import U7.a;

public final class c0 extends Z0 {
    public static final int $stable;
    public final M1 b;

    public c0(M1 m10, a a0) {
        super(a0);
        this.b = m10;
    }

    @Override  // androidx.compose.runtime.Z0
    public a1 defaultProvidedValue$runtime_release(Object object0) {
        return object0 == null ? new a1(this, null, true, this.b, null, null, true) : new a1(this, object0, false, this.b, null, null, true);
    }
}

