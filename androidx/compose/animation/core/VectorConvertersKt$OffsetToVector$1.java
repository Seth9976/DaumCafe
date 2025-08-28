package androidx.compose.animation.core;

import O.i;
import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Landroidx/compose/animation/core/j;", "invoke-k-4lQ0M", "(J)Landroidx/compose/animation/core/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.OffsetToVector.1 extends Lambda implements l {
    public static final VectorConvertersKt.OffsetToVector.1 INSTANCE;

    static {
        VectorConvertersKt.OffsetToVector.1.INSTANCE = new VectorConvertersKt.OffsetToVector.1();
    }

    public VectorConvertersKt.OffsetToVector.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-k-4lQ0M(((i)object0).unbox-impl());
    }

    public final j invoke-k-4lQ0M(long v) {
        return new j(i.getX-impl(v), i.getY-impl(v));
    }
}

