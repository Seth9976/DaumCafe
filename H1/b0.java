package H1;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

public abstract class b0 extends a0 {
    public static boolean g = true;
    public static boolean h = true;
    public static boolean i = true;

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public void setAnimationMatrix(View view0, Matrix matrix0) {
        if(b0.g) {
            try {
                view0.setAnimationMatrix(matrix0);
            }
            catch(NoSuchMethodError unused_ex) {
                b0.g = false;
            }
        }
    }

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public void transformMatrixToGlobal(View view0, Matrix matrix0) {
        if(b0.h) {
            try {
                view0.transformMatrixToGlobal(matrix0);
            }
            catch(NoSuchMethodError unused_ex) {
                b0.h = false;
            }
        }
    }

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public void transformMatrixToLocal(View view0, Matrix matrix0) {
        if(b0.i) {
            try {
                view0.transformMatrixToLocal(matrix0);
            }
            catch(NoSuchMethodError unused_ex) {
                b0.i = false;
            }
        }
    }
}

