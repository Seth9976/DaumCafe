package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.r0;
import kotlin.reflect.jvm.internal.impl.types.w0;
import x8.g;
import x8.i;

public final class c extends r0 {
    public final d a;
    public final O0 b;

    public c(d d0, O0 o00) {
        this.a = d0;
        this.b = o00;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.v0
    public i transformType(w0 w00, g g0) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(g0, "type");
        i i0 = this.a.lowerBoundIfFlexible(g0);
        A.checkNotNull(i0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
        L l0 = this.b.safeSubstitute(((L)i0), Variance.INVARIANT);
        A.checkNotNullExpressionValue(l0, "substitutor.safeSubstitu…VARIANT\n                )");
        i i1 = this.a.asSimpleType(l0);
        A.checkNotNull(i1);
        return i1;
    }
}

