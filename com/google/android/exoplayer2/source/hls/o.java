package com.google.android.exoplayer2.source.hls;

import Q3.C;
import Q3.M;
import Q3.b;
import Q3.j;
import Q3.m0;
import V3.d;
import V3.h;
import V3.q;
import android.net.Uri;
import h4.N;
import h4.z;
import j4.a;
import java.util.List;
import r3.D;
import w3.p;

public final class o extends b implements q {
    public static final int METADATA_TYPE_EMSG = 3;
    public static final int METADATA_TYPE_ID3 = 1;
    public final k f;
    public final Uri g;
    public final i h;
    public final j i;
    public final p j;
    public final z k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final d o;
    public final Object p;
    public N q;

    static {
        D.registerModule("goog.exo.hls");
    }

    public o(Uri uri0, i i0, k k0, j j0, p p0, z z0, d d0, boolean z1, int v, boolean z2, Object object0) {
        super();
        this.g = uri0;
        this.h = i0;
        this.f = k0;
        this.i = j0;
        this.j = p0;
        this.k = z0;
        this.o = d0;
        this.l = z1;
        this.m = v;
        this.n = z2;
        this.p = object0;
    }

    @Override  // Q3.b
    public C createPeriod(Q3.D d0, h4.b b0, long v) {
        M m0 = this.c.withParameters(0, d0, 0L);
        return new n(this.f, this.o, this.h, this.q, this.j, this.k, m0, b0, this.i, this.l, this.m, this.n);
    }

    @Override  // Q3.b
    public Object getTag() {
        return this.p;
    }

    @Override  // Q3.b
    public void maybeThrowSourceInfoRefreshError() {
        this.o.maybeThrowPrimaryPlaylistRefreshError();
    }

    @Override  // V3.q
    public void onPrimaryPlaylistRefreshed(V3.j j0) {
        m0 m00;
        long v7;
        long v = j0.hasProgramDateTime ? r3.k.usToMs(j0.startTimeUs) : 0x8000000000000001L;
        long v1 = j0.playlistType == 1 || j0.playlistType == 2 ? v : 0x8000000000000001L;
        long v2 = j0.startOffsetUs;
        d d0 = this.o;
        l l0 = new l(((h)a.checkNotNull(d0.getMasterPlaylist())), j0);
        if(d0.isLive()) {
            long v3 = j0.startTimeUs - d0.getInitialStartTimeUs();
            long v4 = j0.hasEndTag ? v3 + j0.durationUs : 0x8000000000000001L;
            List list0 = j0.segments;
            if(v2 != 0x8000000000000001L) {
                v7 = v2;
            }
            else if(!list0.isEmpty()) {
                int v5 = Math.max(0, list0.size() - 3);
                long v6 = j0.durationUs - j0.targetDurationUs * 2L;
                while(v5 > 0 && ((V3.i)list0.get(v5)).relativeStartTimeUs > v6) {
                    --v5;
                }
                v7 = ((V3.i)list0.get(v5)).relativeStartTimeUs;
            }
            else {
                v7 = 0L;
            }
            m00 = new m0(v1, v, v4, j0.durationUs, v3, v7, true, !j0.hasEndTag, true, l0, this.p);
        }
        else {
            m00 = new m0(v1, v, j0.durationUs, j0.durationUs, 0L, (v2 == 0x8000000000000001L ? 0L : v2), true, false, false, l0, this.p);
        }
        this.c(m00);
    }

    @Override  // Q3.b
    public final void prepareSourceInternal(N n0) {
        this.q = n0;
        this.j.prepare();
        M m0 = this.c.withParameters(0, null, 0L);
        this.o.start(this.g, m0, this);
    }

    @Override  // Q3.b
    public void releasePeriod(C c0) {
        ((n)c0).release();
    }

    @Override  // Q3.b
    public final void releaseSourceInternal() {
        this.o.stop();
        this.j.release();
    }
}

