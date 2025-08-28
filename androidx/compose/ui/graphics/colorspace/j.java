package androidx.compose.ui.graphics.colorspace;

import androidx.collection.Q;
import kotlin.jvm.internal.A;

public abstract class j {
    public static final o a(i i0, i i1, int v) {
        if(i0 == i1) {
            return o.Companion.identity$ui_graphics_release(i0);
        }
        if(g.equals-impl0(i0.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw()) && g.equals-impl0(i1.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw())) {
            A.checkNotNull(i0, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            A.checkNotNull(i1, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            return new n(((Rgb)i0), ((Rgb)i1), v, null);
        }
        return new o(i0, i1, v, null);
    }

    public static final double absRcpResponse(double f, double f1, double f2, double f3, double f4, double f5) {
        return f < 0.0 ? Math.copySign(j.rcpResponse(-f, f1, f2, f3, f4, f5), f) : Math.copySign(j.rcpResponse(f, f1, f2, f3, f4, f5), f);
    }

    public static final double absResponse(double f, double f1, double f2, double f3, double f4, double f5) {
        return f < 0.0 ? Math.copySign(j.response(-f, f1, f2, f3, f4, f5), f) : Math.copySign(j.response(f, f1, f2, f3, f4, f5), f);
    }

    public static final i adapt(i i0, E e0) {
        return j.adapt$default(i0, e0, null, 2, null);
    }

    public static final i adapt(i i0, E e0, e e1) {
        if(g.equals-impl0(i0.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw())) {
            A.checkNotNull(i0, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            if(j.compare(((Rgb)i0).getWhitePoint(), e0)) {
                return i0;
            }
            float[] arr_f = e0.toXyz$ui_graphics_release();
            return new Rgb(((Rgb)i0), j.mul3x3(j.chromaticAdaptation(e1.getTransform$ui_graphics_release(), ((Rgb)i0).getWhitePoint().toXyz$ui_graphics_release(), arr_f), ((Rgb)i0).getTransform$ui_graphics_release()), e0);
        }
        return i0;
    }

    public static i adapt$default(i i0, E e0, e e1, int v, Object object0) {
        if((v & 2) != 0) {
            e1 = e.Companion.getBradford();
        }
        return j.adapt(i0, e0, e1);
    }

    public static final float[] chromaticAdaptation(float[] arr_f, float[] arr_f1, float[] arr_f2) {
        float[] arr_f3 = j.mul3x3Float3(arr_f, arr_f1);
        float[] arr_f4 = j.mul3x3Float3(arr_f, arr_f2);
        float[] arr_f5 = {arr_f4[0] / arr_f3[0], arr_f4[1] / arr_f3[1], arr_f4[2] / arr_f3[2]};
        return j.mul3x3(j.inverse3x3(arr_f), j.mul3x3Diag(arr_f5, arr_f));
    }

    public static final boolean compare(D d0, D d1) {
        return d1 != null && Math.abs(d0.getA() - d1.getA()) < 0.001 && Math.abs(d0.getB() - d1.getB()) < 0.001 && Math.abs(d0.getC() - d1.getC()) < 0.001 && Math.abs(d0.getD() - d1.getD()) < 0.002 && Math.abs(d0.getE() - d1.getE()) < 0.001 && Math.abs(d0.getF() - d1.getF()) < 0.001 && Math.abs(d0.getGamma() - d1.getGamma()) < 0.001;
    }

    public static final boolean compare(E e0, E e1) {
        return e0 == e1 ? true : Math.abs(e0.getX() - e1.getX()) < 0.001f && Math.abs(e0.getY() - e1.getY()) < 0.001f;
    }

    public static final boolean compare(float[] arr_f, float[] arr_f1) {
        if(arr_f == arr_f1) {
            return true;
        }
        for(int v = 0; v < arr_f.length; ++v) {
            if(Float.compare(arr_f[v], arr_f1[v]) != 0 && Math.abs(arr_f[v] - arr_f1[v]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    public static final o connect-YBCOT_4(i i0, i i1, int v) {
        int v1 = i0.getId$ui_graphics_release();
        int v2 = i1.getId$ui_graphics_release();
        if((v1 | v2) < 0) {
            return j.a(i0, i1, v);
        }
        Q q0 = p.getConnectors();
        int v3 = v1 | v2 << 6 | v << 12;
        Object object0 = q0.get(v3);
        if(object0 == null) {
            object0 = j.a(i0, i1, v);
            q0.set(v3, object0);
        }
        return (o)object0;
    }

    public static o connect-YBCOT_4$default(i i0, i i1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            i1 = k.INSTANCE.getSrgb();
        }
        if((v1 & 2) != 0) {
            v = x.Companion.getPerceptual-uksYyKA();
        }
        return j.connect-YBCOT_4(i0, i1, v);
    }

    public static final float[] inverse3x3(float[] arr_f) {
        float f = arr_f[0];
        float f1 = arr_f[3];
        float f2 = arr_f[6];
        float f3 = arr_f[1];
        float f4 = arr_f[4];
        float f5 = arr_f[7];
        float f6 = arr_f[2];
        float f7 = arr_f[5];
        float f8 = arr_f[8];
        float f9 = f4 * f8 - f5 * f7;
        float f10 = f5 * f6 - f3 * f8;
        float f11 = f3 * f7 - f4 * f6;
        float f12 = f2 * f11 + (f1 * f10 + f * f9);
        float[] arr_f1 = new float[arr_f.length];
        arr_f1[0] = f9 / f12;
        arr_f1[1] = f10 / f12;
        arr_f1[2] = f11 / f12;
        arr_f1[3] = (f2 * f7 - f1 * f8) / f12;
        arr_f1[4] = (f8 * f - f2 * f6) / f12;
        arr_f1[5] = (f6 * f1 - f7 * f) / f12;
        arr_f1[6] = (f1 * f5 - f2 * f4) / f12;
        arr_f1[7] = (f2 * f3 - f5 * f) / f12;
        arr_f1[8] = (f * f4 - f1 * f3) / f12;
        return arr_f1;
    }

    public static final float[] mul3x3(float[] arr_f, float[] arr_f1) {
        float f = arr_f[0];
        float f1 = arr_f1[0];
        float f2 = arr_f[3];
        float f3 = arr_f1[1];
        float f4 = arr_f[6];
        float f5 = arr_f1[2];
        float f6 = arr_f[1];
        float f7 = arr_f[4];
        float f8 = arr_f[7];
        float f9 = arr_f[2];
        float f10 = arr_f[5];
        float f11 = arr_f[8];
        float f12 = arr_f1[3];
        float f13 = arr_f1[4];
        float f14 = f4 * arr_f1[5] + (f2 * f13 + f * f12);
        float f15 = f8 * arr_f1[5] + (f7 * f13 + f6 * f12);
        float f16 = arr_f1[5] * f11 + (f13 * f10 + f12 * f9);
        float f17 = arr_f1[6];
        float f18 = arr_f1[7];
        return new float[]{f4 * f5 + (f2 * f3 + f * f1), f8 * f5 + (f7 * f3 + f6 * f1), f5 * f11 + (f3 * f10 + f1 * f9), f14, f15, f16, f4 * arr_f1[8] + (f2 * f18 + f * f17), f8 * arr_f1[8] + (f7 * f18 + f6 * f17), f11 * arr_f1[8] + (f10 * f18 + f9 * f17)};
    }

    public static final float[] mul3x3Diag(float[] arr_f, float[] arr_f1) {
        float f = arr_f[0];
        float f1 = arr_f1[0] * f;
        float f2 = arr_f[1];
        float f3 = arr_f1[1] * f2;
        float f4 = arr_f[2];
        return new float[]{f1, f3, arr_f1[2] * f4, arr_f1[3] * f, arr_f1[4] * f2, arr_f1[5] * f4, f * arr_f1[6], f2 * arr_f1[7], f4 * arr_f1[8]};
    }

    public static final float[] mul3x3Float3(float[] arr_f, float[] arr_f1) {
        float f = arr_f1[0];
        float f1 = arr_f1[1];
        float f2 = arr_f1[2];
        arr_f1[0] = arr_f[6] * f2 + (arr_f[3] * f1 + arr_f[0] * f);
        arr_f1[1] = arr_f[7] * f2 + (arr_f[4] * f1 + arr_f[1] * f);
        arr_f1[2] = arr_f[8] * f2 + (arr_f[5] * f1 + arr_f[2] * f);
        return arr_f1;
    }

    public static final float mul3x3Float3_0(float[] arr_f, float f, float f1, float f2) {
        return arr_f[6] * f2 + (arr_f[3] * f1 + arr_f[0] * f);
    }

    public static final float mul3x3Float3_1(float[] arr_f, float f, float f1, float f2) {
        return arr_f[7] * f2 + (arr_f[4] * f1 + arr_f[1] * f);
    }

    public static final float mul3x3Float3_2(float[] arr_f, float f, float f1, float f2) {
        return arr_f[8] * f2 + (arr_f[5] * f1 + arr_f[2] * f);
    }

    public static final double rcpResponse(double f, double f1, double f2, double f3, double f4, double f5) {
        return f >= f4 * f3 ? (Math.pow(f, 1.0 / f5) - f2) / f1 : f / f3;
    }

    public static final double rcpResponse(double f, double f1, double f2, double f3, double f4, double f5, double f6, double f7) {
        return f >= f4 * f3 ? (Math.pow(f - f5, 1.0 / f7) - f2) / f1 : (f - f6) / f3;
    }

    public static final double response(double f, double f1, double f2, double f3, double f4, double f5) {
        return f >= f4 ? Math.pow(f1 * f + f2, f5) : f * f3;
    }

    public static final double response(double f, double f1, double f2, double f3, double f4, double f5, double f6, double f7) {
        return f >= f4 ? Math.pow(f1 * f + f2, f7) + f5 : f3 * f + f6;
    }
}

