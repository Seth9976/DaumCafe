package t4;

import com.google.android.gms.common.Feature;

public abstract class r {
    public final n a;
    public final Feature[] b;
    public final boolean c;
    public final int d;

    public r(n n0, Feature[] arr_feature, boolean z, int v) {
        super();
        this.a = n0;
        this.b = arr_feature;
        this.c = z;
        this.d = v;
    }

    public void clearListener() {
        this.a.clear();
    }

    public l getListenerKey() {
        return this.a.getListenerKey();
    }

    public Feature[] getRequiredFeatures() {
        return this.b;
    }

    public final int zaa() {
        return this.d;
    }

    public final boolean zab() {
        return this.c;
    }
}

