package androidx.compose.animation.core;

import com.google.common.base.z;
import kotlin.collections.G;

public final class s {
    public static final int $stable;
    public static final r Companion;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public float h;
    public float i;
    public final float[] j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final boolean q;
    public final boolean r;
    public static float[] s;

    static {
        s.Companion = new r(null);
        s.$stable = 8;
    }

    public s(int v, float f, float f1, float f2, float f3, float f4, float f5) {
        super();
        float f16;
        boolean z1;
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        boolean z = true;
        switch(v) {
            case 1: {
                z1 = true;
                break;
            }
            case 4: {
                z1 = f7 > 0.0f;
                break;
            }
            case 5: {
                z1 = f7 < 0.0f;
                break;
            }
            default: {
                z1 = false;
            }
        }
        this.q = z1;
        float f8 = 1.0f / (f1 - f);
        this.k = f8;
        if(3 == v || Math.abs(f6) < 0.001f || Math.abs(f7) < 0.001f) {
            float f18 = (float)Math.hypot(f7, f6);
            this.g = f18;
            this.p = f18 * f8;
            this.n = f6 / (f1 - f);
            this.o = f7 / (f1 - f);
            this.j = new float[101];
            this.l = NaNf;
            this.m = NaNf;
        }
        else {
            this.j = new float[101];
            this.l = f6 * ((float)(z1 ? -1 : 1));
            this.m = f7 * ((float)(z1 ? 1 : -1));
            this.n = z1 ? f4 : f2;
            this.o = z1 ? f3 : f5;
            float f9 = f4 - f2;
            float[] arr_f = r.access$getOurPercent(s.Companion);
            float f10 = 0.0f;
            float f12 = 0.0f;
            int v1 = 0;
            for(float f11 = 0.0f; v1 < arr_f.length; f11 = f14) {
                r r0 = s.Companion;
                double f13 = (double)(((float)Math.toRadians(((double)v1) * 90.0 / ((double)(r.access$getOurPercent(r0).length - 1)))));
                float f14 = ((float)Math.sin(f13)) * f9;
                float f15 = ((float)Math.cos(f13)) * (f3 - f5);
                if(v1 > 0) {
                    f16 = f9;
                    f10 += (float)Math.hypot(f14 - f11, f15 - f12);
                    r.access$getOurPercent(r0)[v1] = f10;
                }
                else {
                    f16 = f9;
                }
                ++v1;
                f9 = f16;
                f12 = f15;
            }
            this.g = f10;
            float[] arr_f1 = r.access$getOurPercent(s.Companion);
            for(int v2 = 0; v2 < arr_f1.length; ++v2) {
                float[] arr_f2 = r.access$getOurPercent(s.Companion);
                arr_f2[v2] /= f10;
            }
            float[] arr_f3 = this.j;
            for(int v3 = 0; v3 < arr_f3.length; ++v3) {
                float f17 = ((float)v3) / ((float)(arr_f3.length - 1));
                r r1 = s.Companion;
                int v4 = G.binarySearch$default(r.access$getOurPercent(r1), f17, 0, 0, 6, null);
                if(v4 >= 0) {
                    arr_f3[v3] = ((float)v4) / ((float)(r.access$getOurPercent(r1).length - 1));
                }
                else if(v4 == -1) {
                    arr_f3[v3] = 0.0f;
                }
                else {
                    arr_f3[v3] = ((f17 - r.access$getOurPercent(r1)[-v4 - 2]) / (r.access$getOurPercent(r1)[-v4 - 1] - r.access$getOurPercent(r1)[-v4 - 2]) + ((float)(-v4 - 2))) / ((float)(r.access$getOurPercent(r1).length - 1));
                }
            }
            this.p = this.g * this.k;
            z = false;
        }
        this.r = z;
    }

    public static final float[] access$get_ourPercent$cp() {
        return s.s;
    }

    public static final void access$set_ourPercent$cp(float[] arr_f) {
        s.s = arr_f;
    }

    public final float calcDX() {
        float f = this.l * this.i;
        float f1 = this.p / ((float)Math.hypot(f, -this.m * this.h));
        if(this.q) {
            f = -f;
        }
        return f * f1;
    }

    public final float calcDY() {
        float f = -this.m * this.h;
        float f1 = this.p / ((float)Math.hypot(this.l * this.i, f));
        return this.q ? -f * f1 : f * f1;
    }

    public final float calcX() {
        return this.l * this.h + this.n;
    }

    public final float calcY() {
        return this.m * this.i + this.o;
    }

    public final float getLinearDX() {
        return this.n;
    }

    public final float getLinearDY() {
        return this.o;
    }

    public final float getLinearX(float f) {
        return (this.e - this.c) * ((f - this.a) * this.k) + this.c;
    }

    public final float getLinearY(float f) {
        return (this.f - this.d) * ((f - this.a) * this.k) + this.d;
    }

    public final float getTime1() {
        return this.a;
    }

    public final float getTime2() {
        return this.b;
    }

    public final boolean isLinear() {
        return this.r;
    }

    public final void setPoint(float f) {
        float f1 = (this.q ? this.b - f : f - this.a) * this.k;
        float f2 = 0.0f;
        if(f1 > 0.0f && f1 < 1.0f) {
            float f3 = f1 * ((float)(this.j.length - 1));
            float f4 = this.j[((int)f3)];
            f2 = z.a(this.j[((int)f3) + 1], f4, f3 - ((float)(((int)f3))), f4);
        }
        this.h = (float)Math.sin(f2 * 1.570796f);
        this.i = (float)Math.cos(f2 * 1.570796f);
    }
}

