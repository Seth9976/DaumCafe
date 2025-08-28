package androidx.compose.animation.core;

import U7.l;
import g0.u;
import g0.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/j;", "it", "Lg0/u;", "invoke-Bjo55l4", "(Landroidx/compose/animation/core/j;)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.IntOffsetToVector.2 extends Lambda implements l {
    public static final VectorConvertersKt.IntOffsetToVector.2 INSTANCE;

    static {
        VectorConvertersKt.IntOffsetToVector.2.INSTANCE = new VectorConvertersKt.IntOffsetToVector.2();
    }

    public VectorConvertersKt.IntOffsetToVector.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return u.box-impl(this.invoke-Bjo55l4(((j)object0)));
    }

    public final long invoke-Bjo55l4(j j0) {
        return v.IntOffset(Math.round(j0.getV1()), Math.round(j0.getV2()));
    }
}

