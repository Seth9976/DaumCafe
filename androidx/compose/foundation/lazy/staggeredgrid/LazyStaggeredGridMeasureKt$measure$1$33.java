package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.ui.layout.M0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyStaggeredGridMeasureKt.measure.1.33 extends Lambda implements l {
    final List $positionedItems;
    final n $this_measure;

    public LazyStaggeredGridMeasureKt.measure.1.33(List list0, n n0) {
        this.$positionedItems = list0;
        this.$this_measure = n0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        List list0 = this.$positionedItems;
        n n0 = this.$this_measure;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((t)list0.get(v1)).place(m00, n0);
        }
        k0.attachToScope-impl(this.$this_measure.getState().getPlacementScopeInvalidator-zYiylxw$foundation_release());
    }
}

