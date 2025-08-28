package h4;

import android.content.Context;
import android.util.SparseArray;
import j4.Y;
import j4.d;

public final class n {
    public final Context a;
    public SparseArray b;
    public int c;
    public d d;
    public boolean e;

    public n(Context context0) {
        super();
        this.a = context0 == null ? null : context0.getApplicationContext();
        this.b = n.a(Y.getCountryCode(context0));
        this.c = 2000;
        this.d = d.DEFAULT;
        this.e = true;
    }

    public static SparseArray a(String s) {
        int[] arr_v = (int[])p.DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS.get(s);
        if(arr_v == null) {
            arr_v = new int[]{2, 2, 2, 2};
        }
        SparseArray sparseArray0 = new SparseArray(6);
        sparseArray0.append(0, 1000000L);
        sparseArray0.append(2, ((long)p.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI[arr_v[0]]));
        sparseArray0.append(3, ((long)p.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G[arr_v[1]]));
        sparseArray0.append(4, ((long)p.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G[arr_v[2]]));
        sparseArray0.append(5, ((long)p.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G[arr_v[3]]));
        sparseArray0.append(7, ((long)p.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI[arr_v[0]]));
        sparseArray0.append(9, ((long)p.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G[arr_v[3]]));
        return sparseArray0;
    }

    public p build() {
        return new p(this.a, this.b, this.c, this.d, this.e);
    }

    public n setClock(d d0) {
        this.d = d0;
        return this;
    }

    public n setInitialBitrateEstimate(int v, long v1) {
        this.b.put(v, v1);
        return this;
    }

    public n setInitialBitrateEstimate(long v) {
        for(int v1 = 0; v1 < this.b.size(); ++v1) {
            this.b.setValueAt(v1, v);
        }
        return this;
    }

    public n setInitialBitrateEstimate(String s) {
        this.b = n.a(Y.toUpperInvariant(s));
        return this;
    }

    public n setResetOnNetworkTypeChange(boolean z) {
        this.e = z;
        return this;
    }

    public n setSlidingWindowMaxWeight(int v) {
        this.c = v;
        return this;
    }
}

