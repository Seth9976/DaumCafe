package androidx.compose.animation.core;

public abstract class i0 {
    public static final long a(v v0, v v1, double f, double f1, double f2, double f3) {
        double f15;
        double f14;
        int v2 = Double.compare(f2, 0.0);
        if(v2 == 0 && f1 == 0.0) {
            return 0L;
        }
        if(v2 < 0) {
            f1 = -f1;
        }
        double f4 = Math.abs(f2);
        if(Double.compare(f, 1.0) > 0) {
            double f5 = v0.getReal();
            double f6 = v1.getReal();
            double f7 = f5 - f6;
            double f8 = (f5 * f4 - f1) / f7;
            double f9 = f4 - f8;
            double f10 = Math.log(Math.abs(f3 / f9)) / f5;
            double f11 = Math.log(Math.abs(f3 / f8)) / f6;
            if(Double.isInfinite(f10) || Double.isNaN(f10)) {
                f10 = f11;
            }
            else if(!Double.isInfinite(f11) && !Double.isNaN(f11)) {
                f10 = Math.max(f10, f11);
            }
            double f12 = f9 * f5;
            double f13 = Math.log(f12 / (-f8 * f6)) / (f6 - f5);
            if(Double.isNaN(f13) || f13 <= 0.0) {
                f14 = -f3;
                f15 = f10;
            }
            else if(f13 > 0.0 && -(Math.exp(f13 * f6) * f8 + Math.exp(f5 * f13) * f9) < f3) {
                f14 = -f3;
                f15 = f8 <= 0.0 || f9 >= 0.0 ? f10 : 0.0;
            }
            else {
                f15 = Math.log(-(f8 * f6 * f6) / (f12 * f5)) / f7;
                f14 = f3;
            }
            double f16 = f8 * f6;
            if(Math.abs(Math.exp(f6 * f15) * f16 + Math.exp(f5 * f15) * f12) >= 0.0001) {
                int v3 = 0;
                double f17 = 1.797693E+308;
                while(f17 > 0.001 && v3 < 100) {
                    ++v3;
                    double f18 = f15 - (Math.exp(f6 * f15) * f8 + Math.exp(f5 * f15) * f9 + f14) / (Math.exp(f6 * f15) * f16 + Math.exp(f5 * f15) * f12);
                    f17 = Math.abs(f15 - f18);
                    f15 = f18;
                }
                return (long)(f15 * 1000.0);
            }
        }
        else {
            if(f < 1.0) {
                double f19 = v0.getReal();
                double f20 = (f1 - f19 * f4) / v0.getImaginary();
                return (long)(Math.log(f3 / Math.sqrt(f20 * f20 + f4 * f4)) / f19 * 1000.0);
            }
            double f21 = v0.getReal();
            double f22 = f21 * f4;
            double f23 = f1 - f22;
            double f24 = Math.log(Math.abs(f3 / f4)) / f21;
            double f25 = Math.log(Math.abs(f3 / f23));
            double f26 = f25;
            for(int v4 = 0; v4 < 6; ++v4) {
                f26 = f25 - Math.log(Math.abs(f26 / f21));
            }
            double f27 = f26 / f21;
            if(Double.isInfinite(f24) || Double.isNaN(f24)) {
                f24 = f27;
            }
            else if(!Double.isInfinite(f27) && !Double.isNaN(f27)) {
                f24 = Math.max(f24, f27);
            }
            double f28 = -(f22 + f23) / (f21 * f23);
            double f29 = f21 * f28;
            double f30 = Math.exp(f29);
            double f31 = Math.exp(f29);
            if(Double.isNaN(f28) || f28 <= 0.0) {
                f3 = -f3;
            }
            else if(f28 > 0.0 && -(f31 * (f23 * f28) + f30 * f4) < f3) {
                if(f23 < 0.0 && f4 > 0.0) {
                    f24 = 0.0;
                }
                f3 = -f3;
            }
            else {
                f24 = -(2.0 / f21) - f4 / f23;
            }
            f15 = f24;
            int v5 = 0;
            for(double f32 = 1.797693E+308; f32 > 0.001 && v5 < 100; f32 = f35) {
                ++v5;
                double f33 = f21 * f15;
                double f34 = f15 - (Math.exp(f33) * (f23 * f15 + f4) + f3) / (Math.exp(f33) * ((f33 + 1.0) * f23 + f22));
                double f35 = Math.abs(f15 - f34);
                f15 = f34;
            }
        }
        return (long)(f15 * 1000.0);
    }

    public static final long estimateAnimationDurationMillis(double f, double f1, double f2, double f3, double f4) {
        double f5 = Math.sqrt(f) * (2.0 * f1);
        double f6 = f5 * f5 - 4.0 * f;
        v v0 = w.complexSqrt(f6);
        v.access$set_real$p(v0, v.access$get_real$p(v0) + -f5);
        v.access$set_real$p(v0, v.access$get_real$p(v0) * 0.5);
        v.access$set_imaginary$p(v0, v.access$get_imaginary$p(v0) * 0.5);
        v v1 = w.complexSqrt(f6);
        v.access$set_real$p(v1, v.access$get_real$p(v1) * -1.0);
        v.access$set_imaginary$p(v1, v.access$get_imaginary$p(v1) * -1.0);
        v.access$set_real$p(v1, v.access$get_real$p(v1) + -f5);
        v.access$set_real$p(v1, v.access$get_real$p(v1) * 0.5);
        v.access$set_imaginary$p(v1, v.access$get_imaginary$p(v1) * 0.5);
        return i0.a(v0, v1, f1, f2, f3, f4);
    }

    public static final long estimateAnimationDurationMillis(double f, double f1, double f2, double f3, double f4, double f5) {
        double f6 = f1 * f1 - 4.0 * f2 * f;
        double f7 = 1.0 / (2.0 * f2);
        v v0 = w.complexSqrt(f6);
        v.access$set_real$p(v0, v.access$get_real$p(v0) + -f1);
        v.access$set_real$p(v0, v.access$get_real$p(v0) * f7);
        v.access$set_imaginary$p(v0, v.access$get_imaginary$p(v0) * f7);
        v v1 = w.complexSqrt(f6);
        v.access$set_real$p(v1, v.access$get_real$p(v1) * -1.0);
        v.access$set_imaginary$p(v1, v.access$get_imaginary$p(v1) * -1.0);
        v.access$set_real$p(v1, v.access$get_real$p(v1) + -f1);
        v.access$set_real$p(v1, v.access$get_real$p(v1) * f7);
        v.access$set_imaginary$p(v1, v.access$get_imaginary$p(v1) * f7);
        return i0.a(v0, v1, f1 / (Math.sqrt(f * f2) * 2.0), f3, f4, f5);
    }

    public static final long estimateAnimationDurationMillis(float f, float f1, float f2, float f3, float f4) {
        return f1 == 0.0f ? 0x8637BD05AF6L : i0.estimateAnimationDurationMillis(f, f1, f2, f3, f4);
    }
}

