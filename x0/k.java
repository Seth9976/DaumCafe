package x0;

import android.graphics.Path;
import android.util.Log;

public final class k {
    private char a;
    private final float[] b;

    public k(char c, float[] arr_f) {
        super();
        this.a = c;
        this.b = arr_f;
    }

    public k(k k0) {
        super();
        this.a = k0.a;
        this.b = l.a(k0.b, k0.b.length);
    }

    public static void d(Path path0, float f, float f1, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z1) {
        double f27;
        double f26;
        double f7 = Math.toRadians(f6);
        double f8 = Math.cos(f7);
        double f9 = Math.sin(f7);
        double f10 = (double)f;
        double f11 = (((double)f1) * f9 + ((double)f) * f8) / ((double)f4);
        double f12 = (((double)f1) * f8 + ((double)(-f)) * f9) / ((double)f5);
        double f13 = (double)f1;
        double f14 = (((double)f3) * f9 + ((double)f2) * f8) / ((double)f4);
        double f15 = (((double)f3) * f8 + ((double)(-f2)) * f9) / ((double)f5);
        double f16 = f11 - f14;
        double f17 = f12 - f15;
        double f18 = (f11 + f14) / 2.0;
        double f19 = (f12 + f15) / 2.0;
        double f20 = f17 * f17 + f16 * f16;
        if(Double.compare(f20, 0.0) == 0) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double f21 = 1.0 / f20 - 0.25;
        if(f21 < 0.0) {
            Log.w("PathParser", "Points are too far apart " + f20);
            double f22 = Math.sqrt(f20);
            k.d(path0, f, f1, f2, f3, f4 * ((float)(f22 / 1.99999)), f5 * ((float)(f22 / 1.99999)), f6, z, z1);
            return;
        }
        double f23 = Math.sqrt(f21);
        double f24 = f16 * f23;
        double f25 = f23 * f17;
        if(z == z1) {
            f26 = f18 - f25;
            f27 = f19 + f24;
        }
        else {
            f26 = f18 + f25;
            f27 = f19 - f24;
        }
        double f28 = Math.atan2(f12 - f27, f11 - f26);
        double f29 = Math.atan2(f15 - f27, f14 - f26) - f28;
        int v = Double.compare(f29, 0.0);
        if(z1 != v >= 0) {
            f29 = v <= 0 ? f29 + 6.283185 : f29 - 6.283185;
        }
        double f30 = f26 * ((double)f4);
        double f31 = f27 * ((double)f5);
        int v1 = (int)Math.ceil(Math.abs(f29 * 4.0 / 3.141593));
        double f32 = Math.cos(f7);
        double f33 = Math.sin(f7);
        double f34 = Math.cos(f28);
        double f35 = Math.sin(f28);
        double f36 = -((double)f4) * f32;
        double f37 = ((double)f5) * f33;
        double f38 = f36 * f35 - f37 * f34;
        double f39 = -((double)f4) * f33;
        double f40 = ((double)f5) * f32;
        double f41 = f34 * f40 + f35 * f39;
        int v2 = 0;
        while(v2 < v1) {
            double f42 = f28 + f29 / ((double)v1);
            double f43 = Math.sin(f42);
            double f44 = Math.cos(f42);
            double f45 = ((double)f4) * f32 * f44 + (f30 * f8 - f31 * f9) - f37 * f43;
            double f46 = f40 * f43 + (((double)f4) * f33 * f44 + (f31 * f8 + f30 * f9));
            double f47 = f36 * f43 - f37 * f44;
            double f48 = f44 * f40 + f43 * f39;
            double f49 = f42 - f28;
            double f50 = Math.tan(f49 / 2.0);
            double f51 = (Math.sqrt(f50 * 3.0 * f50 + 4.0) - 1.0) * Math.sin(f49) / 3.0;
            path0.rLineTo(0.0f, 0.0f);
            path0.cubicTo(((float)(f38 * f51 + f10)), ((float)(f41 * f51 + f13)), ((float)(f45 - f51 * f47)), ((float)(f46 - f51 * f48)), ((float)f45), ((float)f46));
            ++v2;
            f28 = f42;
            f41 = f48;
            f38 = f47;
            f10 = f45;
            f13 = f46;
        }
    }

    public float[] getParams() {
        return this.b;
    }

    public char getType() {
        return this.a;
    }

    public void interpolatePathDataNode(k k0, k k1, float f) {
        this.a = k0.a;
        for(int v = 0; true; ++v) {
            float[] arr_f = k0.b;
            if(v >= arr_f.length) {
                break;
            }
            this.b[v] = k1.b[v] * f + (1.0f - f) * arr_f[v];
        }
    }

    @Deprecated
    public static void nodesToPath(k[] arr_k, Path path0) {
        l.nodesToPath(arr_k, path0);
    }
}

