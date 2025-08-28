package q5;

import android.graphics.Matrix;
import android.graphics.Path;

public final class z extends A {
    public float b;
    public float c;

    public z() {
        super();
    }

    @Override  // q5.A
    public void applyToPath(Matrix matrix0, Path path0) {
        matrix0.invert(this.a);
        path0.transform(this.a);
        path0.lineTo(this.b, this.c);
        path0.transform(matrix0);
    }
}

