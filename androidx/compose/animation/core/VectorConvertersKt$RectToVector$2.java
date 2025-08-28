package androidx.compose.animation.core;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/l;", "it", "LO/l;", "invoke", "(Landroidx/compose/animation/core/l;)LO/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.RectToVector.2 extends Lambda implements l {
    public static final VectorConvertersKt.RectToVector.2 INSTANCE;

    static {
        VectorConvertersKt.RectToVector.2.INSTANCE = new VectorConvertersKt.RectToVector.2();
    }

    public VectorConvertersKt.RectToVector.2() {
        super(1);
    }

    public final O.l invoke(androidx.compose.animation.core.l l0) {
        return new O.l(l0.getV1(), l0.getV2(), l0.getV3(), l0.getV4());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((androidx.compose.animation.core.l)object0));
    }
}

