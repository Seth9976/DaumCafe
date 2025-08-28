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
import g0.i;
import g0.j;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class SizeNode extends v implements K {
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public SizeNode(float f, float f1, float f2, float f3, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 4) != 0) {
            f2 = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 8) != 0) {
            f3 = j.Companion.getUnspecified-D9Ej5fM();
        }
        this(f, f1, f2, f3, z, null);
    }

    public SizeNode(float f, float f1, float f2, float f3, boolean z, s s0) {
        super();
        this.o = f;
        this.p = f1;
        this.q = f2;
        this.r = f3;
        this.s = z;
    }

    public final long b(androidx.compose.ui.layout.K k0) {
        int v3;
        i i0 = j.Companion;
        int v = 0;
        int v1 = j.equals-impl0(this.q, i0.getUnspecified-D9Ej5fM()) ? 0x7FFFFFFF : B.coerceAtLeast(k0.roundToPx-0680j_4(this.q), 0);
        int v2 = j.equals-impl0(this.r, i0.getUnspecified-D9Ej5fM()) ? 0x7FFFFFFF : B.coerceAtLeast(k0.roundToPx-0680j_4(this.r), 0);
        if(j.equals-impl0(this.o, i0.getUnspecified-D9Ej5fM())) {
            v3 = 0;
        }
        else {
            v3 = B.coerceAtLeast(B.coerceAtMost(k0.roundToPx-0680j_4(this.o), v1), 0);
            if(v3 == 0x7FFFFFFF) {
                v3 = 0;
            }
        }
        if(!j.equals-impl0(this.p, i0.getUnspecified-D9Ej5fM())) {
            int v4 = B.coerceAtLeast(B.coerceAtMost(k0.roundToPx-0680j_4(this.p), v2), 0);
            if(v4 != 0x7FFFFFFF) {
                v = v4;
            }
        }
        return d.Constraints(v3, v1, v, v2);
    }

    public final boolean getEnforceIncoming() {
        return this.s;
    }

    public final float getMaxHeight-D9Ej5fM() {
        return this.r;
    }

    public final float getMaxWidth-D9Ej5fM() {
        return this.q;
    }

    public final float getMinHeight-D9Ej5fM() {
        return this.p;
    }

    public final float getMinWidth-D9Ej5fM() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        long v1 = this.b(k0);
        return c.getHasFixedHeight-impl(v1) ? c.getMaxHeight-impl(v1) : d.constrainHeight-K40F9xA(v1, j0.maxIntrinsicHeight(v));
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        long v1 = this.b(k0);
        return c.getHasFixedWidth-impl(v1) ? c.getMaxWidth-impl(v1) : d.constrainWidth-K40F9xA(v1, j0.maxIntrinsicWidth(v));
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        long v1 = this.b(q00);
        N0 n00 = m00.measure-BRTryo0((this.s ? d.constrain-N9IONVI(v, v1) : d.Constraints((j.equals-impl0(this.o, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtMost(c.getMinWidth-impl(v), c.getMaxWidth-impl(v1)) : c.getMinWidth-impl(v1)), (j.equals-impl0(this.q, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtLeast(c.getMaxWidth-impl(v), c.getMinWidth-impl(v1)) : c.getMaxWidth-impl(v1)), (j.equals-impl0(this.p, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtMost(c.getMinHeight-impl(v), c.getMaxHeight-impl(v1)) : c.getMinHeight-impl(v1)), (j.equals-impl0(this.r, j.Companion.getUnspecified-D9Ej5fM()) ? B.coerceAtLeast(c.getMaxHeight-impl(v), c.getMinHeight-impl(v1)) : c.getMaxHeight-impl(v1)))));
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
        long v1 = this.b(k0);
        return c.getHasFixedHeight-impl(v1) ? c.getMaxHeight-impl(v1) : d.constrainHeight-K40F9xA(v1, j0.minIntrinsicHeight(v));
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        long v1 = this.b(k0);
        return c.getHasFixedWidth-impl(v1) ? c.getMaxWidth-impl(v1) : d.constrainWidth-K40F9xA(v1, j0.minIntrinsicWidth(v));
    }

    public final void setEnforceIncoming(boolean z) {
        this.s = z;
    }

    public final void setMaxHeight-0680j_4(float f) {
        this.r = f;
    }

    public final void setMaxWidth-0680j_4(float f) {
        this.q = f;
    }

    public final void setMinHeight-0680j_4(float f) {
        this.p = f;
    }

    public final void setMinWidth-0680j_4(float f) {
        this.o = f;
    }
}

