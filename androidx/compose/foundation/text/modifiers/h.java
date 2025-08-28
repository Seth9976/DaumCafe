package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.O;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.m0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.w;
import androidx.compose.ui.text.z;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.c;
import g0.d;
import g0.e;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class h {
    public static final int $stable = 8;
    public String a;
    public k0 b;
    public s c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public long h;
    public e i;
    public w j;
    public boolean k;
    public long l;
    public androidx.compose.foundation.text.modifiers.e m;
    public z n;
    public LayoutDirection o;
    public long p;
    public int q;
    public int r;

    public h(String s, k0 k00, s s1, int v, boolean z, int v1, int v2, int v3, kotlin.jvm.internal.s s2) {
        this(s, k00, s1, ((v3 & 8) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 16) == 0 ? z : true), ((v3 & 0x20) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x40) == 0 ? v2 : 1), null);
    }

    public h(String s, k0 k00, s s1, int v, boolean z, int v1, int v2, kotlin.jvm.internal.s s2) {
        super();
        this.a = s;
        this.b = k00;
        this.c = s1;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = v2;
        this.h = b.Companion.getUnspecified-L26CHvs();
        this.l = B.IntSize(0, 0);
        this.p = c.Companion.fixed-JhjzzOo(0, 0);
        this.q = -1;
        this.r = -1;
    }

    public final w a(long v, LayoutDirection layoutDirection0) {
        z z0 = this.b(layoutDirection0);
        return androidx.compose.ui.text.B.Paragraph-_EkL_-Y(z0, androidx.compose.foundation.text.modifiers.c.finalConstraints-tfFHcEY(v, this.e, this.d, z0.getMaxIntrinsicWidth()), androidx.compose.foundation.text.modifiers.c.finalMaxLines-xdlQI24(this.e, this.d, this.f), Q.equals-impl0(this.d, Q.Companion.getEllipsis-gIe3tQ8()));
    }

    public final z b(LayoutDirection layoutDirection0) {
        z z0 = this.n;
        if(z0 == null || layoutDirection0 != this.o || z0.getHasStaleResolvedFonts()) {
            this.o = layoutDirection0;
            String s = this.a;
            k0 k00 = m0.resolveDefaults(this.b, layoutDirection0);
            e e0 = this.i;
            A.checkNotNull(e0);
            z0 = androidx.compose.ui.text.A.ParagraphIntrinsics$default(s, k00, null, null, e0, this.c, 12, null);
        }
        this.n = z0;
        return z0;
    }

    public final e getDensity$foundation_release() {
        return this.i;
    }

    public final boolean getDidOverflow$foundation_release() {
        return this.k;
    }

    public final long getLayoutSize-YbymL2g$foundation_release() {
        return this.l;
    }

    public final L getObserveFontChanges$foundation_release() {
        z z0 = this.n;
        if(z0 != null) {
            z0.getHasStaleResolvedFonts();
        }
        return L.INSTANCE;
    }

    public final w getParagraph$foundation_release() {
        return this.j;
    }

    public final int intrinsicHeight(int v, LayoutDirection layoutDirection0) {
        int v1 = this.r;
        if(v == this.q && this.q != -1) {
            return v1;
        }
        int v2 = O.ceilToIntPx(((AndroidParagraph)this.a(d.Constraints(0, v, 0, 0x7FFFFFFF), layoutDirection0)).getHeight());
        this.q = v;
        this.r = v2;
        return v2;
    }

    public final boolean layoutWithConstraints-K40F9xA(long v, LayoutDirection layoutDirection0) {
        boolean z = true;
        if(this.g > 1) {
            androidx.compose.foundation.text.modifiers.e e0 = this.m;
            k0 k00 = this.b;
            e e1 = this.i;
            A.checkNotNull(e1);
            androidx.compose.foundation.text.modifiers.e e2 = androidx.compose.foundation.text.modifiers.e.Companion.from(e0, layoutDirection0, k00, e1, this.c);
            this.m = e2;
            v = e2.coerceMinLines-Oh53vG4$foundation_release(v, this.g);
        }
        w w0 = this.j;
        boolean z1 = false;
        if(w0 != null && (this.n != null && !this.n.getHasStaleResolvedFonts() && layoutDirection0 == this.o && (c.equals-impl0(v, this.p) || c.getMaxWidth-impl(v) == c.getMaxWidth-impl(this.p) && ((float)c.getMaxHeight-impl(v)) >= ((AndroidParagraph)w0).getHeight() && !((AndroidParagraph)w0).getDidExceedMaxLines()))) {
            if(!c.equals-impl0(v, this.p)) {
                w w1 = this.j;
                A.checkNotNull(w1);
                long v1 = d.constrain-4WqzIAM(v, B.IntSize(O.ceilToIntPx(Math.min(((AndroidParagraph)w1).getMaxIntrinsicWidth(), ((AndroidParagraph)w1).getWidth())), O.ceilToIntPx(((AndroidParagraph)w1).getHeight())));
                this.l = v1;
                if(Q.equals-impl0(this.d, Q.Companion.getVisible-gIe3tQ8()) || ((float)g0.A.getWidth-impl(v1)) >= ((AndroidParagraph)w1).getWidth() && ((float)g0.A.getHeight-impl(v1)) >= ((AndroidParagraph)w1).getHeight()) {
                    z = false;
                }
                this.k = z;
                this.p = v;
            }
            return false;
        }
        w w2 = this.a(v, layoutDirection0);
        this.p = v;
        long v2 = d.constrain-4WqzIAM(v, B.IntSize(O.ceilToIntPx(((AndroidParagraph)w2).getWidth()), O.ceilToIntPx(((AndroidParagraph)w2).getHeight())));
        this.l = v2;
        if(!Q.equals-impl0(this.d, Q.Companion.getVisible-gIe3tQ8()) && (((float)g0.A.getWidth-impl(v2)) < ((AndroidParagraph)w2).getWidth() || ((float)g0.A.getHeight-impl(v2)) < ((AndroidParagraph)w2).getHeight())) {
            z1 = true;
        }
        this.k = z1;
        this.j = (AndroidParagraph)w2;
        return true;
    }

    public final int maxIntrinsicWidth(LayoutDirection layoutDirection0) {
        return O.ceilToIntPx(this.b(layoutDirection0).getMaxIntrinsicWidth());
    }

    public final int minIntrinsicWidth(LayoutDirection layoutDirection0) {
        return O.ceilToIntPx(this.b(layoutDirection0).getMinIntrinsicWidth());
    }

    public final void setDensity$foundation_release(e e0) {
        e e1 = this.i;
        long v = e0 == null ? b.Companion.getUnspecified-L26CHvs() : b.constructor-impl(e0);
        if(e1 == null) {
            this.i = e0;
            this.h = v;
            return;
        }
        if(e0 == null || !b.equals-impl0(this.h, v)) {
            this.i = e0;
            this.h = v;
            this.j = null;
            this.n = null;
            this.o = null;
            this.q = -1;
            this.r = -1;
            this.p = c.Companion.fixed-JhjzzOo(0, 0);
            this.l = B.IntSize(0, 0);
            this.k = false;
        }
    }

    public final void setDidOverflow$foundation_release(boolean z) {
        this.k = z;
    }

    public final void setLayoutSize-ozmzZPI$foundation_release(long v) {
        this.l = v;
    }

    public final void setParagraph$foundation_release(w w0) {
        this.j = w0;
    }

    public final a0 slowCreateTextLayoutResultOrNull(k0 k00) {
        LayoutDirection layoutDirection0 = this.o;
        if(layoutDirection0 == null) {
            return null;
        }
        e e0 = this.i;
        if(e0 == null) {
            return null;
        }
        i i0 = new i(this.a, null, null, 6, null);
        if(this.j == null) {
            return null;
        }
        if(this.n == null) {
            return null;
        }
        long v = c.copy-Zbe2FdA$default(this.p, 0, 0, 0, 0, 10, null);
        return new a0(new Z(i0, k00, h0.emptyList(), this.f, this.e, this.d, e0, layoutDirection0, this.c, v, null), new MultiParagraph(new MultiParagraphIntrinsics(i0, k00, h0.emptyList(), e0, this.c), v, this.f, Q.equals-impl0(this.d, Q.Companion.getEllipsis-gIe3tQ8()), null), this.l, null);
    }

    @Override
    public String toString() {
        return "ParagraphLayoutCache(paragraph=" + (this.j == null ? "null" : "<paragraph>") + ", lastDensity=" + b.toString-impl(this.h) + ')';
    }

    public final void update-L6sJoHM(String s, k0 k00, s s1, int v, boolean z, int v1, int v2) {
        this.a = s;
        this.b = k00;
        this.c = s1;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = v2;
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = c.Companion.fixed-JhjzzOo(0, 0);
        this.l = B.IntSize(0, 0);
        this.k = false;
    }
}

