package q5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import p5.a;

public final class w extends C {
    public final z c;
    public final float d;
    public final float e;

    public w(z z0, float f, float f1) {
        super();
        this.c = z0;
        this.d = f;
        this.e = f1;
    }

    public final float a() {
        return (float)Math.toDegrees(Math.atan((this.c.c - this.e) / (this.c.b - this.d)));
    }

    @Override  // q5.C
    public void draw(Matrix matrix0, a a0, int v, Canvas canvas0) {
        RectF rectF0 = new RectF(0.0f, 0.0f, ((float)Math.hypot(this.c.c - this.e, this.c.b - this.d)), 0.0f);
        this.a.set(matrix0);
        this.a.preTranslate(this.d, this.e);
        float f = this.a();
        this.a.preRotate(f);
        a0.drawEdgeShadow(canvas0, this.a, rectF0, v);
    }
}

