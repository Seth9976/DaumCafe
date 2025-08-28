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
import kotlin.L;
import kotlin.jvm.internal.s;

public final class PaddingNode extends v implements K {
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public PaddingNode(float f, float f1, float f2, float f3, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        this(f, f1, f2, f3, z, null);
    }

    public PaddingNode(float f, float f1, float f2, float f3, boolean z, s s0) {
        super();
        this.o = f;
        this.p = f1;
        this.q = f2;
        this.r = f3;
        this.s = z;
    }

    public final float getBottom-D9Ej5fM() {
        return this.r;
    }

    public final float getEnd-D9Ej5fM() {
        return this.q;
    }

    public final boolean getRtlAware() {
        return this.s;
    }

    public final float getStart-D9Ej5fM() {
        return this.o;
    }

    public final float getTop-D9Ej5fM() {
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
        int v1 = q00.roundToPx-0680j_4(this.o);
        int v2 = q00.roundToPx-0680j_4(this.q) + v1;
        int v3 = q00.roundToPx-0680j_4(this.p);
        int v4 = q00.roundToPx-0680j_4(this.r) + v3;
        N0 n00 = m00.measure-BRTryo0(d.offset-NN6Ew-U(v, -v2, -v4));
        return q0.layout$default(q00, d.constrainWidth-K40F9xA(v, n00.getWidth() + v2), d.constrainHeight-K40F9xA(v, n00.getHeight() + v4), null, new l(n00, q00) {
            final N0 $placeable;
            final q0 $this_measure;

            {
                PaddingNode.this = paddingNode0;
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
                if(PaddingNode.this.getRtlAware()) {
                    int v = this.$this_measure.roundToPx-0680j_4(PaddingNode.this.getStart-D9Ej5fM());
                    int v1 = this.$this_measure.roundToPx-0680j_4(PaddingNode.this.getTop-D9Ej5fM());
                    M0.placeRelative$default(m00, this.$placeable, v, v1, 0.0f, 4, null);
                    return;
                }
                int v2 = this.$this_measure.roundToPx-0680j_4(PaddingNode.this.getStart-D9Ej5fM());
                int v3 = this.$this_measure.roundToPx-0680j_4(PaddingNode.this.getTop-D9Ej5fM());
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

    public final void setBottom-0680j_4(float f) {
        this.r = f;
    }

    public final void setEnd-0680j_4(float f) {
        this.q = f;
    }

    public final void setRtlAware(boolean z) {
        this.s = z;
    }

    public final void setStart-0680j_4(float f) {
        this.o = f;
    }

    public final void setTop-0680j_4(float f) {
        this.p = f;
    }
}

