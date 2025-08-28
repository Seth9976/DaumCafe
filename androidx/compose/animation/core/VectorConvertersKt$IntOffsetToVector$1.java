package androidx.compose.animation.core;

import U7.l;
import g0.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lg0/u;", "it", "Landroidx/compose/animation/core/j;", "invoke--gyyYBs", "(J)Landroidx/compose/animation/core/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.IntOffsetToVector.1 extends Lambda implements l {
    public static final VectorConvertersKt.IntOffsetToVector.1 INSTANCE;

    static {
        VectorConvertersKt.IntOffsetToVector.1.INSTANCE = new VectorConvertersKt.IntOffsetToVector.1();
    }

    public VectorConvertersKt.IntOffsetToVector.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke--gyyYBs(((u)object0).unbox-impl());
    }

    public final j invoke--gyyYBs(long v) {
        return new j(((float)u.getX-impl(v)), ((float)u.getY-impl(v)));
    }
}

