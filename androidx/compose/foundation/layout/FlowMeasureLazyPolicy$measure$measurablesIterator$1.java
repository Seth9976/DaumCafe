package androidx.compose.foundation.layout;

import U7.p;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.Z0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "index", "Landroidx/compose/foundation/layout/x0;", "info", "", "Landroidx/compose/ui/layout/m0;", "invoke", "(ILandroidx/compose/foundation/layout/x0;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowMeasureLazyPolicy.measure.measurablesIterator.1 extends Lambda implements p {
    final Z0 $this_measure;

    public FlowMeasureLazyPolicy.measure.measurablesIterator.1(Z0 z00, FlowMeasureLazyPolicy flowMeasureLazyPolicy0) {
        this.$this_measure = z00;
        FlowMeasureLazyPolicy.this = flowMeasureLazyPolicy0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), ((x0)object1));
    }

    public final List invoke(int v, x0 x00) {
        a a0 = b.composableLambdaInstance(0xF45F9C00, true, new p(v, x00) {
            final int $index;
            final x0 $info;

            {
                FlowMeasureLazyPolicy.this = flowMeasureLazyPolicy0;
                this.$index = v;
                this.$info = x00;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                FlowMeasureLazyPolicy.access$getGetComposable$p(FlowMeasureLazyPolicy.this).invoke(this.$index, this.$info, o0, 0);
            }
        });
        return this.$this_measure.subcompose(v, a0);
    }
}

