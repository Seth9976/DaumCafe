package ch.hsr.geohash.queries;

import c2.a;
import ch.hsr.geohash.BoundingBox;
import ch.hsr.geohash.GeoHash;
import ch.hsr.geohash.WGS84Point;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GeoHashBoundingBoxQuery implements a, Serializable {
    private BoundingBox boundingBox;
    private List searchHashes;
    private static final long serialVersionUID = 0x7FFF974F59A8FCBBL;

    public GeoHashBoundingBoxQuery(BoundingBox boundingBox0) {
        super();
        this.searchHashes = new ArrayList(4);
        int v = d2.a.numberOfBitsForOverlappingGeoHash(boundingBox0);
        WGS84Point wGS84Point0 = boundingBox0.getCenterPoint();
        GeoHash geoHash0 = GeoHash.withBitPrecision(wGS84Point0.getLatitude(), wGS84Point0.getLongitude(), v);
        if(this.hashFits(geoHash0, boundingBox0)) {
            this.addSearchHash(geoHash0);
            return;
        }
        this.expandSearch(geoHash0, boundingBox0);
    }

    private void addSearchHash(GeoHash geoHash0) {
        BoundingBox boundingBox0 = this.boundingBox;
        if(boundingBox0 == null) {
            this.boundingBox = new BoundingBox(geoHash0.getBoundingBox());
        }
        else {
            boundingBox0.expandToInclude(geoHash0.getBoundingBox());
        }
        this.searchHashes.add(geoHash0);
    }

    @Override  // c2.a
    public boolean contains(GeoHash geoHash0) {
        for(Object object0: this.searchHashes) {
            if(geoHash0.within(((GeoHash)object0))) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override  // c2.a
    public boolean contains(WGS84Point wGS84Point0) {
        return this.contains(GeoHash.withBitPrecision(wGS84Point0.getLatitude(), wGS84Point0.getLongitude(), 0x40));
    }

    private void expandSearch(GeoHash geoHash0, BoundingBox boundingBox0) {
        this.addSearchHash(geoHash0);
        GeoHash[] arr_geoHash = geoHash0.getAdjacent();
        for(int v = 0; v < arr_geoHash.length; ++v) {
            GeoHash geoHash1 = arr_geoHash[v];
            if(geoHash1.getBoundingBox().intersects(boundingBox0) && !this.searchHashes.contains(geoHash1)) {
                this.addSearchHash(geoHash1);
            }
        }
    }

    @Override  // c2.a
    public List getSearchHashes() {
        return this.searchHashes;
    }

    @Override  // c2.a
    public String getWktBox() {
        return "BOX(" + this.boundingBox.getMinLon() + " " + this.boundingBox.getMinLat() + "," + this.boundingBox.getMaxLon() + " " + this.boundingBox.getMaxLat() + ")";
    }

    // 去混淆评级： 低(20)
    private boolean hashFits(GeoHash geoHash0, BoundingBox boundingBox0) {
        return geoHash0.contains(boundingBox0.getUpperLeft()) && geoHash0.contains(boundingBox0.getLowerRight());
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: this.searchHashes) {
            stringBuilder0.append(((GeoHash)object0));
            stringBuilder0.append("\n");
        }
        return stringBuilder0.toString();
    }
}

