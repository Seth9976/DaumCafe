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
import kotlin.L;

public final class FillNode extends v implements K {
    public Direction o;
    public float p;

    public FillNode(Direction direction0, float f) {
        super();
        this.o = direction0;
        this.p = f;
    }

    public final Direction getDirection() {
        return this.o;
    }

    public final float getFraction() {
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
        int v4;
        int v3;
        int v2;
        int v1;
        if(!c.getHasBoundedWidth-impl(v) || this.o == Direction.Vertical) {
            v1 = c.getMinWidth-impl(v);
            v2 = c.getMaxWidth-impl(v);
        }
        else {
            v1 = B.coerceIn(Math.round(((float)c.getMaxWidth-impl(v)) * this.p), c.getMinWidth-impl(v), c.getMaxWidth-impl(v));
            v2 = v1;
        }
        if(!c.getHasBoundedHeight-impl(v) || this.o == Direction.Horizontal) {
            v4 = c.getMaxHeight-impl(v);
            v3 = c.getMinHeight-impl(v);
        }
        else {
            v3 = B.coerceIn(Math.round(((float)c.getMaxHeight-impl(v)) * this.p), c.getMinHeight-impl(v), c.getMaxHeight-impl(v));
            v4 = v3;
        }
        N0 n00 = m00.measure-BRTryo0(d.Constraints(v1, v2, v3, v4));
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
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setDirection(Direction direction0) {
        this.o = direction0;
    }

    public final void setFraction(float f) {
        this.p = f;
    }
}

