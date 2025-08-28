package q5;

import android.graphics.Matrix;
import android.graphics.Path;

public final class y extends A {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public y(float f, float f1, float f2, float f3, float f4, float f5) {
        super();
        this.b = f;
        this.c = f1;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
    }

    @Override  // q5.A
    public void applyToPath(Matrix matrix0, Path path0) {
        matrix0.invert(this.a);
        path0.transform(this.a);
        path0.cubicTo(this.b, this.c, this.d, this.e, this.f, this.g);
        path0.transform(matrix0);
    }
}

