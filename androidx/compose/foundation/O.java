package androidx.compose.foundation;

import O.r;
import U7.l;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.C0;
import androidx.compose.ui.graphics.D0;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.a;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import kotlin.jvm.internal.s;

public final class o {
    public A0 a;
    public T b;
    public c c;
    public U0 d;

    public o() {
        this(null, null, null, null, 15, null);
    }

    public o(A0 a00, T t0, c c0, U0 u00) {
        super();
        this.a = a00;
        this.b = t0;
        this.c = c0;
        this.d = u00;
    }

    public o(A0 a00, T t0, c c0, U0 u00, int v, s s0) {
        if((v & 1) != 0) {
            a00 = null;
        }
        if((v & 2) != 0) {
            t0 = null;
        }
        if((v & 4) != 0) {
            c0 = null;
        }
        if((v & 8) != 0) {
            u00 = null;
        }
        this(a00, t0, c0, u00);
    }

    public final o copy(A0 a00, T t0, c c0, U0 u00) {
        return new o(a00, t0, c0, u00);
    }

    public static o copy$default(o o0, A0 a00, T t0, c c0, U0 u00, int v, Object object0) {
        if((v & 1) != 0) {
            a00 = o0.a;
        }
        if((v & 2) != 0) {
            t0 = o0.b;
        }
        if((v & 4) != 0) {
            c0 = o0.c;
        }
        if((v & 8) != 0) {
            u00 = o0.d;
        }
        return o0.copy(a00, t0, c0, u00);
    }

    public final A0 drawBorderCache-EMwLDEs(CacheDrawScope cacheDrawScope0, long v, int v1, l l0) {
        A0 a00 = this.a;
        T t0 = this.b;
        C0 c00 = null;
        C0 c01 = a00 == null ? null : C0.box-impl(((androidx.compose.ui.graphics.l)a00).getConfig-_sVssgQ());
        boolean z = false;
        if((c01 == null ? false : C0.equals-impl0(c01.unbox-impl(), C0.Companion.getArgb8888-_sVssgQ()))) {
            z = true;
        }
        else {
            if(a00 != null) {
                c00 = C0.box-impl(((androidx.compose.ui.graphics.l)a00).getConfig-_sVssgQ());
            }
            if(C0.equals-impl(v1, c00)) {
                z = true;
            }
        }
        if(a00 == null || t0 == null || r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc()) > ((float)((androidx.compose.ui.graphics.l)a00).getWidth()) || r.getHeight-impl(cacheDrawScope0.getSize-NH-jbRc()) > ((float)((androidx.compose.ui.graphics.l)a00).getHeight()) || !z) {
            a00 = D0.ImageBitmap-x__-hDU$default(A.getWidth-impl(v), A.getHeight-impl(v), v1, false, null, 24, null);
            this.a = a00;
            t0 = V.Canvas(a00);
            this.b = t0;
        }
        c c0 = this.c;
        if(c0 == null) {
            c0 = new c();
            this.c = c0;
        }
        long v2 = B.toSize-ozmzZPI(v);
        LayoutDirection layoutDirection0 = cacheDrawScope0.getLayoutDirection();
        a a0 = c0.getDrawParams();
        a a1 = c0.getDrawParams();
        a1.setDensity(cacheDrawScope0);
        a1.setLayoutDirection(layoutDirection0);
        a1.setCanvas(t0);
        a1.setSize-uvyYCjk(v2);
        t0.save();
        DrawScope.drawRect-n-J9OG0$default(c0, b0.Companion.getBlack-0d7_KjU(), 0L, v2, 0.0f, null, null, K.Companion.getClear-0nO6VwU(), 58, null);
        l0.invoke(c0);
        t0.restore();
        a a2 = c0.getDrawParams();
        a2.setDensity(a0.component1());
        a2.setLayoutDirection(a0.component2());
        a2.setCanvas(a0.component3());
        a2.setSize-uvyYCjk(a0.component4-NH-jbRc());
        ((androidx.compose.ui.graphics.l)a00).prepareToDraw();
        return (androidx.compose.ui.graphics.l)a00;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.a, ((o)object0).a)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.b, ((o)object0).b)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.c, ((o)object0).c) ? kotlin.jvm.internal.A.areEqual(this.d, ((o)object0).d) : false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        U0 u00 = this.d;
        if(u00 != null) {
            v = u00.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public final U0 obtainPath() {
        U0 u00 = this.d;
        if(u00 == null) {
            u00 = androidx.compose.ui.graphics.B.Path();
            this.d = u00;
        }
        return u00;
    }

    @Override
    public String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}

