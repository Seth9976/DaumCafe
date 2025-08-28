package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.checker.h;
import kotlin.reflect.jvm.internal.impl.types.checker.q;

public final class d {
    public final v0 a;
    public final L b;
    public final L c;

    public d(v0 v00, L l0, L l1) {
        A.checkNotNullParameter(v00, "typeParameter");
        A.checkNotNullParameter(l0, "inProjection");
        A.checkNotNullParameter(l1, "outProjection");
        super();
        this.a = v00;
        this.b = l0;
        this.c = l1;
    }

    public final L getInProjection() {
        return this.b;
    }

    public final L getOutProjection() {
        return this.c;
    }

    public final v0 getTypeParameter() {
        return this.a;
    }

    public final boolean isConsistent() {
        return ((q)h.DEFAULT).isSubtypeOf(this.b, this.c);
    }
}

