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
import g0.u;
import kotlin.L;

public final class OffsetPxNode extends v implements K {
    public l o;
    public boolean p;

    public OffsetPxNode(l l0, boolean z) {
        super();
        this.o = l0;
        this.p = z;
    }

    public final l getOffset() {
        return this.o;
    }

    public final boolean getRtlAware() {
        return this.p;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(q00, n00) {
            final N0 $placeable;
            final q0 $this_measure;

            {
                OffsetPxNode.this = offsetPxNode0;
                this.$this_measure = q00;
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                long v = ((u)OffsetPxNode.this.getOffset().invoke(this.$this_measure)).unbox-impl();
                if(OffsetPxNode.this.getRtlAware()) {
                    M0.placeRelativeWithLayer$default(m00, this.$placeable, u.getX-impl(v), u.getY-impl(v), 0.0f, null, 12, null);
                    return;
                }
                M0.placeWithLayer$default(m00, this.$placeable, u.getX-impl(v), u.getY-impl(v), 0.0f, null, 12, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setOffset(l l0) {
        this.o = l0;
    }

    public final void setRtlAware(boolean z) {
        this.p = z;
    }
}

