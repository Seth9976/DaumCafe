package androidx.compose.foundation.lazy.layout;

import Z7.q;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;

public final class V implements a2 {
    public static final int $stable;
    public final int b;
    public final int c;
    public final D0 d;
    public int e;
    public static final U f;

    static {
        V.f = new U(null);
    }

    public V(int v, int v1, int v2) {
        super();
        this.b = v1;
        this.c = v2;
        this.d = N1.mutableStateOf(U.access$calculateNearestItemsRange(V.f, v, v1, v2), N1.structuralEqualityPolicy());
        this.e = v;
    }

    public q getValue() {
        return (q)this.d.getValue();
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.getValue();
    }

    public final void update(int v) {
        if(v != this.e) {
            this.e = v;
            q q0 = U.access$calculateNearestItemsRange(V.f, v, this.b, this.c);
            this.d.setValue(q0);
        }
    }
}

