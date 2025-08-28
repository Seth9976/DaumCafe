package androidx.compose.foundation.layout;

import U7.l;
import Z7.B;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.c;
import g0.d;
import g0.j;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class UnspecifiedConstraintsNode extends v implements K {
    public float o;
    public float p;

    public UnspecifiedConstraintsNode(float f, float f1, int v, s s0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        this(f, f1, null);
    }

    public UnspecifiedConstraintsNode(float f, float f1, s s0) {
        super();
        this.o = f;
        this.p = f1;
    }

    public final float getMinHeight-D9Ej5fM() {
        return this.p;
    }

    public final float getMinWidth-D9Ej5fM() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        int v1 = j0.maxIntrinsicHeight(v);
        return j.equals-impl0(this.p, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtLeast(v1, 0) : B.coerceAtLeast(v1, k0.roundToPx-0680j_4(this.p));
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        int v1 = j0.maxIntrinsicWidth(v);
        return j.equals-impl0(this.o, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtLeast(v1, 0) : B.coerceAtLeast(v1, k0.roundToPx-0680j_4(this.o));
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(d.Constraints((j.equals-impl0(this.o, j.Companion.getUnspecified-D9Ej5fM()) || c.getMinWidth-impl(v) != 0 ? c.getMinWidth-impl(v) : B.coerceAtLeast(B.coerceAtMost(q00.roundToPx-0680j_4(this.o), c.getMaxWidth-impl(v)), 0)), c.getMaxWidth-impl(v), (j.equals-impl0(this.p, j.Companion.getUnspecified-D9Ej5fM()) || c.getMinHeight-impl(v) != 0 ? c.getMinHeight-impl(v) : B.coerceAtLeast(B.coerceAtMost(q00.roundToPx-0680j_4(this.p), c.getMaxHeight-impl(v)), 0)), c.getMaxHeight-impl(v)));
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
                M0.placeRelative$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        int v1 = j0.minIntrinsicHeight(v);
        return j.equals-impl0(this.p, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtLeast(v1, 0) : B.coerceAtLeast(v1, k0.roundToPx-0680j_4(this.p));
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        int v1 = j0.minIntrinsicWidth(v);
        return j.equals-impl0(this.o, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtLeast(v1, 0) : B.coerceAtLeast(v1, k0.roundToPx-0680j_4(this.o));
    }

    public final void setMinHeight-0680j_4(float f) {
        this.p = f;
    }

    public final void setMinWidth-0680j_4(float f) {
        this.o = f;
    }
}

