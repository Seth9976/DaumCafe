package q5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import p5.a;

public final class v extends C {
    public final z c;
    public final z d;
    public final float e;
    public final float f;

    public v(z z0, z z1, float f, float f1) {
        super();
        this.c = z0;
        this.d = z1;
        this.e = f;
        this.f = f1;
    }

    public final float a() {
        return (float)Math.toDegrees(Math.atan((this.d.c - this.c.c) / (this.d.b - this.c.b)));
    }

    public final float b() {
        return (float)Math.toDegrees(Math.atan((this.c.c - this.f) / (this.c.b - this.e)));
    }

    @Override  // q5.C
    public void draw(Matrix matrix0, a a0, int v, Canvas canvas0) {
        float f = (this.a() - this.b() + 360.0f) % 360.0f;
        if(f > 180.0f) {
            f -= 360.0f;
        }
        if(f > 0.0f) {
            return;
        }
        float f1 = this.e;
        float f2 = this.f;
        double f3 = Math.hypot(this.c.b - f1, this.c.c - f2);
        z z0 = this.c;
        double f4 = Math.hypot(this.d.b - z0.b, this.d.c - z0.c);
        float f5 = (float)Math.min(v, Math.min(f3, f4));
        double f6 = Math.tan(Math.toRadians(-f / 2.0f)) * ((double)f5);
        Matrix matrix1 = this.a;
        if(Double.compare(f3, f6) > 0) {
            RectF rectF0 = new RectF(0.0f, 0.0f, ((float)(f3 - f6)), 0.0f);
            matrix1.set(matrix0);
            matrix1.preTranslate(f1, f2);
            matrix1.preRotate(this.b());
            a0.drawEdgeShadow(canvas0, matrix1, rectF0, v);
        }
        RectF rectF1 = new RectF(0.0f, 0.0f, f5 * 2.0f, f5 * 2.0f);
        matrix1.set(matrix0);
        matrix1.preTranslate(z0.b, z0.c);
        matrix1.preRotate(this.b());
        matrix1.preTranslate(((float)(-f6 - ((double)f5))), -2.0f * f5);
        a0.drawInnerCornerShadow(canvas0, matrix1, rectF1, ((int)f5), 450.0f, f, new float[]{((float)(((double)f5) + f6)), f5 * 2.0f});
        if(f4 > f6) {
            RectF rectF2 = new RectF(0.0f, 0.0f, ((float)(f4 - f6)), 0.0f);
            matrix1.set(matrix0);
            matrix1.preTranslate(z0.b, z0.c);
            matrix1.preRotate(this.a());
            matrix1.preTranslate(((float)f6), 0.0f);
            a0.drawEdgeShadow(canvas0, matrix1, rectF2, v);
        }
    }
}

