package com.google.common.math;

public final class g extends i {
    public final double a;
    public final double b;
    public i c;

    public g(double f, double f1) {
        super();
        this.a = f;
        this.b = f1;
        this.c = null;
    }

    public g(double f, double f1, i i0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = i0;
    }

    @Override  // com.google.common.math.i
    public i inverse() {
        i i0 = this.c;
        if(i0 == null) {
            double f = this.a;
            double f1 = this.b;
            i0 = Double.compare(f, 0.0) == 0 ? new h(f1, this) : new g(1.0 / f, f1 * -1.0 / f, this);
            this.c = i0;
        }
        return i0;
    }

    @Override  // com.google.common.math.i
    public boolean isHorizontal() {
        return this.a == 0.0;
    }

    @Override  // com.google.common.math.i
    public boolean isVertical() {
        return false;
    }

    @Override  // com.google.common.math.i
    public double slope() {
        return this.a;
    }

    @Override
    public String toString() {
        return String.format("y = %g * x + %g", this.a, this.b);
    }

    @Override  // com.google.common.math.i
    public double transform(double f) {
        return f * this.a + this.b;
    }
}

