package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.d;
import g0.u;
import kotlin.L;

public abstract class IntrinsicSizeModifier extends v implements K {
    public IntrinsicSizeModifier() {
        super();
    }

    public abstract long calculateContentConstraints-l58MMJ0(q0 arg1, m0 arg2, long arg3);

    public abstract boolean getEnforceIncoming();

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.maxIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.K
    public final o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        long v1 = this.calculateContentConstraints-l58MMJ0(q00, m00, v);
        if(this.getEnforceIncoming()) {
            v1 = d.constrain-N9IONVI(v, v1);
        }
        N0 n00 = m00.measure-BRTryo0(v1);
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
                long v = u.Companion.getZero-nOcc-ac();
                M0.placeRelative-70tqf50$default(m00, this.$placeable, v, 0.0f, 2, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.minIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.minIntrinsicWidth(v);
    }
}

