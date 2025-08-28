package l4;

import j4.a;

public final class f {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final d leftMesh;
    public final d rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    public f(d d0, int v) {
        this(d0, d0, v);
    }

    public f(d d0, d d1, int v) {
        super();
        this.leftMesh = d0;
        this.rightMesh = d1;
        this.stereoMode = v;
        this.singleMesh = d0 == d1;
    }

    public static f createEquirectangular(float f, int v, int v1, float f1, float f2, int v2) {
        int v10;
        int v9;
        a.checkArgument(Float.compare(f, 0.0f) > 0);
        a.checkArgument(v >= 1);
        a.checkArgument(v1 >= 1);
        a.checkArgument(f1 > 0.0f && f1 <= 180.0f);
        a.checkArgument(f2 > 0.0f && f2 <= 360.0f);
        float f3 = (float)Math.toRadians(f1);
        float f4 = (float)Math.toRadians(f2);
        float f5 = f3 / ((float)v);
        int v3 = ((v1 + 1) * 2 + 2) * v;
        float[] arr_f = new float[v3 * 3];
        float[] arr_f1 = new float[v3 * 2];
        int v4 = 0;
        int v5 = 0;
        int v6 = 0;
        while(v4 < v) {
            float f6 = ((float)v4) * f5 - f3 / 2.0f;
            float f7 = ((float)(v4 + 1)) * f5 - f3 / 2.0f;
            int v7 = 0;
            while(v7 < v1 + 1) {
                float f8 = f6;
                int v8 = 0;
                while(v8 < 2) {
                    float f9 = v8 == 0 ? f8 : f7;
                    float f10 = ((float)v7) * (f4 / ((float)v1));
                    double f11 = (double)(f10 + 3.141593f - f4 / 2.0f);
                    arr_f[v5] = -((float)(Math.cos(f9) * (Math.sin(f11) * ((double)f))));
                    arr_f[v5 + 1] = (float)(Math.sin(f9) * ((double)f));
                    arr_f[v5 + 2] = (float)(Math.cos(f9) * (Math.cos(f11) * ((double)f)));
                    arr_f1[v6] = f10 / f4;
                    arr_f1[v6 + 1] = ((float)(v4 + v8)) * f5 / f3;
                    if(v7 == 0 && v8 == 0) {
                        v9 = 0;
                        v10 = 0;
                    }
                    else {
                        v9 = v7;
                        v10 = v8;
                        if(v9 != v1 || v10 != 1) {
                            v6 += 2;
                            v5 += 3;
                            goto label_43;
                        }
                    }
                    System.arraycopy(arr_f, v5, arr_f, v5 + 3, 3);
                    v5 += 6;
                    System.arraycopy(arr_f1, v6, arr_f1, v6 + 2, 2);
                    v6 += 4;
                label_43:
                    v8 = v10 + 1;
                    v7 = v9;
                }
                ++v7;
            }
            ++v4;
        }
        return new f(new d(new e[]{new e(0, arr_f, arr_f1, 1)}), v2);
    }

    public static f createEquirectangular(int v) {
        return f.createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, v);
    }
}

