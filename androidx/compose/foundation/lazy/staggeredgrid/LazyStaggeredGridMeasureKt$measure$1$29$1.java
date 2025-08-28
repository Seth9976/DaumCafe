package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/t;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/t;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyStaggeredGridMeasureKt.measure.1.29.1 extends Lambda implements l {
    public static final LazyStaggeredGridMeasureKt.measure.1.29.1 INSTANCE;

    static {
        LazyStaggeredGridMeasureKt.measure.1.29.1.INSTANCE = new LazyStaggeredGridMeasureKt.measure.1.29.1();
    }

    public LazyStaggeredGridMeasureKt.measure.1.29.1() {
        super(1);
    }

    public final CharSequence invoke(t t0) {
        return String.valueOf(t0.getIndex());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((t)object0));
    }
}

