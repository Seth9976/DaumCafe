package androidx.compose.ui.graphics;

import android.graphics.Matrix;

public abstract class n {
    public static final void setFrom-EL8BTi8(Matrix matrix0, float[] arr_f) {
        float f = arr_f[0];
        float f1 = arr_f[1];
        float f2 = arr_f[2];
        float f3 = arr_f[3];
        float f4 = arr_f[4];
        float f5 = arr_f[5];
        float f6 = arr_f[6];
        float f7 = arr_f[7];
        float f8 = arr_f[8];
        float f9 = arr_f[12];
        float f10 = arr_f[13];
        float f11 = arr_f[15];
        arr_f[0] = f;
        arr_f[1] = f4;
        arr_f[2] = f9;
        arr_f[3] = f1;
        arr_f[4] = f5;
        arr_f[5] = f10;
        arr_f[6] = f3;
        arr_f[7] = f7;
        arr_f[8] = f11;
        matrix0.setValues(arr_f);
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        arr_f[3] = f3;
        arr_f[4] = f4;
        arr_f[5] = f5;
        arr_f[6] = f6;
        arr_f[7] = f7;
        arr_f[8] = f8;
    }

    public static final void setFrom-tU-YjHk(float[] arr_f, Matrix matrix0) {
        matrix0.getValues(arr_f);
        float f = arr_f[0];
        float f1 = arr_f[1];
        float f2 = arr_f[2];
        float f3 = arr_f[3];
        float f4 = arr_f[4];
        float f5 = arr_f[5];
        float f6 = arr_f[6];
        float f7 = arr_f[7];
        float f8 = arr_f[8];
        arr_f[0] = f;
        arr_f[1] = f3;
        arr_f[2] = 0.0f;
        arr_f[3] = f6;
        arr_f[4] = f1;
        arr_f[5] = f4;
        arr_f[6] = 0.0f;
        arr_f[7] = f7;
        arr_f[8] = 0.0f;
        arr_f[9] = 0.0f;
        arr_f[10] = 1.0f;
        arr_f[11] = 0.0f;
        arr_f[12] = f2;
        arr_f[13] = f5;
        arr_f[14] = 0.0f;
        arr_f[15] = f8;
    }
}

