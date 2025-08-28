package t2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import m2.a;
import o2.x;

public final class j extends c {
    public final RectF D;
    public final a E;
    public final float[] F;
    public final Path G;
    public final g H;
    public x I;
    public x J;

    public j(C c0, g g0) {
        super(c0, g0);
        this.D = new RectF();
        a a0 = new a();
        this.E = a0;
        this.F = new float[8];
        this.G = new Path();
        this.H = g0;
        a0.setAlpha(0);
        a0.setStyle(Paint.Style.FILL);
        a0.setColor(g0.l);
    }

    @Override  // t2.c
    public void addValueCallback(Object object0, x2.c c0) {
        super.addValueCallback(object0, c0);
        if(object0 == I.COLOR_FILTER) {
            if(c0 == null) {
                this.I = null;
                return;
            }
            this.I = new x(c0);
            return;
        }
        if(object0 == I.COLOR) {
            if(c0 == null) {
                this.J = null;
                this.E.setColor(this.H.l);
                return;
            }
            this.J = new x(c0);
        }
    }

    @Override  // t2.c
    public void drawLayer(Canvas canvas0, Matrix matrix0, int v) {
        g g0 = this.H;
        int v1 = Color.alpha(g0.l);
        if(v1 == 0) {
            return;
        }
        Integer integer0 = this.J == null ? null : ((Integer)this.J.getValue());
        a a0 = this.E;
        if(integer0 == null) {
            a0.setColor(g0.l);
        }
        else {
            a0.setColor(((int)integer0));
        }
        int v2 = (int)(((float)v1) / 255.0f * ((float)(this.transform.getOpacity() == null ? 100 : ((int)(((Integer)this.transform.getOpacity().getValue()))))) / 100.0f * (((float)v) / 255.0f) * 255.0f);
        a0.setAlpha(v2);
        x x0 = this.I;
        if(x0 != null) {
            a0.setColorFilter(((ColorFilter)x0.getValue()));
        }
        if(v2 > 0) {
            this.F[0] = 0.0f;
            this.F[1] = 0.0f;
            this.F[2] = (float)g0.j;
            this.F[3] = 0.0f;
            this.F[4] = (float)g0.j;
            this.F[5] = (float)g0.k;
            this.F[6] = 0.0f;
            this.F[7] = (float)g0.k;
            matrix0.mapPoints(this.F);
            this.G.reset();
            this.G.moveTo(this.F[0], this.F[1]);
            this.G.lineTo(this.F[2], this.F[3]);
            this.G.lineTo(this.F[4], this.F[5]);
            this.G.lineTo(this.F[6], this.F[7]);
            this.G.lineTo(this.F[0], this.F[1]);
            this.G.close();
            canvas0.drawPath(this.G, a0);
        }
    }

    @Override  // t2.c
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        super.getBounds(rectF0, matrix0, z);
        this.D.set(0.0f, 0.0f, ((float)this.H.j), ((float)this.H.k));
        this.o.mapRect(this.D);
        rectF0.set(this.D);
    }
}

