package P4;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

public class g implements TypeEvaluator {
    public final float[] a;
    public final float[] b;
    public final Matrix c;

    public g() {
        super();
        this.a = new float[9];
        this.b = new float[9];
        this.c = new Matrix();
    }

    public Matrix evaluate(float f, Matrix matrix0, Matrix matrix1) {
        float[] arr_f = this.a;
        matrix0.getValues(arr_f);
        float[] arr_f1 = this.b;
        matrix1.getValues(arr_f1);
        for(int v = 0; v < 9; ++v) {
            float f1 = arr_f1[v];
            float f2 = arr_f[v];
            arr_f1[v] = (f1 - f2) * f + f2;
        }
        this.c.setValues(arr_f1);
        return this.c;
    }

    @Override  // android.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
        return this.evaluate(f, ((Matrix)object0), ((Matrix)object1));
    }
}

