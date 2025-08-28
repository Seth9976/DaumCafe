package androidx.compose.material3.carousel;

import Z7.B;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final b findLowestCostArrangement(float f, float f1, float f2, float f3, float f4, int[] arr_v, float f5, int[] arr_v1, float f6, int[] arr_v2) {
        int v9;
        int v8;
        b b0 = null;
        int v = 1;
        for(int v1 = 0; v1 < arr_v2.length; ++v1) {
            int v2 = arr_v2[v1];
            for(int v3 = 0; v3 < arr_v1.length; ++v3) {
                int v4 = arr_v1[v3];
                int v5 = arr_v.length;
                int v6 = 0;
                while(v6 < v5) {
                    int v7 = arr_v[v6];
                    float f7 = f - ((float)(v2 + v4 + v7 - 1)) * f1;
                    float f8 = B.coerceIn(f2, f3, f4);
                    float f9 = (float)v7;
                    float f10 = f7 - (f8 * f9 + (f5 * ((float)v4) + f6 * ((float)v2)));
                    if(v7 <= 0 || f10 <= 0.0f) {
                        v8 = v6;
                        if(v7 > 0 && f10 < 0.0f) {
                            f8 = Math.max(f10 / f9, f3 - f8) + f8;
                        }
                    }
                    else {
                        v8 = v6;
                        f8 = Math.min(f10 / f9, f4 - f8) + f8;
                    }
                    if(v7 <= 0) {
                        f8 = 0.0f;
                    }
                    float f11 = (f7 - (f9 + ((float)v4) / 2.0f) * f8) / (((float)v4) / 2.0f + ((float)v2));
                    float f12 = (f11 + f8) / 2.0f;
                    if(v4 > 0 && f11 != f6) {
                        float f13 = (f6 - f11) * ((float)v2);
                        v9 = v5;
                        float f14 = Math.min(Math.abs(f13), 0.1f * f12 * ((float)v4));
                        if(f13 > 0.0f) {
                            f12 -= f14 / ((float)v4);
                            f11 = f14 / ((float)v2) + f11;
                        }
                        else {
                            f11 -= f14 / ((float)v2);
                            f12 = f14 / ((float)v4) + f12;
                        }
                    }
                    else {
                        v9 = v5;
                    }
                    b b1 = new b(v, f8, v7, f12, v4, f11, v2);
                    if(b0 == null || b.access$cost(b1, f6) < b.access$cost(b0, f6)) {
                        if(b.access$cost(b1, f6) == 0.0f) {
                            return b1;
                        }
                        b0 = b1;
                    }
                    ++v;
                    v6 = v8 + 1;
                    v5 = v9;
                }
            }
        }
        return b0;
    }
}

