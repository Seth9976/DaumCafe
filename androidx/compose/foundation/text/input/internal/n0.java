package androidx.compose.foundation.text.input.internal;

import O.l;
import Z7.B;
import Z7.q;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.b;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.Q;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.r;
import androidx.compose.ui.node.t;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.e;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;

public final class n0 extends m implements K, f1, h, r, t {
    public static final int $stable = 8;
    public N0 A;
    public h0 B;
    public l C;
    public int D;
    public final androidx.compose.foundation.text.input.internal.selection.h E;
    public boolean q;
    public boolean r;
    public TextLayoutState s;
    public TransformedTextFieldState t;
    public TextFieldSelectionState u;
    public P v;
    public boolean w;
    public ScrollState x;
    public Orientation y;
    public final CursorAnimationState z;

    public n0(boolean z, boolean z1, TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, P p0, boolean z2, ScrollState scrollState0, Orientation orientation0) {
        super();
        this.q = z;
        this.r = z1;
        this.s = textLayoutState0;
        this.t = transformedTextFieldState0;
        this.u = textFieldSelectionState0;
        this.v = p0;
        this.w = z2;
        this.x = scrollState0;
        this.y = orientation0;
        this.z = new CursorAnimationState();
        this.C = new l(-1.0f, -1.0f, -1.0f, -1.0f);
        this.E = (androidx.compose.foundation.text.input.internal.selection.h)this.b(b.textFieldMagnifierNode(this.t, this.u, this.s, this.q || this.r));
    }

    public static final CursorAnimationState access$getCursorAnimation$p(n0 n00) {
        return n00.z;
    }

    public static final ScrollState access$getScrollState$p(n0 n00) {
        return n00.x;
    }

    public static final TransformedTextFieldState access$getTextFieldState$p(n0 n00) {
        return n00.t;
    }

    public static final TextLayoutState access$getTextLayoutState$p(n0 n00) {
        return n00.s;
    }

    public static final void access$updateScrollState-tIlFzwE(n0 n00, e e0, int v, int v1, long v2, LayoutDirection layoutDirection0) {
        float f3;
        float f;
        int v3;
        n00.x.setMaxValue$foundation_release(v1 - v);
        if(n00.B == null || h0.getEnd-impl(v2) != h0.getEnd-impl(n00.B.unbox-impl())) {
            v3 = h0.getEnd-impl(v2);
        }
        else if(n00.B == null || h0.getStart-impl(v2) != h0.getStart-impl(n00.B.unbox-impl())) {
            v3 = h0.getStart-impl(v2);
        }
        else if(v1 != n00.D) {
            v3 = h0.getStart-impl(v2);
        }
        else {
            v3 = -1;
        }
        if(v3 >= 0 && n00.e()) {
            a0 a00 = n00.s.getLayoutResult();
            if(a00 != null) {
                boolean z = false;
                l l0 = a00.getCursorRect(B.coerceIn(v3, new q(0, a00.getLayoutInput().getText().length())));
                l l1 = m0.access$getCursorRectInScroller(e0, l0, layoutDirection0 == LayoutDirection.Rtl, v1);
                if(l1.getLeft() != n00.C.getLeft() || l1.getTop() != n00.C.getTop() || v1 != n00.D) {
                    if(n00.y == Orientation.Vertical) {
                        z = true;
                        f = l1.getTop();
                    }
                    else {
                        f = l1.getLeft();
                    }
                    float f1 = z ? l1.getBottom() : l1.getRight();
                    int v4 = n00.x.getValue();
                    float f2 = (float)(v4 + v);
                    if(f1 <= f2) {
                        int v5 = Float.compare(f, v4);
                        if(v5 < 0 && f1 - f > ((float)v)) {
                            f3 = f1 - f2;
                        }
                        else {
                            f3 = v5 >= 0 || f1 - f > ((float)v) ? 0.0f : f - ((float)v4);
                        }
                    }
                    else {
                        f3 = f1 - f2;
                    }
                    n00.B = h0.box-impl(v2);
                    n00.C = l1;
                    n00.D = v1;
                    V v6 = n00.getCoroutineScope();
                    TextFieldCoreModifierNode.updateScrollState.1 textFieldCoreModifierNode$updateScrollState$10 = new TextFieldCoreModifierNode.updateScrollState.1(n00, f3, l0, null);
                    kotlinx.coroutines.l.launch$default(v6, null, CoroutineStart.UNDISPATCHED, textFieldCoreModifierNode$updateScrollState$10, 1, null);
                }
            }
        }
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        this.E.applySemantics(w0);
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        ((Y)f0).drawContent();
        androidx.compose.foundation.text.input.l l0 = this.t.getVisualText();
        a0 a00 = this.s.getLayoutResult();
        if(a00 == null) {
            return;
        }
        Pair pair0 = l0.getHighlight();
        if(pair0 != null) {
            int v = ((androidx.compose.foundation.text.input.w)pair0.component1()).unbox-impl();
            long v1 = ((h0)pair0.component2()).unbox-impl();
            if(!h0.getCollapsed-impl(v1)) {
                U0 u00 = a00.getPathForRange(h0.getMin-impl(v1), h0.getMax-impl(v1));
                if(androidx.compose.foundation.text.input.w.equals-impl0(v, androidx.compose.foundation.text.input.w.Companion.getHandwritingDeletePreview-s-xJuwY())) {
                    P p0 = a00.getLayoutInput().getStyle().getBrush();
                    if(p0 == null) {
                        long v2 = a00.getLayoutInput().getStyle().getColor-0d7_KjU();
                        if(v2 == 16L) {
                            v2 = b0.Companion.getBlack-0d7_KjU();
                        }
                        DrawScope.drawPath-LG529CI$default(((Y)f0), u00, b0.copy-wmQWz5c$default(v2, b0.getAlpha-impl(v2) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
                    }
                    else {
                        DrawScope.drawPath-GBMwjPU$default(((Y)f0), u00, p0, 0.2f, null, null, 0, 56, null);
                    }
                }
                else {
                    DrawScope.drawPath-LG529CI$default(((Y)f0), u00, ((W)i.currentValueOf(this, X.getLocalTextSelectionColors())).getBackgroundColor-0d7_KjU(), 0.0f, null, null, 0, 60, null);
                }
            }
        }
        if(h0.getCollapsed-impl(l0.getSelection-d9O1mEE())) {
            T t0 = ((androidx.compose.ui.graphics.drawscope.b)((Y)f0).getDrawContext()).getCanvas();
            f0.INSTANCE.paint(t0, a00);
            if(l0.shouldShowSelection()) {
                float f1 = this.z.getCursorAlpha();
                if(f1 != 0.0f && this.e()) {
                    l l1 = this.u.getCursorRect();
                    DrawScope.drawLine-1RTmtNc$default(((Y)f0), this.v, l1.getTopCenter-F1C5BW0(), l1.getBottomCenter-F1C5BW0(), l1.getWidth(), 0, null, f1, null, 0, 0x1B0, null);
                }
            }
        }
        else {
            if(l0.shouldShowSelection()) {
                long v3 = l0.getSelection-d9O1mEE();
                int v4 = h0.getMin-impl(v3);
                int v5 = h0.getMax-impl(v3);
                if(v4 != v5) {
                    long v6 = ((W)i.currentValueOf(this, X.getLocalTextSelectionColors())).getBackgroundColor-0d7_KjU();
                    DrawScope.drawPath-LG529CI$default(((Y)f0), a00.getPathForRange(v4, v5), v6, 0.0f, null, null, 0, 60, null);
                }
            }
            T t1 = ((androidx.compose.ui.graphics.drawscope.b)((Y)f0).getDrawContext()).getCanvas();
            f0.INSTANCE.paint(t1, a00);
        }
        this.E.draw(((Y)f0));
    }

    // 去混淆评级： 低(40)
    public final boolean e() {
        return this.w && (this.q || this.r) && m0.access$isSpecified(this.v);
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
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
    public o0 measure-3p2s80s(q0 q00, androidx.compose.ui.layout.m0 m00, long v) {
        if(this.y == Orientation.Vertical) {
            androidx.compose.ui.layout.N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0x7FFFFFFF, 7, null));
            int v1 = Math.min(n00.getHeight(), c.getMaxHeight-impl(v));
            return q0.layout$default(q00, n00.getWidth(), v1, null, new TextFieldCoreModifierNode.measureVerticalScroll.1(this, q00, v1, n00), 4, null);
        }
        androidx.compose.ui.layout.N0 n01 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0x7FFFFFFF, 0, 0, 13, null));
        int v2 = Math.min(n01.getWidth(), c.getMaxWidth-impl(v));
        return q0.layout$default(q00, v2, n01.getHeight(), null, new TextFieldCoreModifierNode.measureHorizontalScroll.1(this, q00, v2, n01), 4, null);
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
    public void onAttach() {
        if(this.q && this.e()) {
            this.A = kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new TextFieldCoreModifierNode.startCursorJob.1(this, null), 3, null);
        }
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        this.s.setCoreNodeCoordinates(n0);
        this.E.onGloballyPositioned(n0);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void updateNode(boolean z, boolean z1, TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, P p0, boolean z2, ScrollState scrollState0, Orientation orientation0) {
        boolean z3 = this.e();
        boolean z4 = this.q;
        TransformedTextFieldState transformedTextFieldState1 = this.t;
        TextLayoutState textLayoutState1 = this.s;
        TextFieldSelectionState textFieldSelectionState1 = this.u;
        ScrollState scrollState1 = this.x;
        this.q = z;
        this.r = z1;
        this.s = textLayoutState0;
        this.t = transformedTextFieldState0;
        this.u = textFieldSelectionState0;
        this.v = p0;
        this.w = z2;
        this.x = scrollState0;
        this.y = orientation0;
        this.E.update(transformedTextFieldState0, textFieldSelectionState0, textLayoutState0, z || z1);
        if(!this.e()) {
            N0 n00 = this.A;
            if(n00 != null) {
                L0.cancel$default(n00, null, 1, null);
            }
            this.A = null;
            this.z.cancelAndHide();
        }
        else if(!z4 || !A.areEqual(transformedTextFieldState1, transformedTextFieldState0) || !z3) {
            this.A = kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new TextFieldCoreModifierNode.startCursorJob.1(this, null), 3, null);
        }
        if(!A.areEqual(transformedTextFieldState1, transformedTextFieldState0) || !A.areEqual(textLayoutState1, textLayoutState0) || !A.areEqual(textFieldSelectionState1, textFieldSelectionState0) || !A.areEqual(scrollState1, scrollState0)) {
            Q.invalidateMeasurement(this);
        }
    }
}

