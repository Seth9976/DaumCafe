package androidx.compose.ui.layout;

import U7.p;
import W7.b;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AlignmentLineKt.LastBaseline.1 extends FunctionReferenceImpl implements p {
    public static final AlignmentLineKt.LastBaseline.1 INSTANCE;

    static {
        AlignmentLineKt.LastBaseline.1.INSTANCE = new AlignmentLineKt.LastBaseline.1();
    }

    public AlignmentLineKt.LastBaseline.1() {
        super(2, b.class, "max", "max(II)I", 1);
    }

    public final Integer invoke(int v, int v1) {
        return Math.max(v, v1);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
    }
}

