package d2;

import ch.hsr.geohash.BoundingBox;

public final class a {
    public static final double[] a;
    public static final double[] b;

    static {
        a.a = new double[0x40];
        a.b = new double[0x40];
        for(int v = 0; v < 0x40; ++v) {
            a.a[v] = 180.0 / Math.pow(2.0, v / 2);
            a.b[v] = 360.0 / Math.pow(2.0, (v + 1) / 2);
        }
    }

    public a() {
        super();
    }

    public static final int numberOfBitsForOverlappingGeoHash(BoundingBox boundingBox0) {
        double f = boundingBox0.getLatitudeSize();
        double f1 = boundingBox0.getLongitudeSize();
        int v;
        for(v = 0x3F; (a.a[v] < f || a.b[v] < f1) && v > 0; --v) {
        }
        return v;
    }
}

