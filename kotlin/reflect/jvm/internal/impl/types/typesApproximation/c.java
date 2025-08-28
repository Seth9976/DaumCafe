package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b;
import kotlin.reflect.jvm.internal.impl.types.A0;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class c extends A0 {
    @Override  // kotlin.reflect.jvm.internal.impl.types.A0
    public E0 get(x0 x00) {
        A.checkNotNullParameter(x00, "key");
        b b0 = x00 instanceof b ? ((b)x00) : null;
        if(b0 == null) {
            return null;
        }
        if(b0.getProjection().isStarProjection()) {
            L l0 = b0.getProjection().getType();
            return new G0(Variance.OUT_VARIANCE, l0);
        }
        return b0.getProjection();
    }
}

