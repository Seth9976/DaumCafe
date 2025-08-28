package com.google.android.exoplayer2.source.hls;

import h4.h;

public final class b implements i {
    public final h a;

    public b(h h0) {
        super();
        this.a = h0;
    }

    @Override  // com.google.android.exoplayer2.source.hls.i
    public h4.i createDataSource(int v) {
        return this.a.createDataSource();
    }
}

