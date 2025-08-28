package com.google.common.math;

import com.google.common.base.j0;
import com.google.common.primitives.d;
import java.util.Iterator;
import kotlin.jvm.internal.z;

public final class l {
    public long a;
    public double b;
    public double c;
    public double d;
    public double e;

    public l() {
        super();
        this.a = 0L;
        this.b = 0.0;
        this.c = 0.0;
        this.d = NaN;
        this.e = NaN;
    }

    public static double a(double f, double f1) {
        if(d.isFinite(f)) {
            return f1;
        }
        return d.isFinite(f1) || f == f1 ? f : NaN;
    }

    public void add(double f) {
        long v = this.a;
        if(Long.compare(v, 0L) == 0) {
            this.a = 1L;
            this.b = f;
            this.d = f;
            this.e = f;
            if(!d.isFinite(f)) {
                this.c = NaN;
            }
        }
        else {
            this.a = v + 1L;
            if(!d.isFinite(f) || !d.isFinite(this.b)) {
                this.b = l.a(this.b, f);
                this.c = NaN;
            }
            else {
                double f1 = f - this.b;
                double f2 = f1 / ((double)this.a) + this.b;
                this.b = f2;
                this.c = (f - f2) * f1 + this.c;
            }
            this.d = Math.min(this.d, f);
            this.e = Math.max(this.e, f);
        }
    }

    public void addAll(Stats stats0) {
        if(stats0.count() == 0L) {
            return;
        }
        this.b(stats0.count(), stats0.mean(), stats0.sumOfSquaresOfDeltas(), stats0.min(), stats0.max());
    }

    public void addAll(l l0) {
        if(l0.count() == 0L) {
            return;
        }
        this.b(l0.count(), l0.mean(), l0.c, l0.min(), l0.max());
    }

    public void addAll(Iterable iterable0) {
        for(Object object0: iterable0) {
            this.add(((Number)object0).doubleValue());
        }
    }

    public void addAll(Iterator iterator0) {
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.add(((Number)object0).doubleValue());
        }
    }

    public void addAll(double[] arr_f) {
        for(int v = 0; v < arr_f.length; ++v) {
            this.add(arr_f[v]);
        }
    }

    public void addAll(int[] arr_v) {
        for(int v = 0; v < arr_v.length; ++v) {
            this.add(((double)arr_v[v]));
        }
    }

    public void addAll(long[] arr_v) {
        for(int v = 0; v < arr_v.length; ++v) {
            this.add(((double)arr_v[v]));
        }
    }

    public final void b(long v, double f, double f1, double f2, double f3) {
        long v1 = this.a;
        if(v1 == 0L) {
            this.a = v;
            this.b = f;
            this.c = f1;
            this.d = f2;
            this.e = f3;
            return;
        }
        this.a = v1 + v;
        if(!d.isFinite(this.b) || !d.isFinite(f)) {
            this.b = l.a(this.b, f);
            this.c = NaN;
        }
        else {
            double f4 = f - this.b;
            double f5 = f4 * ((double)v) / ((double)this.a) + this.b;
            this.b = f5;
            this.c = (f - f5) * f4 * ((double)v) + f1 + this.c;
        }
        this.d = Math.min(this.d, f2);
        this.e = Math.max(this.e, f3);
    }

    public long count() {
        return this.a;
    }

    public double max() {
        j0.checkState(this.a != 0L);
        return this.e;
    }

    public double mean() {
        j0.checkState(this.a != 0L);
        return this.b;
    }

    public double min() {
        j0.checkState(this.a != 0L);
        return this.d;
    }

    public final double populationStandardDeviation() {
        return Math.sqrt(this.populationVariance());
    }

    public final double populationVariance() {
        j0.checkState(this.a != 0L);
        if(Double.isNaN(this.c)) {
            return NaN;
        }
        return this.a == 1L ? 0.0 : z.q(this.c) / ((double)this.a);
    }

    public final double sampleStandardDeviation() {
        return Math.sqrt(this.sampleVariance());
    }

    public final double sampleVariance() {
        j0.checkState(this.a > 1L);
        return Double.isNaN(this.c) ? NaN : z.q(this.c) / ((double)(this.a - 1L));
    }

    public Stats snapshot() {
        return new Stats(this.a, this.b, this.c, this.d, this.e);
    }

    public final double sum() {
        return this.b * ((double)this.a);
    }
}

