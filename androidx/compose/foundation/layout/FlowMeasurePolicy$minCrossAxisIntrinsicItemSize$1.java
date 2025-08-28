package androidx.compose.foundation.layout;

import U7.q;
import androidx.compose.ui.layout.J;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0010\u0006\u001A\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "", "<anonymous parameter 0>", "w", "invoke", "(Landroidx/compose/ui/layout/J;II)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1 extends Lambda implements q {
    public static final FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1 INSTANCE;

    static {
        FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1.INSTANCE = new FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1();
    }

    public FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1() {
        super(3);
    }

    public final Integer invoke(J j0, int v, int v1) {
        return j0.minIntrinsicHeight(v1);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((J)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
    }
}

