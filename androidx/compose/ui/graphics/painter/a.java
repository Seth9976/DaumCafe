package androidx.compose.ui.graphics.painter;

import O.r;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.q0;
import g0.A;
import g0.B;
import g0.u;
import kotlin.jvm.internal.s;

public final class a extends Painter {
    public final A0 g;
    public final long h;
    public final long i;
    public int j;
    public final long k;
    public float l;
    public d0 m;

    public a(A0 a00, long v, long v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            v = u.Companion.getZero-nOcc-ac();
        }
        if((v2 & 4) != 0) {
            v1 = B.IntSize(((l)a00).getWidth(), ((l)a00).getHeight());
        }
        this(a00, v, v1, null);
    }

    public a(A0 a00, long v, long v1, s s0) {
        super();
        this.g = a00;
        this.h = v;
        this.i = v1;
        this.j = q0.Companion.getLow-f-v9h1I();
        if(u.getX-impl(v) < 0 || u.getY-impl(v) < 0 || A.getWidth-impl(v1) < 0 || A.getHeight-impl(v1) < 0 || A.getWidth-impl(v1) > ((l)a00).getWidth() || A.getHeight-impl(v1) > ((l)a00).getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.k = v1;
        this.l = 1.0f;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.l = f;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        this.m = d00;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        long v = B.IntSize(Math.round(r.getWidth-impl(drawScope0.getSize-NH-jbRc())), Math.round(r.getHeight-impl(drawScope0.getSize-NH-jbRc())));
        DrawScope.drawImage-AZ2fEMs$default(drawScope0, this.g, this.h, this.i, 0L, v, this.l, null, this.m, 0, this.j, 328, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.g, ((a)object0).g)) {
            return false;
        }
        if(!u.equals-impl0(this.h, ((a)object0).h)) {
            return false;
        }
        return A.equals-impl0(this.i, ((a)object0).i) ? q0.equals-impl0(this.j, ((a)object0).j) : false;
    }

    public final int getFilterQuality-f-v9h1I$ui_graphics_release() {
        return this.j;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        return B.toSize-ozmzZPI(this.k);
    }

    @Override
    public int hashCode() {
        return q0.hashCode-impl(this.j) + (A.hashCode-impl(this.i) + (u.hashCode-impl(this.h) + this.g.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    public final void setFilterQuality-vDHp3xo$ui_graphics_release(int v) {
        this.j = v;
    }

    @Override
    public String toString() {
        return "BitmapPainter(image=" + this.g + ", srcOffset=" + u.toString-impl(this.h) + ", srcSize=" + A.toString-impl(this.i) + ", filterQuality=" + q0.toString-impl(this.j) + ')';
    }
}

