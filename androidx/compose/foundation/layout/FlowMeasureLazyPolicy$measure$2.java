package androidx.compose.foundation.layout;

import U7.p;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.m0;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "canExpand", "", "noOfItemsShown", "Landroidx/compose/ui/layout/m0;", "invoke", "(ZI)Landroidx/compose/ui/layout/m0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowMeasureLazyPolicy.measure.2 extends Lambda implements p {
    final Z0 $this_measure;

    public FlowMeasureLazyPolicy.measure.2(FlowMeasureLazyPolicy flowMeasureLazyPolicy0, Z0 z00) {
        FlowMeasureLazyPolicy.this = flowMeasureLazyPolicy0;
        this.$this_measure = z00;
        super(2);
    }

    public final m0 invoke(boolean z, int v) {
        p p0 = (p)s0.getOrNull(FlowMeasureLazyPolicy.access$getOverflowComposables$p(FlowMeasureLazyPolicy.this), !z);
        return p0 == null ? null : ((m0)s0.getOrNull(this.$this_measure.subcompose(z + FlowMeasureLazyPolicy.access$getItemCount$p(FlowMeasureLazyPolicy.this) + v, p0), 0));
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
    }
}

