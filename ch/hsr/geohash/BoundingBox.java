package ch.hsr.geohash;

import java.io.Serializable;

public class BoundingBox implements Serializable {
    private double maxLat;
    private double maxLon;
    private double minLat;
    private double minLon;
    private static final long serialVersionUID = 0x9CD72D9C508FADACL;

    public BoundingBox(double f, double f1, double f2, double f3) {
        super();
        this.minLon = Math.min(f2, f3);
        this.maxLon = Math.max(f2, f3);
        this.minLat = Math.min(f, f1);
        this.maxLat = Math.max(f, f1);
    }

    public BoundingBox(BoundingBox boundingBox0) {
        this(boundingBox0.minLat, boundingBox0.maxLat, boundingBox0.minLon, boundingBox0.maxLon);
    }

    public BoundingBox(WGS84Point wGS84Point0, WGS84Point wGS84Point1) {
        this(wGS84Point0.getLatitude(), wGS84Point1.getLatitude(), wGS84Point0.getLongitude(), wGS84Point1.getLongitude());
    }

    public boolean contains(WGS84Point wGS84Point0) {
        return wGS84Point0.getLatitude() >= this.minLat && wGS84Point0.getLongitude() >= this.minLon && wGS84Point0.getLatitude() <= this.maxLat && wGS84Point0.getLongitude() <= this.maxLon;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof BoundingBox && (this.minLat == ((BoundingBox)object0).minLat && this.minLon == ((BoundingBox)object0).minLon && this.maxLat == ((BoundingBox)object0).maxLat && this.maxLon == ((BoundingBox)object0).maxLon);
    }

    public void expandToInclude(BoundingBox boundingBox0) {
        double f = boundingBox0.minLon;
        if(f < this.minLon) {
            this.minLon = f;
        }
        double f1 = boundingBox0.maxLon;
        if(f1 > this.maxLon) {
            this.maxLon = f1;
        }
        double f2 = boundingBox0.minLat;
        if(f2 < this.minLat) {
            this.minLat = f2;
        }
        double f3 = boundingBox0.maxLat;
        if(f3 > this.maxLat) {
            this.maxLat = f3;
        }
    }

    public WGS84Point getCenterPoint() {
        return new WGS84Point((this.minLat + this.maxLat) / 2.0, (this.minLon + this.maxLon) / 2.0);
    }

    public double getLatitudeSize() {
        return this.maxLat - this.minLat;
    }

    public double getLongitudeSize() {
        return this.maxLon - this.minLon;
    }

    public WGS84Point getLowerRight() {
        return new WGS84Point(this.minLat, this.maxLon);
    }

    public double getMaxLat() {
        return this.maxLat;
    }

    public double getMaxLon() {
        return this.maxLon;
    }

    public double getMinLat() {
        return this.minLat;
    }

    public double getMinLon() {
        return this.minLon;
    }

    public WGS84Point getUpperLeft() {
        return new WGS84Point(this.maxLat, this.minLon);
    }

    private static int hashCode(double f) {
        long v = Double.doubleToLongBits(f);
        return (int)(v ^ v >>> 0x20);
    }

    @Override
    public int hashCode() {
        return (((BoundingBox.hashCode(this.minLat) + 629) * 37 + BoundingBox.hashCode(this.maxLat)) * 37 + BoundingBox.hashCode(this.minLon)) * 37 + BoundingBox.hashCode(this.maxLon);
    }

    public boolean intersects(BoundingBox boundingBox0) {
        return boundingBox0.minLon <= this.maxLon && boundingBox0.maxLon >= this.minLon && boundingBox0.minLat <= this.maxLat && boundingBox0.maxLat >= this.minLat;
    }

    @Override
    public String toString() {
        return this.getUpperLeft() + " -> " + this.getLowerRight();
    }
}

