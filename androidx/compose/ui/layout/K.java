package androidx.compose.ui.layout;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.ui.v;
import g0.A;
import g0.c;

public final class k extends v implements ApproachLayoutModifierNode {
    public q o;
    public l p;
    public p q;

    public k(q q0, l l0, p p0) {
        super();
        this.o = q0;
        this.p = l0;
        this.q = p0;
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public o0 approachMeasure-3p2s80s(androidx.compose.ui.layout.l l0, m0 m00, long v) {
        return (o0)this.o.invoke(l0, m00, c.box-impl(v));
    }

    public final q getMeasureBlock() {
        return this.o;
    }

    public final l isMeasurementApproachInProgress() {
        return this.p;
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public boolean isMeasurementApproachInProgress-ozmzZPI(long v) {
        return ((Boolean)this.p.invoke(A.box-impl(v))).booleanValue();
    }

    public final p isPlacementApproachInProgress() {
        return this.q;
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public boolean isPlacementApproachInProgress(M0 m00, N n0) {
        return ((Boolean)this.q.invoke(m00, n0)).booleanValue();
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxApproachIntrinsicHeight(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.maxApproachIntrinsicHeight(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxApproachIntrinsicWidth(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.maxApproachIntrinsicWidth(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxIntrinsicHeight(K k0, J j0, int v) {
        return super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxIntrinsicWidth(K k0, J j0, int v) {
        return super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        return ApproachLayoutModifierNode.super.measure-3p2s80s(q00, m00, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minApproachIntrinsicHeight(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.minApproachIntrinsicHeight(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minApproachIntrinsicWidth(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.minApproachIntrinsicWidth(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minIntrinsicHeight(K k0, J j0, int v) {
        return super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minIntrinsicWidth(K k0, J j0, int v) {
        return super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setMeasureBlock(q q0) {
        this.o = q0;
    }

    public final void setMeasurementApproachInProgress(l l0) {
        this.p = l0;
    }

    public final void setPlacementApproachInProgress(p p0) {
        this.q = p0;
    }
}

