package androidx.compose.material3.internal;

import U7.l;
import U7.q;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.d;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/q0;", "Landroidx/compose/ui/layout/m0;", "measurable", "Lg0/c;", "constraints", "Landroidx/compose/ui/layout/o0;", "invoke-3p2s80s", "(Landroidx/compose/ui/layout/q0;Landroidx/compose/ui/layout/m0;J)Landroidx/compose/ui/layout/o0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.1 extends Lambda implements q {
    public static final AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.1 INSTANCE;

    static {
        AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.1.INSTANCE = new AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.1();
    }

    public AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
    }

    public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
        int v1 = q00.roundToPx-0680j_4(androidx.compose.material3.internal.c.getHorizontalSemanticsBoundsPadding());
        N0 n00 = m00.measure-BRTryo0(d.offset-NN6Ew-U(v, v1 * 2, 0));
        return q0.layout$default(q00, n00.getWidth() - v1 * 2, n00.getHeight(), null, new l(v1) {
            final int $paddingPx;
            final N0 $placeable;

            {
                this.$placeable = n00;
                this.$paddingPx = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.place$default(m00, this.$placeable, -this.$paddingPx, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }
}

