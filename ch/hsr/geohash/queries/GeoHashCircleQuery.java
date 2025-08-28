package ch.hsr.geohash.queries;

import androidx.compose.animation.j0;
import c2.a;
import ch.hsr.geohash.BoundingBox;
import ch.hsr.geohash.GeoHash;
import ch.hsr.geohash.WGS84Point;
import d2.b;
import java.io.Serializable;
import java.util.List;

public class GeoHashCircleQuery implements a, Serializable {
    private WGS84Point center;
    private GeoHashBoundingBoxQuery query;
    private double radius;
    private static final long serialVersionUID = 0x11882072826A6843L;

    public GeoHashCircleQuery(WGS84Point wGS84Point0, double f) {
        super();
        this.radius = f;
        this.center = wGS84Point0;
        this.query = new GeoHashBoundingBoxQuery(new BoundingBox(b.moveInDirection(b.moveInDirection(wGS84Point0, 0.0, f), 90.0, f), b.moveInDirection(b.moveInDirection(wGS84Point0, 180.0, f), 270.0, f)));
    }

    @Override  // c2.a
    public boolean contains(GeoHash geoHash0) {
        return this.query.contains(geoHash0);
    }

    @Override  // c2.a
    public boolean contains(WGS84Point wGS84Point0) {
        return this.query.contains(wGS84Point0);
    }

    private String getRadiusString() {
        return this.radius > 1000.0 ? this.radius / 1000.0 + "km" : this.radius + "m";
    }

    @Override  // c2.a
    public List getSearchHashes() {
        return this.query.getSearchHashes();
    }

    @Override  // c2.a
    public String getWktBox() {
        return this.query.getWktBox();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Cicle Query [center=");
        stringBuilder0.append(this.center);
        stringBuilder0.append(", radius=");
        return j0.r(stringBuilder0, this.getRadiusString(), "]");
    }
}

