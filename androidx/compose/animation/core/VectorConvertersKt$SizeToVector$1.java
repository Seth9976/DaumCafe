package androidx.compose.animation.core;

import O.r;
import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/r;", "it", "Landroidx/compose/animation/core/j;", "invoke-uvyYCjk", "(J)Landroidx/compose/animation/core/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.SizeToVector.1 extends Lambda implements l {
    public static final VectorConvertersKt.SizeToVector.1 INSTANCE;

    static {
        VectorConvertersKt.SizeToVector.1.INSTANCE = new VectorConvertersKt.SizeToVector.1();
    }

    public VectorConvertersKt.SizeToVector.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-uvyYCjk(((r)object0).unbox-impl());
    }

    public final j invoke-uvyYCjk(long v) {
        return new j(r.getWidth-impl(v), r.getHeight-impl(v));
    }
}

