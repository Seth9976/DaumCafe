package H1;

import G0.j;
import android.graphics.Matrix;
import android.view.View;

public final class e0 extends d0 {
    @Override  // H1.a0
    public float getTransitionAlpha(View view0) {
        return view0.getTransitionAlpha();
    }

    @Override  // H1.b0
    public void setAnimationMatrix(View view0, Matrix matrix0) {
        view0.setAnimationMatrix(matrix0);
    }

    @Override  // H1.c0
    public void setLeftTopRightBottom(View view0, int v, int v1, int v2, int v3) {
        view0.setLeftTopRightBottom(v, v1, v2, v3);
    }

    @Override  // H1.a0
    public void setTransitionAlpha(View view0, float f) {
        view0.setTransitionAlpha(f);
    }

    @Override  // H1.d0
    public void setTransitionVisibility(View view0, int v) {
        j.l(v, view0);
    }

    @Override  // H1.b0
    public void transformMatrixToGlobal(View view0, Matrix matrix0) {
        view0.transformMatrixToGlobal(matrix0);
    }

    @Override  // H1.b0
    public void transformMatrixToLocal(View view0, Matrix matrix0) {
        view0.transformMatrixToLocal(matrix0);
    }
}

