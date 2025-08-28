package t2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.E;
import com.airbnb.lottie.I;
import m2.a;
import o2.i;
import o2.x;
import w2.j;

public final class f extends c {
    public final a D;
    public final Rect E;
    public final Rect F;
    public final E G;
    public x H;
    public x I;
    public final i J;

    public f(C c0, g g0) {
        super(c0, g0);
        this.D = new a(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = c0.getLottieImageAssetForId(g0.getRefId());
        if(this.getDropShadowEffect() != null) {
            this.J = new i(this, this, this.getDropShadowEffect());
        }
    }

    @Override  // t2.c
    public void addValueCallback(Object object0, x2.c c0) {
        super.addValueCallback(object0, c0);
        if(object0 == I.COLOR_FILTER) {
            if(c0 == null) {
                this.H = null;
                return;
            }
            this.H = new x(c0);
            return;
        }
        if(object0 == I.IMAGE) {
            if(c0 == null) {
                this.I = null;
                return;
            }
            this.I = new x(c0);
        }
    }

    @Override  // t2.c
    public void drawLayer(Canvas canvas0, Matrix matrix0, int v) {
        Bitmap bitmap0;
        x x0 = this.I;
        C c0 = this.p;
        E e0 = this.G;
        if(x0 == null) {
        label_6:
            bitmap0 = c0.getBitmapForId(this.q.getRefId());
            if(bitmap0 == null) {
                bitmap0 = e0 == null ? null : e0.getBitmap();
            }
        }
        else {
            bitmap0 = (Bitmap)x0.getValue();
            if(bitmap0 == null) {
                goto label_6;
            }
        }
        if(bitmap0 != null && !bitmap0.isRecycled() && e0 != null) {
            float f = j.dpScale();
            a a0 = this.D;
            a0.setAlpha(v);
            x x1 = this.H;
            if(x1 != null) {
                a0.setColorFilter(((ColorFilter)x1.getValue()));
            }
            canvas0.save();
            canvas0.concat(matrix0);
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            Rect rect0 = this.E;
            rect0.set(0, 0, v1, v2);
            Rect rect1 = this.F;
            if(c0.getMaintainOriginalImageBounds()) {
                rect1.set(0, 0, ((int)(((float)e0.getWidth()) * f)), ((int)(((float)e0.getHeight()) * f)));
            }
            else {
                rect1.set(0, 0, ((int)(((float)bitmap0.getWidth()) * f)), ((int)(((float)bitmap0.getHeight()) * f)));
            }
            i i0 = this.J;
            if(i0 != null) {
                i0.applyTo(a0, matrix0, v);
            }
            canvas0.drawBitmap(bitmap0, rect0, rect1, a0);
            canvas0.restore();
        }
    }

    @Override  // t2.c
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        super.getBounds(rectF0, matrix0, z);
        E e0 = this.G;
        if(e0 != null) {
            float f = j.dpScale();
            rectF0.set(0.0f, 0.0f, ((float)e0.getWidth()) * f, ((float)e0.getHeight()) * f);
            this.o.mapRect(rectF0);
        }
    }
}

