package com.bumptech.glide.load.engine;

import D2.m;
import I2.W;
import I2.X;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import java.io.File;
import java.util.List;

public final class f implements d, j {
    public final List b;
    public final k c;
    public final i d;
    public int e;
    public m f;
    public List g;
    public int h;
    public volatile W i;
    public File j;

    public f(List list0, k k0, i i0) {
        super();
        this.e = -1;
        this.b = list0;
        this.c = k0;
        this.d = i0;
    }

    @Override  // com.bumptech.glide.load.engine.j
    public void cancel() {
        W w0 = this.i;
        if(w0 != null) {
            w0.fetcher.cancel();
        }
    }

    @Override  // com.bumptech.glide.load.data.d
    public void onDataReady(Object object0) {
        this.d.onDataFetcherReady(this.f, object0, this.i.fetcher, DataSource.DATA_DISK_CACHE, this.f);
    }

    @Override  // com.bumptech.glide.load.data.d
    public void onLoadFailed(Exception exception0) {
        this.d.onDataFetcherFailed(this.f, exception0, this.i.fetcher, DataSource.DATA_DISK_CACHE);
    }

    @Override  // com.bumptech.glide.load.engine.j
    public boolean startNext() {
        while(true) {
            if(this.g != null && this.h < this.g.size()) {
                this.i = null;
                boolean z = false;
                while(!z && this.h < this.g.size()) {
                    int v = this.h;
                    this.h = v + 1;
                    this.i = ((X)this.g.get(v)).buildLoadData(this.j, this.c.e, this.c.f, this.c.i);
                    if(this.i != null) {
                        Class class0 = this.i.fetcher.getDataClass();
                        if(this.c.c.getRegistry().getLoadPath(class0, this.c.g, this.c.k) != null) {
                            this.i.fetcher.loadData(this.c.o, this);
                            z = true;
                        }
                    }
                }
                return z;
            }
            int v1 = this.e + 1;
            this.e = v1;
            if(v1 >= this.b.size()) {
                return false;
            }
            m m0 = (m)this.b.get(this.e);
            g g0 = new g(m0, this.c.n);
            File file0 = this.c.h.getDiskCache().get(g0);
            this.j = file0;
            if(file0 != null) {
                this.f = m0;
                this.g = this.c.c.getRegistry().getModelLoaders(file0);
                this.h = 0;
            }
        }
    }
}

