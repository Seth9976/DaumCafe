package com.bumptech.glide.load.engine;

import I2.W;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;

public final class c0 implements d {
    public final W b;
    public final d0 c;

    public c0(d0 d00, W w0) {
        super();
        this.c = d00;
        this.b = w0;
    }

    @Override  // com.bumptech.glide.load.data.d
    public void onDataReady(Object object0) {
        W w0 = this.c.g;
        if(w0 != null && w0 == this.b) {
            d0 d00 = this.c;
            W w1 = this.b;
            if(object0 != null && d00.b.p.isDataCacheable(w1.fetcher.getDataSource())) {
                d00.f = object0;
                d00.c.reschedule();
                return;
            }
            DataSource dataSource0 = w1.fetcher.getDataSource();
            d00.c.onDataFetcherReady(w1.sourceKey, object0, w1.fetcher, dataSource0, d00.h);
        }
    }

    @Override  // com.bumptech.glide.load.data.d
    public void onLoadFailed(Exception exception0) {
        W w0 = this.c.g;
        if(w0 != null && w0 == this.b) {
            g g0 = this.c.h;
            DataSource dataSource0 = this.b.fetcher.getDataSource();
            this.c.c.onDataFetcherFailed(g0, exception0, this.b.fetcher, dataSource0);
        }
    }
}

