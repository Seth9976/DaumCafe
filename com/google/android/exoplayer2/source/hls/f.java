package com.google.android.exoplayer2.source.hls;

import S3.b;
import V3.i;
import V3.j;
import h4.k;
import j4.T;

public final class f extends b {
    public final j d;
    public final long e;

    public f(j j0, long v, int v1) {
        super(((long)v1), ((long)(j0.segments.size() - 1)));
        this.d = j0;
        this.e = v;
    }

    @Override  // S3.b
    public long getChunkEndTimeUs() {
        this.a();
        i i0 = (i)this.d.segments.get(((int)this.c));
        return this.e + i0.relativeStartTimeUs + i0.durationUs;
    }

    @Override  // S3.b
    public long getChunkStartTimeUs() {
        this.a();
        i i0 = (i)this.d.segments.get(((int)this.c));
        return this.e + i0.relativeStartTimeUs;
    }

    @Override  // S3.b
    public k getDataSpec() {
        this.a();
        i i0 = (i)this.d.segments.get(((int)this.c));
        return new k(T.resolveToUri(this.d.baseUri, i0.url), i0.byterangeOffset, i0.byterangeLength, null);
    }
}

