package com.google.common.math;

import com.google.common.base.j0;
import kotlin.jvm.internal.z;

public abstract class i {
    public i() {
        super();
    }

    public static i forNaN() {
        return f.a;
    }

    public static i horizontal(double f) {
        j0.checkArgument(z.isFinite(f));
        return new g(0.0, f);
    }

    public abstract i inverse();

    public abstract boolean isHorizontal();

    public abstract boolean isVertical();

    public static e mapping(double f, double f1) {
        j0.checkArgument(z.isFinite(f) && z.isFinite(f1));
        return new e(f, f1);
    }

    public abstract double slope();

    public abstract double transform(double arg1);

    public static i vertical(double f) {
        j0.checkArgument(z.isFinite(f));
        return new h(f);
    }
}

