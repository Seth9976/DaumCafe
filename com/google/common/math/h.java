package com.google.common.math;

public final class h extends i {
    public final double a;
    public g b;

    public h(double f) {
        super();
        this.a = f;
        this.b = null;
    }

    public h(double f, g g0) {
        super();
        this.a = f;
        this.b = g0;
    }

    @Override  // com.google.common.math.i
    public i inverse() {
        g g0 = this.b;
        if(g0 == null) {
            g0 = new g(0.0, this.a, this);
            this.b = g0;
        }
        return g0;
    }

    @Override  // com.google.common.math.i
    public boolean isHorizontal() {
        return false;
    }

    @Override  // com.google.common.math.i
    public boolean isVertical() {
        return true;
    }

    @Override  // com.google.common.math.i
    public double slope() {
        throw new IllegalStateException();
    }

    @Override
    public String toString() {
        return String.format("x = %g", this.a);
    }

    @Override  // com.google.common.math.i
    public double transform(double f) {
        throw new IllegalStateException();
    }
}

