package u4;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.h;
import s4.c;
import s4.d;

public final class K {
    public final SparseIntArray a;
    public final d b;

    public K() {
        this(c.getInstance());
    }

    public K(d d0) {
        super();
        this.a = new SparseIntArray();
        s.checkNotNull(d0);
        this.b = d0;
    }

    public final int zaa(Context context0, int v) {
        return this.a.get(v, -1);
    }

    public final int zab(Context context0, h h0) {
        SparseIntArray sparseIntArray0;
        s.checkNotNull(context0);
        s.checkNotNull(h0);
        int v = 0;
        if(!h0.requiresGooglePlayServices()) {
            return 0;
        }
        int v1 = h0.getMinApkVersion();
        int v2 = this.zaa(context0, v1);
        if(v2 == -1) {
            for(int v3 = 0; true; ++v3) {
                sparseIntArray0 = this.a;
                if(v3 >= sparseIntArray0.size()) {
                    v = -1;
                    break;
                }
                int v4 = sparseIntArray0.keyAt(v3);
                if(v4 > v1 && sparseIntArray0.get(v4) == 0) {
                    break;
                }
            }
            v2 = v == -1 ? this.b.isGooglePlayServicesAvailable(context0, v1) : v;
            sparseIntArray0.put(v1, v2);
        }
        return v2;
    }

    public final void zac() {
        this.a.clear();
    }
}

