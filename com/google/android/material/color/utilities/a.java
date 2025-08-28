package com.google.android.material.color.utilities;

public abstract class a {
    public static int cam16Ucs(int v, int v1, double f) {
        b b0 = b.fromInt(v);
        b b1 = b.fromInt(v1);
        double f1 = b0.getJstar();
        double f2 = b0.getAstar();
        double f3 = b0.getBstar();
        return b.fromUcs((b1.getJstar() - f1) * f + f1, (b1.getAstar() - f2) * f + f2, (b1.getBstar() - f3) * f + f3).toInt();
    }

    public static int harmonize(int v, int v1) {
        d d0 = d.fromInt(v);
        d d1 = d.fromInt(v1);
        return d.from(f.sanitizeDegreesDouble(f.rotationDirection(d0.getHue(), d1.getHue()) * Math.min(f.differenceDegrees(d0.getHue(), d1.getHue()) * 0.5, 15.0) + d0.getHue()), d0.getChroma(), d0.getTone()).toInt();
    }

    public static int hctHue(int v, int v1, double f) {
        return d.from(b.fromInt(a.cam16Ucs(v, v1, f)).getHue(), b.fromInt(v).getChroma(), c.lstarFromArgb(v)).toInt();
    }
}

