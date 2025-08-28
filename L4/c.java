package l4;

import android.opengl.Matrix;
import j4.P;

public final class c {
    public final float[] a;
    public final float[] b;
    public final P c;
    public boolean d;

    public c() {
        super();
        this.a = new float[16];
        this.b = new float[16];
        this.c = new P();
    }

    public static void computeRecenterMatrix(float[] arr_f, float[] arr_f1) {
        Matrix.setIdentityM(arr_f, 0);
        float f = arr_f1[10];
        float f1 = arr_f1[8];
        float f2 = (float)Math.sqrt(f1 * f1 + f * f);
        float f3 = arr_f1[10];
        arr_f[0] = f3 / f2;
        float f4 = arr_f1[8];
        arr_f[2] = f4 / f2;
        arr_f[8] = -f4 / f2;
        arr_f[10] = f3 / f2;
    }

    public boolean pollRotationMatrix(float[] arr_f, long v) {
        float[] arr_f1 = (float[])this.c.pollFloor(v);
        if(arr_f1 == null) {
            return false;
        }
        float f = arr_f1[0];
        float f1 = -arr_f1[1];
        float f2 = -arr_f1[2];
        float f3 = Matrix.length(f, f1, f2);
        float[] arr_f2 = this.b;
        if(Float.compare(f3, 0.0f) == 0) {
            Matrix.setIdentityM(arr_f2, 0);
        }
        else {
            Matrix.setRotateM(arr_f2, 0, ((float)Math.toDegrees(f3)), f / f3, f1 / f3, f2 / f3);
        }
        float[] arr_f3 = this.a;
        if(!this.d) {
            c.computeRecenterMatrix(arr_f3, arr_f2);
            this.d = true;
        }
        Matrix.multiplyMM(arr_f, 0, arr_f3, 0, arr_f2, 0);
        return true;
    }

    public void reset() {
        this.c.clear();
        this.d = false;
    }

    public void setRotation(long v, float[] arr_f) {
        this.c.add(v, arr_f);
    }
}

