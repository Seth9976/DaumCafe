package androidx.compose.animation.core;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/i;", "it", "", "invoke", "(Landroidx/compose/animation/core/i;)Ljava/lang/Float;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class VectorConvertersKt.FloatToVector.2 extends Lambda implements l {
    public static final VectorConvertersKt.FloatToVector.2 INSTANCE;

    static {
        VectorConvertersKt.FloatToVector.2.INSTANCE = new VectorConvertersKt.FloatToVector.2();
    }

    public VectorConvertersKt.FloatToVector.2() {
        super(1);
    }

    public final Float invoke(i i0) {
        return i0.getValue();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }
}

