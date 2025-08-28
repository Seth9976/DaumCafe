package Y3;

import android.util.SparseArray;

public final class i {
    public final SparseArray ancillaryCluts;
    public final SparseArray ancillaryObjects;
    public final int ancillaryPageId;
    public final SparseArray cluts;
    public c displayDefinition;
    public final SparseArray objects;
    public e pageComposition;
    public final SparseArray regions;
    public final int subtitlePageId;

    public i(int v, int v1) {
        super();
        this.subtitlePageId = v;
        this.ancillaryPageId = v1;
        this.regions = new SparseArray();
        this.cluts = new SparseArray();
        this.objects = new SparseArray();
        this.ancillaryCluts = new SparseArray();
        this.ancillaryObjects = new SparseArray();
    }

    public void reset() {
        this.regions.clear();
        this.cluts.clear();
        this.objects.clear();
        this.ancillaryCluts.clear();
        this.ancillaryObjects.clear();
        this.displayDefinition = null;
        this.pageComposition = null;
    }
}

