package o2;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import t2.c;

public final class i implements a {
    public final c a;
    public final a b;
    public final f c;
    public final j d;
    public final j e;
    public final j f;
    public final j g;
    public float h;
    public float i;
    public float j;
    public int k;
    public final float[] l;

    public i(a a0, c c0, v2.j j0) {
        super();
        this.h = NaNf;
        this.i = NaNf;
        this.j = NaNf;
        this.k = 0;
        this.l = new float[9];
        this.b = a0;
        this.a = c0;
        f f0 = j0.getColor().createAnimation();
        this.c = f0;
        f0.addUpdateListener(this);
        c0.addAnimation(f0);
        j j1 = j0.getOpacity().createAnimation();
        this.d = j1;
        j1.addUpdateListener(this);
        c0.addAnimation(j1);
        j j2 = j0.getDirection().createAnimation();
        this.e = j2;
        j2.addUpdateListener(this);
        c0.addAnimation(j2);
        j j3 = j0.getDistance().createAnimation();
        this.f = j3;
        j3.addUpdateListener(this);
        c0.addAnimation(j3);
        j j4 = j0.getRadius().createAnimation();
        this.g = j4;
        j4.addUpdateListener(this);
        c0.addAnimation(j4);
    }

    public void applyTo(Paint paint0, Matrix matrix0, int v) {
        float f = this.e.getFloatValue();
        float f1 = (float)(((Float)this.f.getValue()));
        this.a.transform.getMatrix().getValues(this.l);
        float f2 = this.l[0];
        float f3 = this.l[4];
        matrix0.getValues(this.l);
        float f4 = this.l[0];
        float f5 = this.l[4];
        float f6 = f4 / f2;
        float f7 = ((float)Math.sin(f * 0.017453f)) * f1 * f6;
        float f8 = ((float)Math.cos(((double)(f * 0.017453f)) + 3.141593)) * f1 * (f5 / f3);
        int v1 = (int)(((Integer)this.c.getValue()));
        int v2 = Color.argb(Math.round(((float)(((Float)this.d.getValue()))) * ((float)v) / 255.0f), Color.red(v1), Color.green(v1), Color.blue(v1));
        float f9 = Math.max(((float)(((Float)this.g.getValue()))) * f6, 1.401298E-45f);
        if(this.h == f9 && this.i == f7 && this.j == f8 && this.k == v2) {
            return;
        }
        this.h = f9;
        this.i = f7;
        this.j = f8;
        this.k = v2;
        paint0.setShadowLayer(f9, f7, f8, v2);
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.b.onValueChanged();
    }

    public void setColorCallback(x2.c c0) {
        this.c.setValueCallback(c0);
    }

    public void setDirectionCallback(x2.c c0) {
        this.e.setValueCallback(c0);
    }

    public void setDistanceCallback(x2.c c0) {
        this.f.setValueCallback(c0);
    }

    public void setOpacityCallback(x2.c c0) {
        j j0 = this.d;
        if(c0 == null) {
            j0.setValueCallback(null);
            return;
        }
        j0.setValueCallback(new h(c0));
    }

    public void setRadiusCallback(x2.c c0) {
        this.g.setValueCallback(c0);
    }
}

