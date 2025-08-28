package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.O;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.m0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.d;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class g {
    public static final int $stable = 8;
    public i a;
    public k0 b;
    public s c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public List h;
    public e i;
    public long j;
    public g0.e k;
    public MultiParagraphIntrinsics l;
    public LayoutDirection m;
    public a0 n;
    public int o;
    public int p;

    public g(i i0, k0 k00, s s0, int v, boolean z, int v1, int v2, List list0, int v3, kotlin.jvm.internal.s s1) {
        this(i0, k00, s0, ((v3 & 8) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 16) == 0 ? z : true), ((v3 & 0x20) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x40) == 0 ? v2 : 1), ((v3 & 0x80) == 0 ? list0 : null), null);
    }

    public g(i i0, k0 k00, s s0, int v, boolean z, int v1, int v2, List list0, kotlin.jvm.internal.s s1) {
        super();
        this.a = i0;
        this.b = k00;
        this.c = s0;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = v2;
        this.h = list0;
        this.j = b.Companion.getUnspecified-L26CHvs();
        this.o = -1;
        this.p = -1;
    }

    public final MultiParagraph a(long v, LayoutDirection layoutDirection0) {
        MultiParagraphIntrinsics multiParagraphIntrinsics0 = this.b(layoutDirection0);
        return new MultiParagraph(multiParagraphIntrinsics0, c.finalConstraints-tfFHcEY(v, this.e, this.d, multiParagraphIntrinsics0.getMaxIntrinsicWidth()), c.finalMaxLines-xdlQI24(this.e, this.d, this.f), Q.equals-impl0(this.d, Q.Companion.getEllipsis-gIe3tQ8()), null);
    }

    public final MultiParagraphIntrinsics b(LayoutDirection layoutDirection0) {
        MultiParagraphIntrinsics multiParagraphIntrinsics0 = this.l;
        if(multiParagraphIntrinsics0 == null || layoutDirection0 != this.m || multiParagraphIntrinsics0.getHasStaleResolvedFonts()) {
            this.m = layoutDirection0;
            i i0 = this.a;
            k0 k00 = m0.resolveDefaults(this.b, layoutDirection0);
            g0.e e0 = this.k;
            A.checkNotNull(e0);
            multiParagraphIntrinsics0 = new MultiParagraphIntrinsics(i0, k00, (this.h == null ? h0.emptyList() : this.h), e0, this.c);
        }
        this.l = multiParagraphIntrinsics0;
        return multiParagraphIntrinsics0;
    }

    public final a0 c(LayoutDirection layoutDirection0, long v, MultiParagraph multiParagraph0) {
        float f = Math.min(multiParagraph0.getIntrinsics().getMaxIntrinsicWidth(), multiParagraph0.getWidth());
        i i0 = this.a;
        k0 k00 = this.b;
        List list0 = this.h == null ? h0.emptyList() : this.h;
        int v1 = this.f;
        boolean z = this.e;
        int v2 = this.d;
        g0.e e0 = this.k;
        A.checkNotNull(e0);
        return new a0(new Z(i0, k00, list0, v1, z, v2, e0, layoutDirection0, this.c, v, null), multiParagraph0, d.constrain-4WqzIAM(v, B.IntSize(O.ceilToIntPx(f), O.ceilToIntPx(multiParagraph0.getHeight()))), null);
    }

    public final g0.e getDensity$foundation_release() {
        return this.k;
    }

    public final a0 getLayoutOrNull() {
        return this.n;
    }

    public final a0 getTextLayoutResult() {
        a0 a00 = this.n;
        if(a00 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        return a00;
    }

    public final int intrinsicHeight(int v, LayoutDirection layoutDirection0) {
        int v1 = this.p;
        if(v == this.o && this.o != -1) {
            return v1;
        }
        int v2 = O.ceilToIntPx(this.a(d.Constraints(0, v, 0, 0x7FFFFFFF), layoutDirection0).getHeight());
        this.o = v;
        this.p = v2;
        return v2;
    }

    public final boolean layoutWithConstraints-K40F9xA(long v, LayoutDirection layoutDirection0) {
        if(this.g > 1) {
            e e0 = this.i;
            k0 k00 = this.b;
            g0.e e1 = this.k;
            A.checkNotNull(e1);
            e e2 = e.Companion.from(e0, layoutDirection0, k00, e1, this.c);
            this.i = e2;
            v = e2.coerceMinLines-Oh53vG4$foundation_release(v, this.g);
        }
        a0 a00 = this.n;
        if(a00 != null && !a00.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts() && layoutDirection0 == a00.getLayoutInput().getLayoutDirection() && (g0.c.equals-impl0(v, a00.getLayoutInput().getConstraints-msEJaDk()) || g0.c.getMaxWidth-impl(v) == g0.c.getMaxWidth-impl(a00.getLayoutInput().getConstraints-msEJaDk()) && ((float)g0.c.getMaxHeight-impl(v)) >= a00.getMultiParagraph().getHeight() && !a00.getMultiParagraph().getDidExceedMaxLines())) {
            a0 a01 = this.n;
            A.checkNotNull(a01);
            if(g0.c.equals-impl0(v, a01.getLayoutInput().getConstraints-msEJaDk())) {
                return false;
            }
            a0 a02 = this.n;
            A.checkNotNull(a02);
            this.n = this.c(layoutDirection0, v, a02.getMultiParagraph());
            return true;
        }
        this.n = this.c(layoutDirection0, v, this.a(v, layoutDirection0));
        return true;
    }

    public final int maxIntrinsicWidth(LayoutDirection layoutDirection0) {
        return O.ceilToIntPx(this.b(layoutDirection0).getMaxIntrinsicWidth());
    }

    public final int minIntrinsicWidth(LayoutDirection layoutDirection0) {
        return O.ceilToIntPx(this.b(layoutDirection0).getMinIntrinsicWidth());
    }

    public final void setDensity$foundation_release(g0.e e0) {
        g0.e e1 = this.k;
        long v = e0 == null ? b.Companion.getUnspecified-L26CHvs() : b.constructor-impl(e0);
        if(e1 == null) {
            this.k = e0;
            this.j = v;
            return;
        }
        if(e0 == null || !b.equals-impl0(this.j, v)) {
            this.k = e0;
            this.j = v;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final void update-ZNqEYIc(i i0, k0 k00, s s0, int v, boolean z, int v1, int v2, List list0) {
        this.a = i0;
        this.b = k00;
        this.c = s0;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = v2;
        this.h = list0;
        this.l = null;
        this.n = null;
        this.p = -1;
        this.o = -1;
    }
}

