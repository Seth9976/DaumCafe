package androidx.compose.foundation.text.modifiers;

import O.m;
import U7.a;
import U7.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.c;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.r;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.v;
import g0.e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class TextAnnotatedStringNode extends v implements K, f1, r {
    public static final int $stable = 8;
    public l A;
    public Map B;
    public g C;
    public l D;
    public o E;
    public i o;
    public k0 p;
    public s q;
    public l r;
    public int s;
    public boolean t;
    public int u;
    public int v;
    public List w;
    public l x;
    public SelectionController y;
    public i0 z;

    public TextAnnotatedStringNode(i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, l l2, int v3, kotlin.jvm.internal.s s1) {
        this(i0, k00, s0, ((v3 & 8) == 0 ? l0 : null), ((v3 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 0x20) == 0 ? z : true), ((v3 & 0x40) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x80) == 0 ? v2 : 1), ((v3 & 0x100) == 0 ? list0 : null), ((v3 & 0x200) == 0 ? l1 : null), ((v3 & 0x400) == 0 ? selectionController0 : null), ((v3 & 0x800) == 0 ? i00 : null), ((v3 & 0x1000) == 0 ? l2 : null), null);
    }

    public TextAnnotatedStringNode(i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, l l2, kotlin.jvm.internal.s s1) {
        super();
        this.o = i0;
        this.p = k00;
        this.q = s0;
        this.r = l0;
        this.s = v;
        this.t = z;
        this.u = v1;
        this.v = v2;
        this.w = list0;
        this.x = l1;
        this.y = selectionController0;
        this.z = i00;
        this.A = l2;
    }

    public static final void access$invalidateForTranslate(TextAnnotatedStringNode textAnnotatedStringNode0) {
        textAnnotatedStringNode0.getClass();
        g1.invalidateSemantics(textAnnotatedStringNode0);
        androidx.compose.ui.node.Q.invalidateMeasurement(textAnnotatedStringNode0);
        androidx.compose.ui.node.s.invalidateDraw(textAnnotatedStringNode0);
    }

    public static final boolean access$setSubstitution(TextAnnotatedStringNode textAnnotatedStringNode0, i i0) {
        o o0 = textAnnotatedStringNode0.E;
        if(o0 != null) {
            if(!A.areEqual(i0, o0.getSubstitution())) {
                o0.setSubstitution(i0);
                g g0 = o0.getLayoutCache();
                if(g0 != null) {
                    g0.update-ZNqEYIc(i0, textAnnotatedStringNode0.p, textAnnotatedStringNode0.q, textAnnotatedStringNode0.s, textAnnotatedStringNode0.t, textAnnotatedStringNode0.u, textAnnotatedStringNode0.v, textAnnotatedStringNode0.w);
                    return L.INSTANCE != null;
                }
                return false;
            }
            return false;
        }
        o o1 = new o(textAnnotatedStringNode0.o, i0, false, null, 12, null);
        g g1 = new g(i0, textAnnotatedStringNode0.p, textAnnotatedStringNode0.q, textAnnotatedStringNode0.s, textAnnotatedStringNode0.t, textAnnotatedStringNode0.u, textAnnotatedStringNode0.v, textAnnotatedStringNode0.w, null);
        g1.setDensity$foundation_release(textAnnotatedStringNode0.b().getDensity$foundation_release());
        o1.setLayoutCache(g1);
        textAnnotatedStringNode0.E = o1;
        return true;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        l l0 = this.D;
        if(l0 == null) {
            l0 = new l() {
                {
                    TextAnnotatedStringNode.this = textAnnotatedStringNode0;
                    super(1);
                }

                public final Boolean invoke(List list0) {
                    a0 a00 = TextAnnotatedStringNode.this.b().getLayoutOrNull();
                    if(a00 != null) {
                        i0 i00 = TextAnnotatedStringNode.this.z;
                        a0 a01 = a0.copy-O0kMr_c$default(a00, new Z(a00.getLayoutInput().getText(), k0.merge-dA7vx0o$default(TextAnnotatedStringNode.this.p, (i00 == null ? b0.Companion.getUnspecified-0d7_KjU() : i00.invoke-0d7_KjU()), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, 0, 0, null, null, 0xFFFFFE, null), a00.getLayoutInput().getPlaceholders(), a00.getLayoutInput().getMaxLines(), a00.getLayoutInput().getSoftWrap(), a00.getLayoutInput().getOverflow-gIe3tQ8(), a00.getLayoutInput().getDensity(), a00.getLayoutInput().getLayoutDirection(), a00.getLayoutInput().getFontFamilyResolver(), a00.getLayoutInput().getConstraints-msEJaDk(), null), 0L, 2, null);
                        if(a01 != null) {
                            list0.add(a01);
                            return a01 == null ? false : true;
                        }
                    }
                    return false;
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((List)object0));
                }
            };
            this.D = l0;
        }
        SemanticsPropertiesKt.setText(w0, this.o);
        o o0 = this.E;
        if(o0 != null) {
            SemanticsPropertiesKt.setTextSubstitution(w0, o0.getSubstitution());
            SemanticsPropertiesKt.setShowingTextSubstitution(w0, o0.isShowingSubstitution());
        }
        SemanticsPropertiesKt.setTextSubstitution$default(w0, null, new l() {
            {
                TextAnnotatedStringNode.this = textAnnotatedStringNode0;
                super(1);
            }

            public final Boolean invoke(i i0) {
                TextAnnotatedStringNode.access$setSubstitution(TextAnnotatedStringNode.this, i0);
                TextAnnotatedStringNode.access$invalidateForTranslate(TextAnnotatedStringNode.this);
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }
        }, 1, null);
        SemanticsPropertiesKt.showTextSubstitution$default(w0, null, new l() {
            {
                TextAnnotatedStringNode.this = textAnnotatedStringNode0;
                super(1);
            }

            public final Boolean invoke(boolean z) {
                if(TextAnnotatedStringNode.this.getTextSubstitution$foundation_release() == null) {
                    return false;
                }
                l l0 = TextAnnotatedStringNode.this.A;
                if(l0 != null) {
                    o o0 = TextAnnotatedStringNode.this.getTextSubstitution$foundation_release();
                    A.checkNotNull(o0);
                    l0.invoke(o0);
                }
                o o1 = TextAnnotatedStringNode.this.getTextSubstitution$foundation_release();
                if(o1 != null) {
                    o1.setShowingSubstitution(z);
                }
                TextAnnotatedStringNode.access$invalidateForTranslate(TextAnnotatedStringNode.this);
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }, 1, null);
        SemanticsPropertiesKt.clearTextSubstitution$default(w0, null, new a() {
            {
                TextAnnotatedStringNode.this = textAnnotatedStringNode0;
                super(0);
            }

            public final Boolean invoke() {
                TextAnnotatedStringNode.this.clearSubstitution$foundation_release();
                TextAnnotatedStringNode.access$invalidateForTranslate(TextAnnotatedStringNode.this);
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
        SemanticsPropertiesKt.getTextLayoutResult$default(w0, null, l0, 1, null);
    }

    public final g b() {
        if(this.C == null) {
            this.C = new g(this.o, this.p, this.q, this.s, this.t, this.u, this.v, this.w, null);
        }
        g g0 = this.C;
        A.checkNotNull(g0);
        return g0;
    }

    public final g c(e e0) {
        o o0 = this.E;
        if(o0 != null && o0.isShowingSubstitution()) {
            g g0 = o0.getLayoutCache();
            if(g0 != null) {
                g0.setDensity$foundation_release(e0);
                return g0;
            }
        }
        g g1 = this.b();
        g1.setDensity$foundation_release(e0);
        return g1;
    }

    public final void clearSubstitution$foundation_release() {
        this.E = null;
    }

    public final void doInvalidations(boolean z, boolean z1, boolean z2, boolean z3) {
        if(z1 || z2 || z3) {
            this.b().update-ZNqEYIc(this.o, this.p, this.q, this.s, this.t, this.u, this.v, this.w);
        }
        if(!this.isAttached()) {
            return;
        }
        if(z1 || z && this.D != null) {
            g1.invalidateSemantics(this);
        }
        if(z1 || z2 || z3) {
            androidx.compose.ui.node.Q.invalidateMeasurement(this);
            androidx.compose.ui.node.s.invalidateDraw(this);
        }
        if(z) {
            androidx.compose.ui.node.s.invalidateDraw(this);
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        if(!this.isAttached()) {
            return;
        }
        SelectionController selectionController0 = this.y;
        if(selectionController0 != null) {
            selectionController0.draw(f0);
        }
        T t0 = ((b)f0.getDrawContext()).getCanvas();
        a0 a00 = this.c(f0).getTextLayoutResult();
        MultiParagraph multiParagraph0 = a00.getMultiParagraph();
        boolean z = a00.getHasVisualOverflow() && !Q.equals-impl0(this.s, Q.Companion.getVisible-gIe3tQ8());
        if(z) {
            O.l l0 = m.Rect-tz77jQw(O.i.Companion.getZero-F1C5BW0(), O.s.Size(g0.A.getWidth-impl(a00.getSize-YbymL2g()), g0.A.getHeight-impl(a00.getSize-YbymL2g())));
            t0.save();
            T.clipRect-mtrdD-E$default(t0, l0, 0, 2, null);
        }
        try {
            z z1 = this.p.getTextDecoration();
            if(z1 == null) {
                z1 = z.Companion.getNone();
            }
            u1 u10 = this.p.getShadow();
            if(u10 == null) {
                u10 = u1.Companion.getNone();
            }
            j j0 = this.p.getDrawStyle();
            if(j0 == null) {
                j0 = androidx.compose.ui.graphics.drawscope.m.INSTANCE;
            }
            P p0 = this.p.getBrush();
            if(p0 == null) {
                long v = this.z == null ? b0.Companion.getUnspecified-0d7_KjU() : this.z.invoke-0d7_KjU();
                if(v == 16L) {
                    v = this.p.getColor-0d7_KjU() == 16L ? b0.Companion.getBlack-0d7_KjU() : this.p.getColor-0d7_KjU();
                }
                MultiParagraph.paint-LG529CI$default(multiParagraph0, t0, v, u10, z1, j0, 0, 0x20, null);
            }
            else {
                MultiParagraph.paint-hn5TExg$default(multiParagraph0, t0, p0, this.p.getAlpha(), u10, z1, j0, 0, 0x40, null);
                goto label_35;
            label_32:
                if(!z) {
                    throw throwable0;
                }
                goto label_33;
            }
            goto label_35;
        }
        catch(Throwable throwable0) {
            goto label_32;
        }
    label_33:
        t0.restore();
        throw throwable0;
    label_35:
        if(z) {
            t0.restore();
        }
        if((this.E == null || !this.E.isShowingSubstitution() ? p.hasLinks(this.o) : false) || this.w != null && !this.w.isEmpty()) {
            ((Y)f0).drawContent();
        }
    }

    public final void drawNonExtension(f f0) {
        this.draw(f0);
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    public final o getTextSubstitution$foundation_release() {
        return this.E;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).intrinsicHeight(v, k0.getLayoutDirection());
    }

    public final int maxIntrinsicHeightNonExtension(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).maxIntrinsicWidth(k0.getLayoutDirection());
    }

    public final int maxIntrinsicWidthNonExtension(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        g g0 = this.c(q00);
        boolean z = g0.layoutWithConstraints-K40F9xA(v, q00.getLayoutDirection());
        a0 a00 = g0.getTextLayoutResult();
        a00.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts();
        if(z) {
            androidx.compose.ui.node.Q.invalidateLayer(this);
            l l0 = this.r;
            if(l0 != null) {
                l0.invoke(a00);
            }
            SelectionController selectionController0 = this.y;
            if(selectionController0 != null) {
                selectionController0.updateTextLayout(a00);
            }
            Map map0 = this.B;
            if(map0 == null) {
                map0 = new LinkedHashMap(2);
            }
            map0.put(c.getFirstBaseline(), Math.round(a00.getFirstBaseline()));
            map0.put(c.getLastBaseline(), Math.round(a00.getLastBaseline()));
            this.B = map0;
        }
        l l1 = this.x;
        if(l1 != null) {
            l1.invoke(a00.getPlaceholderRects());
        }
        N0 n00 = m00.measure-BRTryo0(g0.c.Companion.fitPrioritizingWidth-Zbe2FdA(g0.A.getWidth-impl(a00.getSize-YbymL2g()), g0.A.getWidth-impl(a00.getSize-YbymL2g()), g0.A.getHeight-impl(a00.getSize-YbymL2g()), g0.A.getHeight-impl(a00.getSize-YbymL2g())));
        Map map1 = this.B;
        A.checkNotNull(map1);
        return q00.layout(g0.A.getWidth-impl(a00.getSize-YbymL2g()), g0.A.getHeight-impl(a00.getSize-YbymL2g()), map1, new l() {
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
        });
    }

    public final o0 measureNonExtension-3p2s80s(q0 q00, m0 m00, long v) {
        return this.measure-3p2s80s(q00, m00, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).intrinsicHeight(v, k0.getLayoutDirection());
    }

    public final int minIntrinsicHeightNonExtension(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).minIntrinsicWidth(k0.getLayoutDirection());
    }

    public final int minIntrinsicWidthNonExtension(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void setTextSubstitution$foundation_release(o o0) {
        this.E = o0;
    }

    public final boolean updateCallbacks(l l0, l l1, SelectionController selectionController0, l l2) {
        boolean z;
        if(this.r == l0) {
            z = false;
        }
        else {
            this.r = l0;
            z = true;
        }
        if(this.x != l1) {
            this.x = l1;
            z = true;
        }
        if(!A.areEqual(this.y, selectionController0)) {
            this.y = selectionController0;
            z = true;
        }
        if(this.A != l2) {
            this.A = l2;
            return true;
        }
        return z;
    }

    public final boolean updateDraw(i0 i00, k0 k00) {
        boolean z = A.areEqual(i00, this.z);
        this.z = i00;
        return !z || !k00.hasSameDrawAffectingAttributes(this.p);
    }

    public final boolean updateLayoutRelatedArgs-MPT68mk(k0 k00, List list0, int v, int v1, boolean z, s s0, int v2) {
        int v3 = !this.p.hasSameLayoutAffectingAttributes(k00);
        this.p = k00;
        if(!A.areEqual(this.w, list0)) {
            this.w = list0;
            v3 = 1;
        }
        if(this.v != v) {
            this.v = v;
            v3 = 1;
        }
        if(this.u != v1) {
            this.u = v1;
            v3 = 1;
        }
        if(this.t != z) {
            this.t = z;
            v3 = 1;
        }
        if(!A.areEqual(this.q, s0)) {
            this.q = s0;
            v3 = 1;
        }
        if(!Q.equals-impl0(this.s, v2)) {
            this.s = v2;
            return true;
        }
        return v3;
    }

    public final boolean updateText$foundation_release(i i0) {
        boolean z = A.areEqual(this.o.getText(), i0.getText());
        boolean z1 = !z || !A.areEqual(this.o.getSpanStyles(), i0.getSpanStyles()) || !A.areEqual(this.o.getParagraphStyles(), i0.getParagraphStyles()) || !this.o.hasEqualAnnotations(i0);
        if(z1) {
            this.o = i0;
        }
        if(!z) {
            this.clearSubstitution$foundation_release();
        }
        return z1;
    }
}

