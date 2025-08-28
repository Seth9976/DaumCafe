package androidx.compose.animation.core;

import U7.l;
import g0.A;
import g0.B;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/j;", "it", "Lg0/A;", "invoke-YEO4UFw", "(Landroidx/compose/animation/core/j;)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.IntSizeToVector.2 extends Lambda implements l {
    public static final VectorConvertersKt.IntSizeToVector.2 INSTANCE;

    static {
        VectorConvertersKt.IntSizeToVector.2.INSTANCE = new VectorConvertersKt.IntSizeToVector.2();
    }

    public VectorConvertersKt.IntSizeToVector.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return A.box-impl(this.invoke-YEO4UFw(((j)object0)));
    }

    public final long invoke-YEO4UFw(j j0) {
        return B.IntSize(Z7.B.coerceAtLeast(Math.round(j0.getV1()), 0), Z7.B.coerceAtLeast(Math.round(j0.getV2()), 0));
    }
}

