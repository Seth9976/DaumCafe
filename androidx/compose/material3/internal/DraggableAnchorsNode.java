package androidx.compose.material3.internal;

import U7.l;
import U7.p;
import W7.d;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.A;
import g0.B;
import g0.c;
import kotlin.L;
import kotlin.Pair;

public final class DraggableAnchorsNode extends v implements K {
    public AnchoredDraggableState o;
    public p p;
    public Orientation q;
    public boolean r;

    public DraggableAnchorsNode(AnchoredDraggableState anchoredDraggableState0, p p0, Orientation orientation0) {
        super();
        this.o = anchoredDraggableState0;
        this.p = p0;
        this.q = orientation0;
    }

    public final p getAnchors() {
        return this.p;
    }

    public final Orientation getOrientation() {
        return this.q;
    }

    public final AnchoredDraggableState getState() {
        return this.o;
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
        if(!q00.isLookingAhead() || !this.r) {
            Pair pair0 = (Pair)this.p.invoke(A.box-impl(B.IntSize(n00.getWidth(), n00.getHeight())), c.box-impl(v));
            this.o.updateAnchors(((androidx.compose.material3.internal.v)pair0.getFirst()), pair0.getSecond());
        }
        this.r = q00.isLookingAhead() || this.r;
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(this, n00) {
            final N0 $placeable;
            final q0 $this_measure;

            {
                this.$this_measure = q00;
                DraggableAnchorsNode.this = draggableAnchorsNode0;
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                float f = this.$this_measure.isLookingAhead() ? ((E)DraggableAnchorsNode.this.getState().getAnchors()).positionOf(DraggableAnchorsNode.this.getState().getTargetValue()) : DraggableAnchorsNode.this.getState().requireOffset();
                float f1 = DraggableAnchorsNode.this.getOrientation() == Orientation.Horizontal ? f : 0.0f;
                if(DraggableAnchorsNode.this.getOrientation() != Orientation.Vertical) {
                    f = 0.0f;
                }
                int v = d.roundToInt(f1);
                int v1 = d.roundToInt(f);
                M0.place$default(m00, this.$placeable, v, v1, 0.0f, 4, null);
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

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.r = false;
    }

    public final void setAnchors(p p0) {
        this.p = p0;
    }

    public final void setOrientation(Orientation orientation0) {
        this.q = orientation0;
    }

    public final void setState(AnchoredDraggableState anchoredDraggableState0) {
        this.o = anchoredDraggableState0;
    }
}

