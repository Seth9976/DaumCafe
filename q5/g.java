package q5;

import android.graphics.Matrix;
import java.util.ArrayList;

public final class g implements r {
    public final j a;

    public g(j j0) {
        super();
        this.a = j0;
    }

    @Override  // q5.r
    public void onCornerPathCreated(D d0, Matrix matrix0, int v) {
        this.a.e.set(v, d0.c);
        d0.a(d0.endShadowAngle);
        Matrix matrix1 = new Matrix(matrix0);
        this.a.c[v] = new t(new ArrayList(d0.b), matrix1);
    }

    @Override  // q5.r
    public void onEdgePathCreated(D d0, Matrix matrix0, int v) {
        this.a.e.set(v + 4, d0.c);
        d0.a(d0.endShadowAngle);
        Matrix matrix1 = new Matrix(matrix0);
        this.a.d[v] = new t(new ArrayList(d0.b), matrix1);
    }
}

