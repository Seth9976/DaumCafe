package com.google.android.exoplayer2.source.hls;

import Q3.F;
import Q3.P;
import Q3.Q;
import Q3.j;
import Q3.r;
import V3.d;
import V3.e;
import V3.n;
import V3.o;
import android.net.Uri;
import android.os.Handler;
import h4.h;
import h4.s;
import h4.z;
import j4.a;
import java.util.List;
import w3.p;

public final class HlsMediaSource.Factory implements Q {
    public final i a;
    public k b;
    public n c;
    public List d;
    public o e;
    public j f;
    public p g;
    public z h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public Object m;

    public HlsMediaSource.Factory(i i0) {
        super();
        this.a = (i)a.checkNotNull(i0);
        this.c = new V3.a();
        this.e = d.FACTORY;
        this.b = k.DEFAULT;
        this.g = p.getDummyDrmSessionManager();
        this.h = new s();
        this.f = new r();
        this.j = 1;
    }

    public HlsMediaSource.Factory(h h0) {
        this(new b(h0));
    }

    @Override  // Q3.Q
    public F createMediaSource(Uri uri0) {
        return this.createMediaSource(uri0);
    }

    public com.google.android.exoplayer2.source.hls.o createMediaSource(Uri uri0) {
        this.l = true;
        List list0 = this.d;
        if(list0 != null) {
            this.c = new e(this.c, list0);
        }
        k k0 = this.b;
        j j0 = this.f;
        p p0 = this.g;
        z z0 = this.h;
        n n0 = this.c;
        ((V3.b)this.e).getClass();
        d d0 = new d(this.a, z0, n0);
        return new com.google.android.exoplayer2.source.hls.o(uri0, this.a, k0, j0, p0, z0, d0, this.i, this.j, this.k, this.m);
    }

    @Deprecated
    public com.google.android.exoplayer2.source.hls.o createMediaSource(Uri uri0, Handler handler0, P p0) {
        com.google.android.exoplayer2.source.hls.o o0 = this.createMediaSource(uri0);
        if(handler0 != null && p0 != null) {
            o0.addEventListener(handler0, p0);
        }
        return o0;
    }

    @Override  // Q3.Q
    public int[] getSupportedTypes() {
        return new int[]{2};
    }

    public HlsMediaSource.Factory setAllowChunklessPreparation(boolean z) {
        a.checkState(!this.l);
        this.i = z;
        return this;
    }

    public HlsMediaSource.Factory setCompositeSequenceableLoaderFactory(j j0) {
        a.checkState(!this.l);
        this.f = (j)a.checkNotNull(j0);
        return this;
    }

    @Override  // Q3.Q
    public Q setDrmSessionManager(p p0) {
        return this.setDrmSessionManager(p0);
    }

    public HlsMediaSource.Factory setDrmSessionManager(p p0) {
        a.checkState(!this.l);
        if(p0 == null) {
            p0 = p.getDummyDrmSessionManager();
        }
        this.g = p0;
        return this;
    }

    public HlsMediaSource.Factory setExtractorFactory(k k0) {
        a.checkState(!this.l);
        this.b = (k)a.checkNotNull(k0);
        return this;
    }

    public HlsMediaSource.Factory setLoadErrorHandlingPolicy(z z0) {
        a.checkState(!this.l);
        this.h = z0;
        return this;
    }

    public HlsMediaSource.Factory setMetadataType(int v) {
        a.checkState(!this.l);
        this.j = v;
        return this;
    }

    @Deprecated
    public HlsMediaSource.Factory setMinLoadableRetryCount(int v) {
        a.checkState(!this.l);
        this.h = new s(v);
        return this;
    }

    public HlsMediaSource.Factory setPlaylistParserFactory(n n0) {
        a.checkState(!this.l);
        this.c = (n)a.checkNotNull(n0);
        return this;
    }

    public HlsMediaSource.Factory setPlaylistTrackerFactory(o o0) {
        a.checkState(!this.l);
        this.e = (o)a.checkNotNull(o0);
        return this;
    }

    @Override  // Q3.Q
    public Q setStreamKeys(List list0) {
        return this.setStreamKeys(list0);
    }

    public HlsMediaSource.Factory setStreamKeys(List list0) {
        a.checkState(!this.l);
        this.d = list0;
        return this;
    }

    public HlsMediaSource.Factory setTag(Object object0) {
        a.checkState(!this.l);
        this.m = object0;
        return this;
    }

    public HlsMediaSource.Factory setUseSessionKeys(boolean z) {
        this.k = z;
        return this;
    }
}

