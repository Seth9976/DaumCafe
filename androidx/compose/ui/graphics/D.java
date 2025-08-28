package androidx.compose.ui.graphics;

import O.i;
import O.l;
import android.graphics.Bitmap;
import android.graphics.Canvas.VertexMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region.Op;
import g0.u;
import java.util.List;
import kotlin.jvm.internal.A;

public final class d implements T {
    public Canvas a;
    public Rect b;
    public Rect c;

    public d() {
        super();
        this.a = e.access$getEmptyCanvas$p();
    }

    public final void a(int v, List list0, Q0 q00) {
        if(list0.size() >= 2) {
            Paint paint0 = ((o)q00).asFrameworkPaint();
            for(int v1 = 0; v1 < list0.size() - 1; v1 += v) {
                long v2 = ((i)list0.get(v1)).unbox-impl();
                long v3 = ((i)list0.get(v1 + 1)).unbox-impl();
                this.a.drawLine(i.getX-impl(v2), i.getY-impl(v2), i.getX-impl(v3), i.getY-impl(v3), paint0);
            }
        }
    }

    public final void b(int v, float[] arr_f, Q0 q00) {
        if(arr_f.length >= 4 && arr_f.length % 2 == 0) {
            Paint paint0 = ((o)q00).asFrameworkPaint();
            for(int v1 = 0; v1 < arr_f.length - 3; v1 += v * 2) {
                this.a.drawLine(arr_f[v1], arr_f[v1 + 1], arr_f[v1 + 2], arr_f[v1 + 3], paint0);
            }
        }
    }

    @Override  // androidx.compose.ui.graphics.T
    public void clipPath-mtrdD-E(U0 u00, int v) {
        Canvas canvas0 = this.a;
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas0.clipPath(((r)u00).getInternalPath(), this.toRegionOp--7u2Bmg(v));
    }

    @Override  // androidx.compose.ui.graphics.T
    public void clipRect-N_I0leg(float f, float f1, float f2, float f3, int v) {
        this.a.clipRect(f, f1, f2, f3, this.toRegionOp--7u2Bmg(v));
    }

    @Override  // androidx.compose.ui.graphics.T
    public void clipRect-mtrdD-E(l l0, int v) {
        T.super.clipRect-mtrdD-E(l0, v);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void concat-58bKbWc(float[] arr_f) {
        if(!J0.isIdentity-58bKbWc(arr_f)) {
            Matrix matrix0 = new Matrix();
            n.setFrom-EL8BTi8(matrix0, arr_f);
            this.a.concat(matrix0);
        }
    }

    @Override  // androidx.compose.ui.graphics.T
    public void disableZ() {
        W.INSTANCE.enableZ(this.a, false);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawArc(float f, float f1, float f2, float f3, float f4, float f5, boolean z, Q0 q00) {
        this.a.drawArc(f, f1, f2, f3, f4, f5, z, ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawArc(l l0, float f, float f1, boolean z, Q0 q00) {
        T.super.drawArc(l0, f, f1, z, q00);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawArcRad(l l0, float f, float f1, boolean z, Q0 q00) {
        T.super.drawArcRad(l0, f, f1, z, q00);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawCircle-9KIMszo(long v, float f, Q0 q00) {
        this.a.drawCircle(i.getX-impl(v), i.getY-impl(v), f, ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawImage-d-4ec7I(A0 a00, long v, Q0 q00) {
        this.a.drawBitmap(m.asAndroidBitmap(a00), i.getX-impl(v), i.getY-impl(v), ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawImageRect-HPBpro0(A0 a00, long v, long v1, long v2, long v3, Q0 q00) {
        if(this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas0 = this.a;
        Bitmap bitmap0 = m.asAndroidBitmap(a00);
        Rect rect0 = this.b;
        A.checkNotNull(rect0);
        rect0.left = u.getX-impl(v);
        rect0.top = u.getY-impl(v);
        rect0.right = g0.A.getWidth-impl(v1) + u.getX-impl(v);
        rect0.bottom = g0.A.getHeight-impl(v1) + u.getY-impl(v);
        Rect rect1 = this.c;
        A.checkNotNull(rect1);
        rect1.left = u.getX-impl(v2);
        rect1.top = u.getY-impl(v2);
        rect1.right = g0.A.getWidth-impl(v3) + u.getX-impl(v2);
        rect1.bottom = g0.A.getHeight-impl(v3) + u.getY-impl(v2);
        canvas0.drawBitmap(bitmap0, rect0, rect1, ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawLine-Wko1d7g(long v, long v1, Q0 q00) {
        this.a.drawLine(i.getX-impl(v), i.getY-impl(v), i.getX-impl(v1), i.getY-impl(v1), ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawOval(float f, float f1, float f2, float f3, Q0 q00) {
        this.a.drawOval(f, f1, f2, f3, ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawOval(l l0, Q0 q00) {
        T.super.drawOval(l0, q00);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawPath(U0 u00, Q0 q00) {
        Canvas canvas0 = this.a;
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas0.drawPath(((r)u00).getInternalPath(), ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawPoints-O7TthRY(int v, List list0, Q0 q00) {
        g1 g10 = h1.Companion;
        if(h1.equals-impl0(v, g10.getLines-r_lszbg())) {
            this.a(2, list0, q00);
            return;
        }
        if(h1.equals-impl0(v, g10.getPolygon-r_lszbg())) {
            this.a(1, list0, q00);
            return;
        }
        if(h1.equals-impl0(v, g10.getPoints-r_lszbg())) {
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                long v3 = ((i)list0.get(v2)).unbox-impl();
                this.a.drawPoint(i.getX-impl(v3), i.getY-impl(v3), ((o)q00).asFrameworkPaint());
            }
        }
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawRawPoints-O7TthRY(int v, float[] arr_f, Q0 q00) {
        if(arr_f.length % 2 != 0) {
            throw new IllegalArgumentException("points must have an even number of values");
        }
        g1 g10 = h1.Companion;
        if(h1.equals-impl0(v, g10.getLines-r_lszbg())) {
            this.b(2, arr_f, q00);
            return;
        }
        if(h1.equals-impl0(v, g10.getPolygon-r_lszbg())) {
            this.b(1, arr_f, q00);
            return;
        }
        if(h1.equals-impl0(v, g10.getPoints-r_lszbg()) && arr_f.length % 2 == 0) {
            Paint paint0 = ((o)q00).asFrameworkPaint();
            for(int v1 = 0; v1 < arr_f.length - 1; v1 += 2) {
                this.a.drawPoint(arr_f[v1], arr_f[v1 + 1], paint0);
            }
        }
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawRect(float f, float f1, float f2, float f3, Q0 q00) {
        this.a.drawRect(f, f1, f2, f3, ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawRect(l l0, Q0 q00) {
        T.super.drawRect(l0, q00);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawRoundRect(float f, float f1, float f2, float f3, float f4, float f5, Q0 q00) {
        this.a.drawRoundRect(f, f1, f2, f3, f4, f5, ((o)q00).asFrameworkPaint());
    }

    @Override  // androidx.compose.ui.graphics.T
    public void drawVertices-TPEHhCM(N1 n10, int v, Q0 q00) {
        Canvas canvas0 = this.a;
        Canvas.VertexMode canvas$VertexMode0 = F.toAndroidVertexMode-JOOmi9M(n10.getVertexMode-c2xauaI());
        Paint paint0 = ((o)q00).asFrameworkPaint();
        canvas0.drawVertices(canvas$VertexMode0, n10.getPositions().length, n10.getPositions(), 0, n10.getTextureCoordinates(), 0, n10.getColors(), 0, n10.getIndices(), 0, n10.getIndices().length, paint0);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void enableZ() {
        W.INSTANCE.enableZ(this.a, true);
    }

    public final Canvas getInternalCanvas() {
        return this.a;
    }

    public static void getInternalCanvas$annotations() {
    }

    @Override  // androidx.compose.ui.graphics.T
    public void restore() {
        this.a.restore();
    }

    @Override  // androidx.compose.ui.graphics.T
    public void rotate(float f) {
        this.a.rotate(f);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void save() {
        this.a.save();
    }

    @Override  // androidx.compose.ui.graphics.T
    public void saveLayer(l l0, Q0 q00) {
        this.a.saveLayer(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom(), ((o)q00).asFrameworkPaint(), 0x1F);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void scale(float f, float f1) {
        this.a.scale(f, f1);
    }

    public final void setInternalCanvas(Canvas canvas0) {
        this.a = canvas0;
    }

    @Override  // androidx.compose.ui.graphics.T
    public void skew(float f, float f1) {
        this.a.skew(f, f1);
    }

    @Override  // androidx.compose.ui.graphics.T
    public void skewRad(float f, float f1) {
        T.super.skewRad(f, f1);
    }

    // 去混淆评级： 低(20)
    public final Region.Op toRegionOp--7u2Bmg(int v) {
        return Z.equals-impl0(v, Z.Companion.getDifference-rtfAjoo()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override  // androidx.compose.ui.graphics.T
    public void translate(float f, float f1) {
        this.a.translate(f, f1);
    }
}

