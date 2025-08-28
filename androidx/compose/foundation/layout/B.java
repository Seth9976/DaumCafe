package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import kotlin.jvm.internal.s;

public final class b extends v implements K {
    public androidx.compose.ui.layout.b o;
    public float p;
    public float q;

    public b(androidx.compose.ui.layout.b b0, float f, float f1, s s0) {
        super();
        this.o = b0;
        this.p = f;
        this.q = f1;
    }

    public final float getAfter-D9Ej5fM() {
        return this.q;
    }

    public final androidx.compose.ui.layout.b getAlignmentLine() {
        return this.o;
    }

    public final float getBefore-D9Ej5fM() {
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
        return AlignmentLineKt.access$alignmentLineOffsetMeasure-tjqqzMA(q00, this.o, this.p, this.q, m00, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setAfter-0680j_4(float f) {
        this.q = f;
    }

    public final void setAlignmentLine(androidx.compose.ui.layout.b b0) {
        this.o = b0;
    }

    public final void setBefore-0680j_4(float f) {
        this.p = f;
    }
}

