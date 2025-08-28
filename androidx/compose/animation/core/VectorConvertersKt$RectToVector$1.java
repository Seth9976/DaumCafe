package androidx.compose.animation.core;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Landroidx/compose/animation/core/l;", "invoke", "(LO/l;)Landroidx/compose/animation/core/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.RectToVector.1 extends Lambda implements l {
    public static final VectorConvertersKt.RectToVector.1 INSTANCE;

    static {
        VectorConvertersKt.RectToVector.1.INSTANCE = new VectorConvertersKt.RectToVector.1();
    }

    public VectorConvertersKt.RectToVector.1() {
        super(1);
    }

    public final androidx.compose.animation.core.l invoke(O.l l0) {
        return new androidx.compose.animation.core.l(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((O.l)object0));
    }
}

