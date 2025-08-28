package androidx.compose.foundation.text.modifiers;

import U7.a;
import U7.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.drawscope.m;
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
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.r;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.AndroidParagraph;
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

public final class TextStringSimpleNode extends v implements K, f1, r {
    public static final int $stable = 8;
    public String o;
    public k0 p;
    public s q;
    public int r;
    public boolean s;
    public int t;
    public int u;
    public i0 v;
    public Map w;
    public h x;
    public l y;
    public q z;

    public TextStringSimpleNode(String s, k0 k00, s s1, int v, boolean z, int v1, int v2, i0 i00, int v3, kotlin.jvm.internal.s s2) {
        this(s, k00, s1, ((v3 & 8) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 16) == 0 ? z : true), ((v3 & 0x20) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x40) == 0 ? v2 : 1), ((v3 & 0x80) == 0 ? i00 : null), null);
    }

    public TextStringSimpleNode(String s, k0 k00, s s1, int v, boolean z, int v1, int v2, i0 i00, kotlin.jvm.internal.s s2) {
        super();
        this.o = s;
        this.p = k00;
        this.q = s1;
        this.r = v;
        this.s = z;
        this.t = v1;
        this.u = v2;
        this.v = i00;
    }

    public static final void access$clearSubstitution(TextStringSimpleNode textStringSimpleNode0) {
        textStringSimpleNode0.z = null;
    }

    public static final void access$invalidateForTranslate(TextStringSimpleNode textStringSimpleNode0) {
        textStringSimpleNode0.getClass();
        g1.invalidateSemantics(textStringSimpleNode0);
        androidx.compose.ui.node.Q.invalidateMeasurement(textStringSimpleNode0);
        androidx.compose.ui.node.s.invalidateDraw(textStringSimpleNode0);
    }

    public static final boolean access$setSubstitution(TextStringSimpleNode textStringSimpleNode0, String s) {
        q q0 = textStringSimpleNode0.z;
        if(q0 != null) {
            if(!A.areEqual(s, q0.getSubstitution())) {
                q0.setSubstitution(s);
                h h0 = q0.getLayoutCache();
                if(h0 != null) {
                    h0.update-L6sJoHM(s, textStringSimpleNode0.p, textStringSimpleNode0.q, textStringSimpleNode0.r, textStringSimpleNode0.s, textStringSimpleNode0.t, textStringSimpleNode0.u);
                    return L.INSTANCE != null;
                }
                return false;
            }
            return false;
        }
        q q1 = new q(textStringSimpleNode0.o, s, false, null, 12, null);
        h h1 = new h(s, textStringSimpleNode0.p, textStringSimpleNode0.q, textStringSimpleNode0.r, textStringSimpleNode0.s, textStringSimpleNode0.t, textStringSimpleNode0.u, null);
        h1.setDensity$foundation_release(textStringSimpleNode0.b().getDensity$foundation_release());
        q1.setLayoutCache(h1);
        textStringSimpleNode0.z = q1;
        return true;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        l l0 = this.y;
        if(l0 == null) {
            l0 = new l() {
                {
                    TextStringSimpleNode.this = textStringSimpleNode0;
                    super(1);
                }

                public final Boolean invoke(List list0) {
                    h h0 = TextStringSimpleNode.this.b();
                    i0 i00 = TextStringSimpleNode.this.v;
                    a0 a00 = h0.slowCreateTextLayoutResultOrNull(k0.merge-dA7vx0o$default(TextStringSimpleNode.this.p, (i00 == null ? b0.Companion.getUnspecified-0d7_KjU() : i00.invoke-0d7_KjU()), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, 0, 0, null, null, 0xFFFFFE, null));
                    if(a00 != null) {
                        list0.add(a00);
                        return a00 == null ? false : true;
                    }
                    return false;
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((List)object0));
                }
            };
            this.y = l0;
        }
        SemanticsPropertiesKt.setText(w0, new i(this.o, null, null, 6, null));
        q q0 = this.z;
        if(q0 != null) {
            SemanticsPropertiesKt.setShowingTextSubstitution(w0, q0.isShowingSubstitution());
            SemanticsPropertiesKt.setTextSubstitution(w0, new i(q0.getSubstitution(), null, null, 6, null));
        }
        SemanticsPropertiesKt.setTextSubstitution$default(w0, null, new l() {
            {
                TextStringSimpleNode.this = textStringSimpleNode0;
                super(1);
            }

            public final Boolean invoke(i i0) {
                TextStringSimpleNode.access$setSubstitution(TextStringSimpleNode.this, i0.getText());
                TextStringSimpleNode.access$invalidateForTranslate(TextStringSimpleNode.this);
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }
        }, 1, null);
        SemanticsPropertiesKt.showTextSubstitution$default(w0, null, new l() {
            {
                TextStringSimpleNode.this = textStringSimpleNode0;
                super(1);
            }

            public final Boolean invoke(boolean z) {
                if(TextStringSimpleNode.this.z == null) {
                    return false;
                }
                q q0 = TextStringSimpleNode.this.z;
                if(q0 != null) {
                    q0.setShowingSubstitution(z);
                }
                TextStringSimpleNode.access$invalidateForTranslate(TextStringSimpleNode.this);
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }, 1, null);
        SemanticsPropertiesKt.clearTextSubstitution$default(w0, null, new a() {
            {
                TextStringSimpleNode.this = textStringSimpleNode0;
                super(0);
            }

            public final Boolean invoke() {
                TextStringSimpleNode.access$clearSubstitution(TextStringSimpleNode.this);
                TextStringSimpleNode.access$invalidateForTranslate(TextStringSimpleNode.this);
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
        SemanticsPropertiesKt.getTextLayoutResult$default(w0, null, l0, 1, null);
    }

    public final h b() {
        if(this.x == null) {
            this.x = new h(this.o, this.p, this.q, this.r, this.s, this.t, this.u, null);
        }
        h h0 = this.x;
        A.checkNotNull(h0);
        return h0;
    }

    public final h c(e e0) {
        q q0 = this.z;
        if(q0 != null && q0.isShowingSubstitution()) {
            h h0 = q0.getLayoutCache();
            if(h0 != null) {
                h0.setDensity$foundation_release(e0);
                return h0;
            }
        }
        h h1 = this.b();
        h1.setDensity$foundation_release(e0);
        return h1;
    }

    public final void doInvalidations(boolean z, boolean z1, boolean z2) {
        if(z1 || z2) {
            this.b().update-L6sJoHM(this.o, this.p, this.q, this.r, this.s, this.t, this.u);
        }
        if(!this.isAttached()) {
            return;
        }
        if(z1 || z && this.y != null) {
            g1.invalidateSemantics(this);
        }
        if(z1 || z2) {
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
        h h0 = this.c(f0);
        androidx.compose.ui.text.w w0 = h0.getParagraph$foundation_release();
        if(w0 == null) {
            throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.x + ", textSubstitution=" + this.z + ')').toString());
        }
        T t0 = ((b)f0.getDrawContext()).getCanvas();
        boolean z = h0.getDidOverflow$foundation_release();
        if(z) {
            t0.save();
            T.clipRect-N_I0leg$default(t0, 0.0f, 0.0f, ((float)g0.A.getWidth-impl(h0.getLayoutSize-YbymL2g$foundation_release())), ((float)g0.A.getHeight-impl(h0.getLayoutSize-YbymL2g$foundation_release())), 0, 16, null);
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
                j0 = m.INSTANCE;
            }
            P p0 = this.p.getBrush();
            if(p0 == null) {
                long v = this.v == null ? b0.Companion.getUnspecified-0d7_KjU() : this.v.invoke-0d7_KjU();
                if(v == 16L) {
                    v = this.p.getColor-0d7_KjU() == 16L ? b0.Companion.getBlack-0d7_KjU() : this.p.getColor-0d7_KjU();
                }
                androidx.compose.ui.text.w.paint-LG529CI$default(w0, t0, v, u10, z1, j0, 0, 0x20, null);
            }
            else {
                androidx.compose.ui.text.w.paint-hn5TExg$default(w0, t0, p0, this.p.getAlpha(), u10, z1, j0, 0, 0x40, null);
                goto label_32;
            label_29:
                if(!z) {
                    throw throwable0;
                }
                goto label_30;
            }
            goto label_32;
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
    label_30:
        t0.restore();
        throw throwable0;
    label_32:
        if(z) {
            t0.restore();
        }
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
        return this.c(k0).intrinsicHeight(v, k0.getLayoutDirection());
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).maxIntrinsicWidth(k0.getLayoutDirection());
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        h h0 = this.c(q00);
        boolean z = h0.layoutWithConstraints-K40F9xA(v, q00.getLayoutDirection());
        h0.getObserveFontChanges$foundation_release();
        androidx.compose.ui.text.w w0 = h0.getParagraph$foundation_release();
        A.checkNotNull(w0);
        long v1 = h0.getLayoutSize-YbymL2g$foundation_release();
        if(z) {
            androidx.compose.ui.node.Q.invalidateLayer(this);
            Map map0 = this.w;
            if(map0 == null) {
                map0 = new LinkedHashMap(2);
            }
            map0.put(c.getFirstBaseline(), Math.round(((AndroidParagraph)w0).getFirstBaseline()));
            map0.put(c.getLastBaseline(), Math.round(((AndroidParagraph)w0).getLastBaseline()));
            this.w = map0;
        }
        N0 n00 = m00.measure-BRTryo0(g0.c.Companion.fitPrioritizingWidth-Zbe2FdA(g0.A.getWidth-impl(v1), g0.A.getWidth-impl(v1), g0.A.getHeight-impl(v1), g0.A.getHeight-impl(v1)));
        Map map1 = this.w;
        A.checkNotNull(map1);
        return q00.layout(g0.A.getWidth-impl(v1), g0.A.getHeight-impl(v1), map1, new l() {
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

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).intrinsicHeight(v, k0.getLayoutDirection());
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.c(k0).minIntrinsicWidth(k0.getLayoutDirection());
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final boolean updateDraw(i0 i00, k0 k00) {
        boolean z = A.areEqual(i00, this.v);
        this.v = i00;
        return !z || !k00.hasSameDrawAffectingAttributes(this.p);
    }

    public final boolean updateLayoutRelatedArgs-HuAbxIM(k0 k00, int v, int v1, boolean z, s s0, int v2) {
        int v3 = !this.p.hasSameLayoutAffectingAttributes(k00);
        this.p = k00;
        if(this.u != v) {
            this.u = v;
            v3 = 1;
        }
        if(this.t != v1) {
            this.t = v1;
            v3 = 1;
        }
        if(this.s != z) {
            this.s = z;
            v3 = 1;
        }
        if(!A.areEqual(this.q, s0)) {
            this.q = s0;
            v3 = 1;
        }
        if(!Q.equals-impl0(this.r, v2)) {
            this.r = v2;
            return true;
        }
        return v3;
    }

    public final boolean updateText(String s) {
        if(A.areEqual(this.o, s)) {
            return false;
        }
        this.o = s;
        this.z = null;
        return true;
    }
}

