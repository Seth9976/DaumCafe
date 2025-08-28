package androidx.compose.animation.core;

public final class u {
    public static final int $stable = 0;
    public static final int ArcAbove = 5;
    public static final int ArcBelow = 4;
    public static final int ArcStartFlip = 3;
    public static final int ArcStartHorizontal = 2;
    public static final int ArcStartLinear = 0;
    public static final int ArcStartVertical = 1;
    public static final t Companion;
    public final s[][] a;

    static {
        u.Companion = new t(null);
        u.$stable = 8;
    }

    public u(int[] arr_v, float[] arr_f, float[][] arr2_f) {
        super();
        int v = arr_f.length - 1;
        s[][] arr2_s = new s[v][];
        int v1 = 1;
        int v2 = 1;
        for(int v3 = 0; v3 < v; ++v3) {
            int v4 = arr_v[v3];
            switch(v4) {
                case 0: {
                    v2 = 3;
                    break;
                }
                case 1: {
                    v1 = 1;
                    v2 = 1;
                    break;
                }
                case 2: {
                    v1 = 2;
                    v2 = 2;
                    break;
                }
                case 3: {
                    v1 = v1 == 1 ? 2 : 1;
                    v2 = v1;
                    break;
                }
                case 4: {
                    v2 = 3;
                    break;
                }
                default: {
                    if(v4 == 5) {
                        v2 = 5;
                    }
                }
            }
            float[] arr_f1 = arr2_f[v3];
            int v5 = arr_f1.length % 2 + arr_f1.length / 2;
            s[] arr_s = new s[v5];
            for(int v6 = 0; v6 < v5; ++v6) {
                float f = arr_f[v3];
                float f1 = arr_f[v3 + 1];
                float[] arr_f2 = arr2_f[v3];
                float f2 = arr_f2[v6 * 2];
                int v7 = v6 * 2 + 1;
                float f3 = arr_f2[v7];
                float[] arr_f3 = arr2_f[v3 + 1];
                arr_s[v6] = new s(v2, f, f1, f2, f3, arr_f3[v6 * 2], arr_f3[v7]);
            }
            arr2_s[v3] = arr_s;
        }
        this.a = arr2_s;
    }

    public final void getPos(float f, float[] arr_f) {
        float f1;
        int v4;
        s[][] arr2_s = this.a;
        int v = 0;
        if(Float.compare(f, arr2_s[0][0].getTime1()) >= 0 && f <= arr2_s[arr2_s.length - 1][0].getTime2()) {
            boolean z = false;
            for(int v1 = 0; v1 < arr2_s.length; ++v1) {
                int v2 = 0;
                for(int v3 = 0; v2 < arr_f.length; ++v3) {
                    if(f <= arr2_s[v1][v3].getTime2()) {
                        if(arr2_s[v1][v3].isLinear()) {
                            arr_f[v2] = arr2_s[v1][v3].getLinearX(f);
                            arr_f[v2 + 1] = arr2_s[v1][v3].getLinearY(f);
                        }
                        else {
                            arr2_s[v1][v3].setPoint(f);
                            arr_f[v2] = arr2_s[v1][v3].calcX();
                            arr_f[v2 + 1] = arr2_s[v1][v3].calcY();
                        }
                        z = true;
                    }
                    v2 += 2;
                }
                if(z) {
                    return;
                }
            }
            return;
        }
        if(f > arr2_s[arr2_s.length - 1][0].getTime2()) {
            v4 = arr2_s.length - 1;
            f1 = arr2_s[arr2_s.length - 1][0].getTime2();
        }
        else {
            f1 = arr2_s[0][0].getTime1();
            v4 = 0;
        }
        float f2 = f - f1;
        for(int v5 = 0; v < arr_f.length; ++v5) {
            if(arr2_s[v4][v5].isLinear()) {
                float f3 = arr2_s[v4][v5].getLinearX(f1);
                arr_f[v] = arr2_s[v4][v5].getLinearDX() * f2 + f3;
                float f4 = arr2_s[v4][v5].getLinearY(f1);
                arr_f[v + 1] = arr2_s[v4][v5].getLinearDY() * f2 + f4;
            }
            else {
                arr2_s[v4][v5].setPoint(f1);
                float f5 = arr2_s[v4][v5].calcX();
                arr_f[v] = arr2_s[v4][v5].calcDX() * f2 + f5;
                float f6 = arr2_s[v4][v5].calcY();
                arr_f[v + 1] = arr2_s[v4][v5].calcDY() * f2 + f6;
            }
            v += 2;
        }
    }

    public final void getSlope(float f, float[] arr_f) {
        s[][] arr2_s = this.a;
        if(Float.compare(f, arr2_s[0][0].getTime1()) < 0) {
            f = arr2_s[0][0].getTime1();
        }
        else if(f > arr2_s[arr2_s.length - 1][0].getTime2()) {
            f = arr2_s[arr2_s.length - 1][0].getTime2();
        }
        boolean z = false;
        for(int v = 0; v < arr2_s.length; ++v) {
            int v1 = 0;
            for(int v2 = 0; v1 < arr_f.length; ++v2) {
                if(f <= arr2_s[v][v2].getTime2()) {
                    if(arr2_s[v][v2].isLinear()) {
                        arr_f[v1] = arr2_s[v][v2].getLinearDX();
                        arr_f[v1 + 1] = arr2_s[v][v2].getLinearDY();
                    }
                    else {
                        arr2_s[v][v2].setPoint(f);
                        arr_f[v1] = arr2_s[v][v2].calcDX();
                        arr_f[v1 + 1] = arr2_s[v][v2].calcDY();
                    }
                    z = true;
                }
                v1 += 2;
            }
            if(z) {
                return;
            }
        }
    }
}

