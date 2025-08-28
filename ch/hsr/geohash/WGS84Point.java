package ch.hsr.geohash;

import java.io.Serializable;

public class WGS84Point implements Serializable {
    private final double latitude;
    private final double longitude;
    private static final long serialVersionUID = 0x678001DBCF4E3048L;

    public WGS84Point(double f, double f1) {
        super();
        this.latitude = f;
        this.longitude = f1;
        if(Math.abs(f) > 90.0 || Math.abs(f1) > 180.0) {
            throw new IllegalArgumentException("The supplied coordinates " + this + " are out of range.");
        }
    }

    public WGS84Point(WGS84Point wGS84Point0) {
        this(wGS84Point0.latitude, wGS84Point0.longitude);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof WGS84Point && this.latitude == ((WGS84Point)object0).latitude && this.longitude == ((WGS84Point)object0).longitude;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    @Override
    public int hashCode() {
        long v = Double.doubleToLongBits(this.latitude);
        long v1 = Double.doubleToLongBits(this.longitude);
        return (1302 + ((int)(v ^ v >>> 0x20))) * 0x1F + ((int)(v1 ^ v1 >>> 0x20));
    }

    @Override
    public String toString() {
        return String.format(("(" + this.latitude + "," + this.longitude + ")"));
    }
}

