package androidx.datastore.core;

import U7.p;
import kotlin.coroutines.m;
import kotlinx.coroutines.A;

public final class x extends y {
    public final p a;
    public final A b;
    public final H c;
    public final m d;

    public x(p p0, A a0, H h0, m m0) {
        kotlin.jvm.internal.A.checkNotNullParameter(p0, "transform");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "ack");
        kotlin.jvm.internal.A.checkNotNullParameter(m0, "callerContext");
        super(null);
        this.a = p0;
        this.b = a0;
        this.c = h0;
        this.d = m0;
    }

    public final A getAck() {
        return this.b;
    }

    public final m getCallerContext() {
        return this.d;
    }

    @Override  // androidx.datastore.core.y
    public H getLastState() {
        return this.c;
    }

    public final p getTransform() {
        return this.a;
    }
}

