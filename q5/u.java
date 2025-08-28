package q5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import p5.a;

public final class u extends C {
    public final x c;

    public u(x x0) {
        super();
        this.c = x0;
    }

    @Override  // q5.C
    public void draw(Matrix matrix0, a a0, int v, Canvas canvas0) {
        float f = this.c.startAngle;
        float f1 = this.c.sweepAngle;
        a0.drawCornerShadow(canvas0, matrix0, new RectF(this.c.left, this.c.top, this.c.right, this.c.bottom), v, f, f1);
    }
}

