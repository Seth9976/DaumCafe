package c7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path.FillType;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable.Callback;

public final class e {
    public final RectF a;
    public final Paint b;
    public final Paint c;
    public final Drawable.Callback d;
    public final Paint e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public int[] k;
    public int l;
    public float m;
    public float n;
    public float o;
    public boolean p;
    public Path q;
    public float r;
    public double s;
    public int t;
    public int u;
    public int v;
    public int w;

    public e(Drawable.Callback drawable$Callback0) {
        super();
        this.a = new RectF();
        Paint paint0 = new Paint();
        this.b = paint0;
        Paint paint1 = new Paint();
        this.c = paint1;
        this.e = new Paint();
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 5.0f;
        this.j = 2.5f;
        this.d = drawable$Callback0;
        paint0.setStrokeCap(Paint.Cap.SQUARE);
        paint0.setAntiAlias(true);
        paint0.setStyle(Paint.Style.STROKE);
        paint1.setStyle(Paint.Style.FILL);
        paint1.setAntiAlias(true);
    }

    public final void a() {
        this.d.invalidateDrawable(null);
    }

    public void draw(Canvas canvas0, Rect rect0) {
        this.a.set(rect0);
        this.a.inset(this.j, this.j);
        float f = (this.f + this.h) * 360.0f;
        float f1 = (this.g + this.h) * 360.0f - f;
        this.b.setColor(this.k[this.l]);
        canvas0.drawArc(this.a, f, f1, false, this.b);
        if(this.p) {
            Path path0 = this.q;
            if(path0 == null) {
                Path path1 = new Path();
                this.q = path1;
                path1.setFillType(Path.FillType.EVEN_ODD);
            }
            else {
                path0.reset();
            }
            float f2 = (float)(1.0 * this.s + ((double)rect0.exactCenterX()));
            float f3 = (float)(0.0 * this.s + ((double)rect0.exactCenterY()));
            this.q.moveTo(0.0f, 0.0f);
            this.q.lineTo(((float)this.t) * this.r, 0.0f);
            this.q.lineTo(((float)this.t) * this.r / 2.0f, ((float)this.u) * this.r);
            this.q.offset(f2 - ((float)this.t) * this.r / 2.0f, f3);
            this.q.close();
            Paint paint0 = this.c;
            paint0.setColor(this.k[this.l]);
            if(f1 < 0.0f) {
                f1 = 0.0f;
            }
            canvas0.rotate(f + f1 - 0.0f, rect0.exactCenterX(), rect0.exactCenterY());
            canvas0.drawPath(this.q, paint0);
        }
        if(this.v < 0xFF) {
            this.e.setColor(this.w);
            this.e.setAlpha(0xFF - this.v);
            canvas0.drawCircle(rect0.exactCenterX(), rect0.exactCenterY(), ((float)(rect0.width() / 2)), this.e);
        }
    }

    public int getAlpha() {
        return this.v;
    }

    public double getCenterRadius() {
        return this.s;
    }

    public float getEndTrim() {
        return this.g;
    }

    public float getInsets() {
        return this.j;
    }

    public float getRotation() {
        return this.h;
    }

    public float getStartTrim() {
        return this.f;
    }

    public float getStartingEndTrim() {
        return this.n;
    }

    public float getStartingRotation() {
        return this.o;
    }

    public float getStartingStartTrim() {
        return this.m;
    }

    public float getStrokeWidth() {
        return this.i;
    }

    public void goToNextColor() {
        this.l = (this.l + 1) % this.k.length;
    }

    public void resetOriginals() {
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.setStartTrim(0.0f);
        this.setEndTrim(0.0f);
        this.setRotation(0.0f);
    }

    public void setAlpha(int v) {
        this.v = v;
    }

    public void setArrowDimensions(float f, float f1) {
        this.t = (int)f;
        this.u = (int)f1;
    }

    public void setArrowScale(float f) {
        if(f != this.r) {
            this.r = f;
            this.a();
        }
    }

    public void setBackgroundColor(int v) {
        this.w = v;
    }

    public void setCenterRadius(double f) {
        this.s = f;
    }

    public void setColorFilter(ColorFilter colorFilter0) {
        this.b.setColorFilter(colorFilter0);
        this.a();
    }

    public void setColorIndex(int v) {
        this.l = v;
    }

    public void setColors(int[] arr_v) {
        this.k = arr_v;
        this.setColorIndex(0);
    }

    public void setEndTrim(float f) {
        this.g = f;
        this.a();
    }

    public void setInsets(int v, int v1) {
        float f = (float)Math.min(v, v1);
        this.j = (float)(Double.compare(this.s, 0.0) <= 0 || f < 0.0f ? Math.ceil(this.i / 2.0f) : ((double)(f / 2.0f)) - this.s);
    }

    public void setRotation(float f) {
        this.h = f;
        this.a();
    }

    public void setShowArrow(boolean z) {
        if(this.p != z) {
            this.p = z;
            this.a();
        }
    }

    public void setStartTrim(float f) {
        this.f = f;
        this.a();
    }

    public void setStrokeWidth(float f) {
        this.i = f;
        this.b.setStrokeWidth(f);
        this.a();
    }

    public void storeOriginals() {
        this.m = this.f;
        this.n = this.g;
        this.o = this.h;
    }
}

