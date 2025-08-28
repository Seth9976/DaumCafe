package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.F;
import g0.j;
import kotlin.jvm.internal.s;

public final class c extends v implements K {
    public b o;
    public long p;
    public long q;

    public c(b b0, long v, long v1, s s0) {
        super();
        this.o = b0;
        this.p = v;
        this.q = v1;
    }

    public final long getAfter-XSAIIZE() {
        return this.q;
    }

    public final b getAlignmentLine() {
        return this.o;
    }

    public final long getBefore-XSAIIZE() {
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
        b b0 = this.o;
        float f = F.isUnspecified--R2X_6o(this.p) ? j.Companion.getUnspecified-D9Ej5fM() : q00.toDp-GaN1DYA(this.p);
        return F.isUnspecified--R2X_6o(this.q) ? AlignmentLineKt.access$alignmentLineOffsetMeasure-tjqqzMA(q00, b0, f, j.Companion.getUnspecified-D9Ej5fM(), m00, v) : AlignmentLineKt.access$alignmentLineOffsetMeasure-tjqqzMA(q00, b0, f, q00.toDp-GaN1DYA(this.q), m00, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setAfter--R2X_6o(long v) {
        this.q = v;
    }

    public final void setAlignmentLine(b b0) {
        this.o = b0;
    }

    public final void setBefore--R2X_6o(long v) {
        this.p = v;
    }
}

