package com.google.android.exoplayer2.source.dash;

import Q3.F;
import Q3.P;
import Q3.Q;
import Q3.j;
import Q3.r;
import T3.a;
import T3.n;
import T3.q;
import U3.b;
import U3.d;
import android.net.Uri;
import android.os.Handler;
import h4.J;
import h4.h;
import h4.s;
import h4.z;
import java.util.List;
import w3.p;

public final class DashMediaSource.Factory implements Q {
    public final a a;
    public final h b;
    public p c;
    public J d;
    public List e;
    public j f;
    public z g;
    public long h;
    public boolean i;
    public boolean j;
    public Object k;

    public DashMediaSource.Factory(a a0, h h0) {
        super();
        this.a = (a)j4.a.checkNotNull(a0);
        this.b = h0;
        this.c = p.getDummyDrmSessionManager();
        this.g = new s();
        this.h = 30000L;
        this.f = new r();
    }

    public DashMediaSource.Factory(h h0) {
        this(new q(h0), h0);
    }

    @Override  // Q3.Q
    public F createMediaSource(Uri uri0) {
        return this.createMediaSource(uri0);
    }

    public n createMediaSource(b b0) {
        j4.a.checkArgument(!b0.dynamic);
        this.j = true;
        if(this.e != null && !this.e.isEmpty()) {
            b0 = b0.copy(this.e);
        }
        return new n(b0, null, null, null, this.a, this.f, this.c, this.g, this.h, this.i, this.k);
    }

    @Deprecated
    public n createMediaSource(b b0, Handler handler0, P p0) {
        n n0 = this.createMediaSource(b0);
        if(handler0 != null && p0 != null) {
            n0.addEventListener(handler0, p0);
        }
        return n0;
    }

    public n createMediaSource(Uri uri0) {
        this.j = true;
        if(this.d == null) {
            this.d = new d();
        }
        List list0 = this.e;
        if(list0 != null) {
            this.d = new P3.b(this.d, list0);
        }
        return new n(null, ((Uri)j4.a.checkNotNull(uri0)), this.b, this.d, this.a, this.f, this.c, this.g, this.h, this.i, this.k);
    }

    @Deprecated
    public n createMediaSource(Uri uri0, Handler handler0, P p0) {
        n n0 = this.createMediaSource(uri0);
        if(handler0 != null && p0 != null) {
            n0.addEventListener(handler0, p0);
        }
        return n0;
    }

    @Override  // Q3.Q
    public int[] getSupportedTypes() {
        return new int[]{0};
    }

    public DashMediaSource.Factory setCompositeSequenceableLoaderFactory(j j0) {
        j4.a.checkState(!this.j);
        this.f = (j)j4.a.checkNotNull(j0);
        return this;
    }

    @Override  // Q3.Q
    public Q setDrmSessionManager(p p0) {
        return this.setDrmSessionManager(p0);
    }

    public DashMediaSource.Factory setDrmSessionManager(p p0) {
        j4.a.checkState(!this.j);
        if(p0 == null) {
            p0 = p.getDummyDrmSessionManager();
        }
        this.c = p0;
        return this;
    }

    @Deprecated
    public DashMediaSource.Factory setLivePresentationDelayMs(long v) {
        return v == -1L ? this.setLivePresentationDelayMs(30000L, false) : this.setLivePresentationDelayMs(v, true);
    }

    public DashMediaSource.Factory setLivePresentationDelayMs(long v, boolean z) {
        j4.a.checkState(!this.j);
        this.h = v;
        this.i = z;
        return this;
    }

    public DashMediaSource.Factory setLoadErrorHandlingPolicy(z z0) {
        j4.a.checkState(!this.j);
        this.g = z0;
        return this;
    }

    public DashMediaSource.Factory setManifestParser(J j0) {
        j4.a.checkState(!this.j);
        this.d = (J)j4.a.checkNotNull(j0);
        return this;
    }

    @Deprecated
    public DashMediaSource.Factory setMinLoadableRetryCount(int v) {
        return this.setLoadErrorHandlingPolicy(new s(v));
    }

    @Override  // Q3.Q
    public Q setStreamKeys(List list0) {
        return this.setStreamKeys(list0);
    }

    public DashMediaSource.Factory setStreamKeys(List list0) {
        j4.a.checkState(!this.j);
        this.e = list0;
        return this;
    }

    public DashMediaSource.Factory setTag(Object object0) {
        j4.a.checkState(!this.j);
        this.k = object0;
        return this;
    }
}

