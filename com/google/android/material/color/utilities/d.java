package com.google.android.material.color.utilities;

public final class d {
    public double a;
    public double b;
    public double c;
    public int d;

    public d(int v) {
        super();
        this.a(v);
    }

    public final void a(int v) {
        this.d = v;
        b b0 = b.fromInt(v);
        this.a = b0.getHue();
        this.b = b0.getChroma();
        this.c = c.lstarFromArgb(v);
    }

    public static d from(double f, double f1, double f2) {
        return new d(e.solveToInt(f, f1, f2));
    }

    public static d fromInt(int v) {
        return new d(v);
    }

    public double getChroma() {
        return this.b;
    }

    public double getHue() {
        return this.a;
    }

    public double getTone() {
        return this.c;
    }

    public d inViewingConditions(g g0) {
        double[] arr_f = b.fromInt(this.toInt()).b(g0, null);
        b b0 = b.a(arr_f[0], arr_f[1], arr_f[2], g.DEFAULT);
        return d.from(b0.getHue(), b0.getChroma(), c.lstarFromY(arr_f[1]));
    }

    public void setChroma(double f) {
        this.a(e.solveToInt(this.a, f, this.c));
    }

    public void setHue(double f) {
        this.a(e.solveToInt(f, this.b, this.c));
    }

    public void setTone(double f) {
        this.a(e.solveToInt(this.a, this.b, f));
    }

    public int toInt() {
        return this.d;
    }
}

