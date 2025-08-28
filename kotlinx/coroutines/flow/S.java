package kotlinx.coroutines.flow;

import U7.l;
import U7.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public abstract class s {
    public static final l a;
    public static final p b;

    static {
        s.a = FlowKt__DistinctKt.defaultKeySelector.1.INSTANCE;
        s.b = FlowKt__DistinctKt.defaultAreEquivalent.1.INSTANCE;
    }

    public static final f a(h h0, l l0, p p0) {
        if(!(h0 instanceof f) || ((f)h0).keySelector != l0 || ((f)h0).areEquivalent != p0) {
            h0 = new f(h0, l0, p0);
        }
        return (f)h0;
    }

    public static final h distinctUntilChanged(h h0) {
        return !(h0 instanceof e0) ? s.a(h0, s.a, s.b) : h0;
    }

    public static final h distinctUntilChanged(h h0, p p0) {
        A.checkNotNull(p0, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        p p1 = (p)M.beforeCheckcastToFunctionOfArity(p0, 2);
        return s.a(h0, s.a, p1);
    }

    public static final h distinctUntilChangedBy(h h0, l l0) {
        return s.a(h0, l0, s.b);
    }
}

