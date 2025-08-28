package w3;

import com.google.android.exoplayer2.drm.b;
import com.google.android.exoplayer2.drm.f;
import h4.s;
import h4.z;
import j4.a;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import r3.k;

public final class i {
    public final HashMap a;
    public UUID b;
    public x c;
    public boolean d;
    public int[] e;
    public boolean f;
    public z g;

    public i() {
        super();
        this.a = new HashMap();
        this.b = k.WIDEVINE_UUID;
        this.c = f.DEFAULT_PROVIDER;
        this.g = new s();
        this.e = new int[0];
    }

    public b build(D d0) {
        return new b(this.b, this.c, d0, this.a, this.d, this.e, this.f, this.g);
    }

    public i setKeyRequestParameters(Map map0) {
        this.a.clear();
        Map map1 = (Map)a.checkNotNull(map0);
        this.a.putAll(map1);
        return this;
    }

    public i setLoadErrorHandlingPolicy(z z0) {
        this.g = (z)a.checkNotNull(z0);
        return this;
    }

    public i setMultiSession(boolean z) {
        this.d = z;
        return this;
    }

    public i setPlayClearSamplesWithoutKeys(boolean z) {
        this.f = z;
        return this;
    }

    public i setUseDrmSessionsForClearContent(int[] arr_v) {
        for(int v = 0; v < arr_v.length; ++v) {
            boolean z = true;
            switch(arr_v[v]) {
                case 1: 
                case 2: {
                    break;
                }
                default: {
                    z = false;
                }
            }
            a.checkArgument(z);
        }
        this.e = (int[])arr_v.clone();
        return this;
    }

    public i setUuidAndExoMediaDrmProvider(UUID uUID0, x x0) {
        this.b = (UUID)a.checkNotNull(uUID0);
        this.c = (x)a.checkNotNull(x0);
        return this;
    }
}

