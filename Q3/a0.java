package Q3;

import android.net.Uri;
import h4.h;
import h4.s;
import h4.z;
import j4.a;
import java.util.List;
import w3.p;
import x3.k;
import x3.q;

public final class a0 implements Q {
    public final h a;
    public q b;
    public String c;
    public Object d;
    public p e;
    public z f;
    public int g;
    public boolean h;

    public a0(h h0) {
        this(h0, new k());
    }

    public a0(h h0, q q0) {
        super();
        this.a = h0;
        this.b = q0;
        this.e = p.getDummyDrmSessionManager();
        this.f = new s();
        this.g = 0x100000;
    }

    @Override  // Q3.Q
    public F createMediaSource(Uri uri0) {
        return this.createMediaSource(uri0);
    }

    public b0 createMediaSource(Uri uri0) {
        this.h = true;
        return new b0(uri0, this.a, this.b, this.e, this.f, this.c, this.g, this.d);
    }

    @Override  // Q3.Q
    public int[] getSupportedTypes() {
        return new int[]{3};
    }

    public a0 setContinueLoadingCheckIntervalBytes(int v) {
        a.checkState(!this.h);
        this.g = v;
        return this;
    }

    public a0 setCustomCacheKey(String s) {
        a.checkState(!this.h);
        this.c = s;
        return this;
    }

    @Override  // Q3.Q
    public Q setDrmSessionManager(p p0) {
        return this.setDrmSessionManager(p0);
    }

    public a0 setDrmSessionManager(p p0) {
        a.checkState(!this.h);
        if(p0 == null) {
            p0 = p.getDummyDrmSessionManager();
        }
        this.e = p0;
        return this;
    }

    @Deprecated
    public a0 setExtractorsFactory(q q0) {
        a.checkState(!this.h);
        this.b = q0;
        return this;
    }

    public a0 setLoadErrorHandlingPolicy(z z0) {
        a.checkState(!this.h);
        this.f = z0;
        return this;
    }

    @Override  // Q3.Q
    public Q setStreamKeys(List list0) {
        return Q.super.setStreamKeys(list0);
    }

    public a0 setTag(Object object0) {
        a.checkState(!this.h);
        this.d = object0;
        return this;
    }
}

