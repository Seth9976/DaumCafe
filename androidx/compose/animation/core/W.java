package androidx.compose.animation.core;

import kotlin.Pair;
import kotlin.t;

public abstract class w {
    public static final Pair complexQuadraticFormula(double f, double f1, double f2) {
        double f3 = ((long)f1) * ((long)f1) - 0x4010000000000000L * ((long)f) * f2;
        double f4 = 1.0 / (((long)f) * 0x4000000000000000L);
        v v0 = w.complexSqrt(f3);
        v0.a += -((long)f1);
        v0.a *= f4;
        v0.b *= f4;
        v v1 = w.complexSqrt(f3);
        v1.a *= -1.0;
        v1.b *= -1.0;
        v1.a += -((long)f1);
        v1.a *= f4;
        v1.b *= f4;
        return t.to(v0, v1);
    }

    public static final v complexSqrt(double f) {
        return f < 0.0 ? new v(0.0, Math.sqrt(Math.abs(f))) : new v(Math.sqrt(f), 0.0);
    }

    public static final v minus(double f, v v0) {
        v0.a *= -1.0;
        v0.b *= -1.0;
        v0.a += f;
        return v0;
    }

    public static final v plus(double f, v v0) {
        v0.a += f;
        return v0;
    }

    public static final v times(double f, v v0) {
        v0.a *= f;
        v0.b *= f;
        return v0;
    }
}

