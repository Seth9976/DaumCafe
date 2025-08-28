package q5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

public final class x extends A {
    public static final RectF b;
    @Deprecated
    public float bottom;
    @Deprecated
    public float left;
    @Deprecated
    public float right;
    @Deprecated
    public float startAngle;
    @Deprecated
    public float sweepAngle;
    @Deprecated
    public float top;

    static {
        x.b = new RectF();
    }

    public x(float f, float f1, float f2, float f3) {
        super();
        this.left = f;
        this.top = f1;
        this.right = f2;
        this.bottom = f3;
    }

    @Override  // q5.A
    public void applyToPath(Matrix matrix0, Path path0) {
        matrix0.invert(this.a);
        path0.transform(this.a);
        x.b.set(this.left, this.top, this.right, this.bottom);
        path0.arcTo(x.b, this.startAngle, this.sweepAngle, false);
        path0.transform(matrix0);
    }
}

