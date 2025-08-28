package androidx.compose.animation.core;

import O.r;
import O.s;
import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/j;", "it", "LO/r;", "invoke-7Ah8Wj8", "(Landroidx/compose/animation/core/j;)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.SizeToVector.2 extends Lambda implements l {
    public static final VectorConvertersKt.SizeToVector.2 INSTANCE;

    static {
        VectorConvertersKt.SizeToVector.2.INSTANCE = new VectorConvertersKt.SizeToVector.2();
    }

    public VectorConvertersKt.SizeToVector.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return r.box-impl(this.invoke-7Ah8Wj8(((j)object0)));
    }

    public final long invoke-7Ah8Wj8(j j0) {
        return s.Size(j0.getV1(), j0.getV2());
    }
}

