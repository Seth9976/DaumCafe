package androidx.compose.foundation.text.modifiers;

import U7.l;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.r;
import androidx.compose.ui.node.t;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import java.util.List;

public final class i extends m implements K, r, t {
    public static final int $stable = 8;
    public SelectionController q;
    public final l r;
    public final TextAnnotatedStringNode s;

    public i(androidx.compose.ui.text.i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, l l2, int v3, kotlin.jvm.internal.s s1) {
        this(i0, k00, s0, ((v3 & 8) == 0 ? l0 : null), ((v3 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 0x20) == 0 ? z : true), ((v3 & 0x40) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x80) == 0 ? v2 : 1), ((v3 & 0x100) == 0 ? list0 : null), ((v3 & 0x200) == 0 ? l1 : null), ((v3 & 0x400) == 0 ? selectionController0 : null), ((v3 & 0x800) == 0 ? i00 : null), ((v3 & 0x1000) == 0 ? l2 : null), null);
    }

    public i(androidx.compose.ui.text.i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, l l2, kotlin.jvm.internal.s s1) {
        super();
        this.q = selectionController0;
        this.r = l2;
        this.s = (TextAnnotatedStringNode)this.b(new TextAnnotatedStringNode(i0, k00, s0, l0, v, z, v1, v2, list0, l1, selectionController0, i00, l2, null));
        if(this.q == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        this.s.drawNonExtension(f0);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.s.maxIntrinsicHeightNonExtension(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.s.maxIntrinsicWidthNonExtension(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        return this.s.measureNonExtension-3p2s80s(q00, m00, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.s.minIntrinsicHeightNonExtension(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.s.minIntrinsicWidthNonExtension(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        SelectionController selectionController0 = this.q;
        if(selectionController0 != null) {
            selectionController0.updateGlobalPosition(n0);
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void update-L09Iy8E(androidx.compose.ui.text.i i0, k0 k00, List list0, int v, int v1, boolean z, s s0, int v2, l l0, l l1, SelectionController selectionController0, i0 i00) {
        boolean z1 = this.s.updateDraw(i00, k00);
        boolean z2 = this.s.updateText$foundation_release(i0);
        boolean z3 = this.s.updateLayoutRelatedArgs-MPT68mk(k00, list0, v, v1, z, s0, v2);
        boolean z4 = this.s.updateCallbacks(l0, l1, selectionController0, this.r);
        this.s.doInvalidations(z1, z2, z3, z4);
        this.q = selectionController0;
        androidx.compose.ui.node.Q.invalidateMeasurement(this);
    }
}

