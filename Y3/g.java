package Y3;

import android.util.SparseArray;

public final class g {
    public final int clutId;
    public final int depth;
    public final boolean fillFlag;
    public final int height;
    public final int id;
    public final int levelOfCompatibility;
    public final int pixelCode2Bit;
    public final int pixelCode4Bit;
    public final int pixelCode8Bit;
    public final SparseArray regionObjects;
    public final int width;

    public g(int v, boolean z, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, SparseArray sparseArray0) {
        super();
        this.id = v;
        this.fillFlag = z;
        this.width = v1;
        this.height = v2;
        this.levelOfCompatibility = v3;
        this.depth = v4;
        this.clutId = v5;
        this.pixelCode8Bit = v6;
        this.pixelCode4Bit = v7;
        this.pixelCode2Bit = v8;
        this.regionObjects = sparseArray0;
    }

    public void mergeFrom(g g0) {
        SparseArray sparseArray0 = g0.regionObjects;
        for(int v = 0; v < sparseArray0.size(); ++v) {
            int v1 = sparseArray0.keyAt(v);
            Object object0 = sparseArray0.valueAt(v);
            this.regionObjects.put(v1, object0);
        }
    }
}

