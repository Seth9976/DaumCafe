package androidx.compose.ui.graphics.vector;

import U7.l;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.C0;
import androidx.compose.ui.graphics.D0;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.e;

public final class a {
    public static final int $stable = 8;
    public A0 a;
    public T b;
    public long c;
    public int d;
    public final c e;

    public a() {
        super();
        this.c = A.Companion.getZero-YbymL2g();
        this.d = C0.Companion.getArgb8888-_sVssgQ();
        this.e = new c();
    }

    public final void drawCachedImage-FqjB98A(int v, long v1, e e0, LayoutDirection layoutDirection0, l l0) {
        A0 a00 = this.a;
        T t0 = this.b;
        if(a00 == null || t0 == null || A.getWidth-impl(v1) > ((androidx.compose.ui.graphics.l)a00).getWidth() || A.getHeight-impl(v1) > ((androidx.compose.ui.graphics.l)a00).getHeight() || !C0.equals-impl0(this.d, v)) {
            a00 = D0.ImageBitmap-x__-hDU$default(A.getWidth-impl(v1), A.getHeight-impl(v1), v, false, null, 24, null);
            t0 = V.Canvas(a00);
            this.a = a00;
            this.b = t0;
            this.d = v;
        }
        this.c = v1;
        androidx.compose.ui.graphics.drawscope.a a0 = this.e.getDrawParams();
        androidx.compose.ui.graphics.drawscope.a a1 = this.e.getDrawParams();
        a1.setDensity(e0);
        a1.setLayoutDirection(layoutDirection0);
        a1.setCanvas(t0);
        a1.setSize-uvyYCjk(B.toSize-ozmzZPI(v1));
        t0.save();
        long v2 = b0.Companion.getBlack-0d7_KjU();
        int v3 = K.Companion.getClear-0nO6VwU();
        DrawScope.drawRect-n-J9OG0$default(this.e, v2, 0L, 0L, 0.0f, null, null, v3, 62, null);
        l0.invoke(this.e);
        t0.restore();
        androidx.compose.ui.graphics.drawscope.a a2 = this.e.getDrawParams();
        a2.setDensity(a0.component1());
        a2.setLayoutDirection(a0.component2());
        a2.setCanvas(a0.component3());
        a2.setSize-uvyYCjk(a0.component4-NH-jbRc());
        ((androidx.compose.ui.graphics.l)a00).prepareToDraw();
    }

    public final void drawInto(DrawScope drawScope0, float f, d0 d00) {
        A0 a00 = this.a;
        if(a00 == null) {
            W.a.throwIllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        DrawScope.drawImage-AZ2fEMs$default(drawScope0, a00, 0L, this.c, 0L, 0L, f, null, d00, 0, 0, 858, null);
    }

    public static void drawInto$default(a a0, DrawScope drawScope0, float f, d0 d00, int v, Object object0) {
        if((v & 2) != 0) {
            f = 1.0f;
        }
        if((v & 4) != 0) {
            d00 = null;
        }
        a0.drawInto(drawScope0, f, d00);
    }

    public final A0 getMCachedImage() {
        return this.a;
    }

    public static void getMCachedImage$annotations() {
    }

    public final void setMCachedImage(A0 a00) {
        this.a = a00;
    }
}

