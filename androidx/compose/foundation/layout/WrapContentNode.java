package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import Z7.B;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.A;
import g0.c;
import g0.d;
import g0.u;
import kotlin.L;

public final class WrapContentNode extends v implements K {
    public Direction o;
    public boolean p;
    public p q;

    public WrapContentNode(Direction direction0, boolean z, p p0) {
        super();
        this.o = direction0;
        this.p = z;
        this.q = p0;
    }

    public final p getAlignmentCallback() {
        return this.q;
    }

    public final Direction getDirection() {
        return this.o;
    }

    public final boolean getUnbounded() {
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
        Direction direction0 = Direction.Vertical;
        int v1 = 0;
        int v2 = this.o == direction0 ? c.getMinWidth-impl(v) : 0;
        Direction direction1 = Direction.Horizontal;
        if(this.o == direction1) {
            v1 = c.getMinHeight-impl(v);
        }
        int v3 = 0x7FFFFFFF;
        int v4 = this.o == direction0 || !this.p ? c.getMaxWidth-impl(v) : 0x7FFFFFFF;
        if(this.o == direction1 || !this.p) {
            v3 = c.getMaxHeight-impl(v);
        }
        N0 n00 = m00.measure-BRTryo0(d.Constraints(v2, v4, v1, v3));
        int v5 = B.coerceIn(n00.getWidth(), c.getMinWidth-impl(v), c.getMaxWidth-impl(v));
        int v6 = B.coerceIn(n00.getHeight(), c.getMinHeight-impl(v), c.getMaxHeight-impl(v));
        return q0.layout$default(q00, v5, v6, null, new l(v5, n00, v6, q00) {
            final N0 $placeable;
            final q0 $this_measure;
            final int $wrapperHeight;
            final int $wrapperWidth;

            {
                WrapContentNode.this = wrapContentNode0;
                this.$wrapperWidth = v;
                this.$placeable = n00;
                this.$wrapperHeight = v1;
                this.$this_measure = q00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                long v = ((u)WrapContentNode.this.getAlignmentCallback().invoke(A.box-impl(g0.B.IntSize(this.$wrapperWidth - this.$placeable.getWidth(), this.$wrapperHeight - this.$placeable.getHeight())), this.$this_measure.getLayoutDirection())).unbox-impl();
                M0.place-70tqf50$default(m00, this.$placeable, v, 0.0f, 2, null);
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

    public final void setAlignmentCallback(p p0) {
        this.q = p0;
    }

    public final void setDirection(Direction direction0) {
        this.o = direction0;
    }

    public final void setUnbounded(boolean z) {
        this.p = z;
    }
}

