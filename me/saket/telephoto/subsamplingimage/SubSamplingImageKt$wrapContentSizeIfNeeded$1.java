package me.saket.telephoto.subsamplingimage;

import U7.l;
import U7.q;
import Z7.B;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.A;
import g0.c;
import g0.d;
import g0.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import me.saket.telephoto.subsamplingimage.internal.n;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/q0;", "Landroidx/compose/ui/layout/m0;", "measurable", "Lg0/c;", "constraints", "Landroidx/compose/ui/layout/o0;", "invoke-3p2s80s", "(Landroidx/compose/ui/layout/q0;Landroidx/compose/ui/layout/m0;J)Landroidx/compose/ui/layout/o0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SubSamplingImageKt.wrapContentSizeIfNeeded.1 extends Lambda implements q {
    final A $imageSize;

    public SubSamplingImageKt.wrapContentSizeIfNeeded.1(A a0) {
        this.$imageSize = a0;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
    }

    public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
        kotlin.jvm.internal.A.checkNotNullParameter(q00, "$this$layout");
        kotlin.jvm.internal.A.checkNotNullParameter(m00, "measurable");
        if(!SubSamplingImageKt.access$getHasFixedSize-BRTryo0(v)) {
            float f = B.coerceAtMost(Math.min(((float)c.getMaxWidth-impl(v)) / ((float)A.getWidth-impl(this.$imageSize.unbox-impl())), ((float)c.getMaxHeight-impl(v)) / ((float)A.getHeight-impl(this.$imageSize.unbox-impl()))), 1.0f);
            v = d.constrain-N9IONVI(v, d.Constraints$default(n.toCeilInt(((float)A.getWidth-impl(this.$imageSize.unbox-impl())) * f), 0, n.toCeilInt(f * ((float)A.getHeight-impl(this.$imageSize.unbox-impl()))), 0, 10, null));
        }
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
                kotlin.jvm.internal.A.checkNotNullParameter(m00, "$this$layout");
                long v = u.Companion.getZero-nOcc-ac();
                M0.place-70tqf50$default(m00, this.$placeable, v, 0.0f, 2, null);
            }
        }, 4, null);
    }
}

