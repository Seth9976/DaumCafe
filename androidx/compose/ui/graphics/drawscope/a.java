package androidx.compose.ui.graphics.drawscope;

import O.r;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public e a;
    public LayoutDirection b;
    public T c;
    public long d;

    public a(e e0, LayoutDirection layoutDirection0, T t0, long v, int v1, s s0) {
        if((v1 & 1) != 0) {
            e0 = h.getDefaultDensity();
        }
        if((v1 & 2) != 0) {
            layoutDirection0 = LayoutDirection.Ltr;
        }
        if((v1 & 4) != 0) {
            t0 = new l();
        }
        if((v1 & 8) != 0) {
            v = r.Companion.getZero-NH-jbRc();
        }
        this(e0, layoutDirection0, t0, v, null);
    }

    public a(e e0, LayoutDirection layoutDirection0, T t0, long v, s s0) {
        super();
        this.a = e0;
        this.b = layoutDirection0;
        this.c = t0;
        this.d = v;
    }

    public final e component1() {
        return this.a;
    }

    public final LayoutDirection component2() {
        return this.b;
    }

    public final T component3() {
        return this.c;
    }

    public final long component4-NH-jbRc() {
        return this.d;
    }

    public final a copy-Ug5Nnss(e e0, LayoutDirection layoutDirection0, T t0, long v) {
        return new a(e0, layoutDirection0, t0, v, null);
    }

    public static a copy-Ug5Nnss$default(a a0, e e0, LayoutDirection layoutDirection0, T t0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            e0 = a0.a;
        }
        if((v1 & 2) != 0) {
            layoutDirection0 = a0.b;
        }
        if((v1 & 4) != 0) {
            t0 = a0.c;
        }
        if((v1 & 8) != 0) {
            v = a0.d;
        }
        return a0.copy-Ug5Nnss(e0, layoutDirection0, t0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        if(!A.areEqual(this.a, ((a)object0).a)) {
            return false;
        }
        if(this.b != ((a)object0).b) {
            return false;
        }
        return A.areEqual(this.c, ((a)object0).c) ? r.equals-impl0(this.d, ((a)object0).d) : false;
    }

    public final T getCanvas() {
        return this.c;
    }

    public final e getDensity() {
        return this.a;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.b;
    }

    public final long getSize-NH-jbRc() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.d) + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    public final void setCanvas(T t0) {
        this.c = t0;
    }

    public final void setDensity(e e0) {
        this.a = e0;
    }

    public final void setLayoutDirection(LayoutDirection layoutDirection0) {
        this.b = layoutDirection0;
    }

    public final void setSize-uvyYCjk(long v) {
        this.d = v;
    }

    @Override
    public String toString() {
        return "DrawParams(density=" + this.a + ", layoutDirection=" + this.b + ", canvas=" + this.c + ", size=" + r.toString-impl(this.d) + ')';
    }
}

