package androidx.compose.ui.text;

import androidx.compose.animation.j0;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.e;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class Z {
    public static final int $stable = 8;
    public final i a;
    public final k0 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final e g;
    public final LayoutDirection h;
    public final s i;
    public final long j;
    public final p k;

    @f
    public Z(i i0, k0 k00, List list0, int v, boolean z, int v1, e e0, LayoutDirection layoutDirection0, p p0, long v2, kotlin.jvm.internal.s s0) {
        this(i0, k00, list0, v, z, v1, e0, layoutDirection0, p0, m.createFontFamilyResolver(p0), v2);
    }

    public Z(i i0, k0 k00, List list0, int v, boolean z, int v1, e e0, LayoutDirection layoutDirection0, p p0, s s0, long v2) {
        super();
        this.a = i0;
        this.b = k00;
        this.c = list0;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = e0;
        this.h = layoutDirection0;
        this.i = s0;
        this.j = v2;
        this.k = p0;
    }

    public Z(i i0, k0 k00, List list0, int v, boolean z, int v1, e e0, LayoutDirection layoutDirection0, s s0, long v2, kotlin.jvm.internal.s s1) {
        this(i0, k00, list0, v, z, v1, e0, layoutDirection0, null, s0, v2);
    }

    @f
    public final Z copy-hu-1Yfo(i i0, k0 k00, List list0, int v, boolean z, int v1, e e0, LayoutDirection layoutDirection0, p p0, long v2) {
        return new Z(i0, k00, list0, v, z, v1, e0, layoutDirection0, p0, this.i, v2);
    }

    public static Z copy-hu-1Yfo$default(Z z0, i i0, k0 k00, List list0, int v, boolean z1, int v1, e e0, LayoutDirection layoutDirection0, p p0, long v2, int v3, Object object0) {
        i i1 = (v3 & 1) == 0 ? i0 : z0.a;
        k0 k01 = (v3 & 2) == 0 ? k00 : z0.b;
        List list1 = (v3 & 4) == 0 ? list0 : z0.c;
        int v4 = (v3 & 8) == 0 ? v : z0.d;
        boolean z2 = (v3 & 16) == 0 ? z1 : z0.e;
        int v5 = (v3 & 0x20) == 0 ? v1 : z0.f;
        e e1 = (v3 & 0x40) == 0 ? e0 : z0.g;
        LayoutDirection layoutDirection1 = (v3 & 0x80) == 0 ? layoutDirection0 : z0.h;
        p p1 = (v3 & 0x100) == 0 ? p0 : z0.getResourceLoader();
        return (v3 & 0x200) == 0 ? z0.copy-hu-1Yfo(i1, k01, list1, v4, z2, v5, e1, layoutDirection1, p1, v2) : z0.copy-hu-1Yfo(i1, k01, list1, v4, z2, v5, e1, layoutDirection1, p1, z0.j);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Z)) {
            return false;
        }
        if(!A.areEqual(this.a, ((Z)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((Z)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((Z)object0).c)) {
            return false;
        }
        if(this.d != ((Z)object0).d) {
            return false;
        }
        if(this.e != ((Z)object0).e) {
            return false;
        }
        if(!Q.equals-impl0(this.f, ((Z)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((Z)object0).g)) {
            return false;
        }
        if(this.h != ((Z)object0).h) {
            return false;
        }
        return A.areEqual(this.i, ((Z)object0).i) ? c.equals-impl0(this.j, ((Z)object0).j) : false;
    }

    public final long getConstraints-msEJaDk() {
        return this.j;
    }

    public final e getDensity() {
        return this.g;
    }

    public final s getFontFamilyResolver() {
        return this.i;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.h;
    }

    public final int getMaxLines() {
        return this.d;
    }

    public final int getOverflow-gIe3tQ8() {
        return this.f;
    }

    public final List getPlaceholders() {
        return this.c;
    }

    public final p getResourceLoader() {
        return this.k == null ? l.Companion.from(this.i) : this.k;
    }

    @f
    public static void getResourceLoader$annotations() {
    }

    public final boolean getSoftWrap() {
        return this.e;
    }

    public final k0 getStyle() {
        return this.b;
    }

    public final i getText() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return c.hashCode-impl(this.j) + (this.i.hashCode() + (this.h.hashCode() + (this.g.hashCode() + (Q.hashCode-impl(this.f) + j0.f((j0.i(this.c, (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F, 0x1F) + this.d) * 0x1F, 0x1F, this.e)) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "TextLayoutInput(text=" + this.a + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + Q.toString-impl(this.f) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + c.toString-impl(this.j) + ')';
    }
}

