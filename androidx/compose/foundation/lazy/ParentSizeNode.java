package androidx.compose.foundation.lazy;

import U7.l;
import androidx.compose.runtime.a2;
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
import kotlin.L;
import kotlin.jvm.internal.s;

public final class ParentSizeNode extends v implements K {
    public float o;
    public a2 p;
    public a2 q;

    public ParentSizeNode(float f, a2 a20, a2 a21) {
        super();
        this.o = f;
        this.p = a20;
        this.q = a21;
    }

    public ParentSizeNode(float f, a2 a20, a2 a21, int v, s s0) {
        if((v & 2) != 0) {
            a20 = null;
        }
        if((v & 4) != 0) {
            a21 = null;
        }
        this(f, a20, a21);
    }

    public final float getFraction() {
        return this.o;
    }

    public final a2 getHeightState() {
        return this.q;
    }

    public final a2 getWidthState() {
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
        a2 a20 = this.p;
        int v1 = a20 == null || ((Number)a20.getValue()).intValue() == 0x7FFFFFFF ? 0x7FFFFFFF : Math.round(((Number)a20.getValue()).floatValue() * this.o);
        a2 a21 = this.q;
        int v2 = a21 == null || ((Number)a21.getValue()).intValue() == 0x7FFFFFFF ? 0x7FFFFFFF : Math.round(((Number)a21.getValue()).floatValue() * this.o);
        int v3 = v1 == 0x7FFFFFFF ? c.getMinWidth-impl(v) : v1;
        int v4 = v2 == 0x7FFFFFFF ? c.getMinHeight-impl(v) : v2;
        if(v1 == 0x7FFFFFFF) {
            v1 = c.getMaxWidth-impl(v);
        }
        if(v2 == 0x7FFFFFFF) {
            v2 = c.getMaxHeight-impl(v);
        }
        N0 n00 = m00.measure-BRTryo0(d.Constraints(v3, v1, v4, v2));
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
                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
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

    public final void setFraction(float f) {
        this.o = f;
    }

    public final void setHeightState(a2 a20) {
        this.q = a20;
    }

    public final void setWidthState(a2 a20) {
        this.p = a20;
    }
}

