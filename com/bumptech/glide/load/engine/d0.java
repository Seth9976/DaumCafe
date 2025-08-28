package com.bumptech.glide.load.engine;

import D2.a;
import F2.c;
import I2.W;
import W2.m;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public final class d0 implements i, j {
    public final k b;
    public final r c;
    public volatile int d;
    public volatile f e;
    public volatile Object f;
    public volatile W g;
    public volatile g h;

    public d0(k k0, r r0) {
        super();
        this.b = k0;
        this.c = r0;
    }

    public final boolean a(Object object0) {
        com.bumptech.glide.load.data.g g0;
        long v = m.getLogTime();
        boolean z = false;
        try {
            g0 = this.b.c.getRegistry().getRewinder(object0);
            Object object1 = g0.rewindAndGet();
            a a0 = this.b.c.getRegistry().getSourceEncoder(object1);
            h h0 = new h(a0, object1, this.b.i);
            g g1 = new g(this.g.sourceKey, this.b.n);
            c c0 = this.b.h.getDiskCache();
            c0.put(g1, h0);
            if(Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + g1 + ", data: " + object0 + ", encoder: " + a0 + ", duration: " + m.getElapsedMillis(v));
            }
            if(c0.get(g1) != null) {
                this.h = g1;
                this.e = new f(Collections.singletonList(this.g.sourceKey), this.b, this);
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
    label_14:
        this.g.fetcher.cleanup();
        return true;
        try {
        label_16:
            if(Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.h + ", data: " + object0 + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
        try {
            D2.m m0 = this.g.sourceKey;
            Object object2 = g0.rewindAndGet();
            e e0 = this.g.fetcher;
            DataSource dataSource0 = this.g.fetcher.getDataSource();
            this.c.onDataFetcherReady(m0, object2, e0, dataSource0, this.g.sourceKey);
            return false;
        }
        catch(Throwable throwable0) {
            z = true;
        }
    label_29:
        if(!z) {
            this.g.fetcher.cleanup();
        }
        throw throwable0;
    }

    @Override  // com.bumptech.glide.load.engine.j
    public void cancel() {
        W w0 = this.g;
        if(w0 != null) {
            w0.fetcher.cancel();
        }
    }

    @Override  // com.bumptech.glide.load.engine.i
    public void onDataFetcherFailed(D2.m m0, Exception exception0, e e0, DataSource dataSource0) {
        DataSource dataSource1 = this.g.fetcher.getDataSource();
        this.c.onDataFetcherFailed(m0, exception0, e0, dataSource1);
    }

    @Override  // com.bumptech.glide.load.engine.i
    public void onDataFetcherReady(D2.m m0, Object object0, e e0, DataSource dataSource0, D2.m m1) {
        DataSource dataSource1 = this.g.fetcher.getDataSource();
        this.c.onDataFetcherReady(m0, object0, e0, dataSource1, m0);
    }

    @Override  // com.bumptech.glide.load.engine.i
    public void reschedule() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.bumptech.glide.load.engine.j
    public boolean startNext() {
        if(this.f != null) {
            try {
                Object object0 = this.f;
                this.f = null;
                if(!this.a(object0)) {
                    return true;
                }
            }
            catch(IOException iOException0) {
                if(Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", iOException0);
                }
            }
        }
        if(this.e != null && this.e.startNext()) {
            return true;
        }
        this.e = null;
        this.g = null;
        boolean z = false;
        while(!z && this.d < this.b.b().size()) {
            ArrayList arrayList0 = this.b.b();
            int v = this.d;
            this.d = v + 1;
            this.g = (W)arrayList0.get(v);
            if(this.g == null) {
            }
            else if(this.b.p.isDataCacheable(this.g.fetcher.getDataSource())) {
                this.g.fetcher.loadData(this.b.o, new c0(this, this.g));
                z = true;
            }
            else {
                Class class0 = this.g.fetcher.getDataClass();
                if(this.b.c.getRegistry().getLoadPath(class0, this.b.g, this.b.k) != null) {
                    this.g.fetcher.loadData(this.b.o, new c0(this, this.g));
                    z = true;
                }
            }
        }
        return z;
    }
}

