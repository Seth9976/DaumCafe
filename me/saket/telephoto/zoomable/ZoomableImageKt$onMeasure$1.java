package me.saket.telephoto.zoomable;

import O.r;
import O.s;
import U7.l;
import U7.q;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/q0;", "Landroidx/compose/ui/layout/m0;", "measurable", "Lg0/c;", "constraints", "Landroidx/compose/ui/layout/o0;", "invoke-3p2s80s", "(Landroidx/compose/ui/layout/q0;Landroidx/compose/ui/layout/m0;J)Landroidx/compose/ui/layout/o0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ZoomableImageKt.onMeasure.1 extends Lambda implements q {
    final l $action;

    public ZoomableImageKt.onMeasure.1(l l0) {
        this.$action = l0;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
    }

    public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
        long v1;
        float f = NaNf;
        A.checkNotNullParameter(q00, "$this$layout");
        A.checkNotNullParameter(m00, "measurable");
        if(c.isZero-impl(v)) {
            v1 = r.Companion.getUnspecified-NH-jbRc();
        }
        else {
            float f1 = c.getHasBoundedWidth-impl(v) ? ((float)c.getMaxWidth-impl(v)) : NaNf;
            if(c.getHasBoundedHeight-impl(v)) {
                f = (float)c.getMaxHeight-impl(v);
            }
            v1 = s.Size(f1, f);
        }
        r r0 = r.box-impl(v1);
        this.$action.invoke(r0);
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
            final N0 $placeable;

            {
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                A.checkNotNullParameter(m00, "$this$layout");
                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }
}

