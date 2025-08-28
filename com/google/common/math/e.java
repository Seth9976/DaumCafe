package com.google.common.math;

import com.google.common.base.j0;
import kotlin.jvm.internal.z;

public final class e {
    public final double a;
    public final double b;

    public e(double f, double f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public i and(double f, double f1) {
        boolean z = false;
        j0.checkArgument(z.isFinite(f) && z.isFinite(f1));
        double f2 = this.a;
        double f3 = this.b;
        if(Double.compare(f, f2) == 0) {
            if(f1 != f3) {
                z = true;
            }
            j0.checkArgument(z);
            return new h(f2);
        }
        return this.withSlope((f1 - f3) / (f - f2));
    }

    public i withSlope(double f) {
        j0.checkArgument(!Double.isNaN(f));
        double f1 = this.a;
        return z.isFinite(f) ? new g(f, this.b - f1 * f) : new h(f1);
    }
}

