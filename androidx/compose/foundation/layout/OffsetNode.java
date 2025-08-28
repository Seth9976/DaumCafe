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
import kotlin.L;
import kotlin.jvm.internal.s;

public final class OffsetNode extends v implements K {
    public float o;
    public float p;
    public boolean q;

    public OffsetNode(float f, float f1, boolean z, s s0) {
        super();
        this.o = f;
        this.p = f1;
        this.q = z;
    }

    public final boolean getRtlAware() {
        return this.q;
    }

    public final float getX-D9Ej5fM() {
        return this.o;
    }

    public final float getY-D9Ej5fM() {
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
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(n00, q00) {
            final N0 $placeable;
            final q0 $this_measure;

            {
                OffsetNode.this = offsetNode0;
                this.$placeable = n00;
                this.$this_measure = q00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                if(OffsetNode.this.getRtlAware()) {
                    int v = this.$this_measure.roundToPx-0680j_4(OffsetNode.this.getX-D9Ej5fM());
                    int v1 = this.$this_measure.roundToPx-0680j_4(OffsetNode.this.getY-D9Ej5fM());
                    M0.placeRelative$default(m00, this.$placeable, v, v1, 0.0f, 4, null);
                    return;
                }
                int v2 = this.$this_measure.roundToPx-0680j_4(OffsetNode.this.getX-D9Ej5fM());
                int v3 = this.$this_measure.roundToPx-0680j_4(OffsetNode.this.getY-D9Ej5fM());
                M0.place$default(m00, this.$placeable, v2, v3, 0.0f, 4, null);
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

    public final void setRtlAware(boolean z) {
        this.q = z;
    }

    public final void setX-0680j_4(float f) {
        this.o = f;
    }

    public final void setY-0680j_4(float f) {
        this.p = f;
    }
}

