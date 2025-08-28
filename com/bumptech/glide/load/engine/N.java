package com.bumptech.glide.load.engine;

import D2.m;
import D2.t;
import D2.u;
import I2.W;
import com.bumptech.glide.Registry.NoResultEncoderAvailableException;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import java.util.ArrayList;

public final class n implements s {
    public final DataSource a;
    public final r b;

    public n(r r0, DataSource dataSource0) {
        super();
        this.b = r0;
        this.a = dataSource0;
    }

    @Override  // com.bumptech.glide.load.engine.s
    public X onResourceDecoded(X x0) {
        g g0;
        EncodeStrategy encodeStrategy0;
        X x1;
        u u1;
        r r0 = this.b;
        r0.getClass();
        Class class0 = x0.get().getClass();
        DataSource dataSource0 = this.a;
        k k0 = r0.b;
        t t0 = null;
        if(dataSource0 == DataSource.RESOURCE_DISK_CACHE) {
            x1 = x0;
            u1 = null;
        }
        else {
            u u0 = k0.c(class0);
            u1 = u0;
            x1 = u0.transform(r0.i, x0, r0.m, r0.n);
        }
        if(!x0.equals(x1)) {
            x0.recycle();
        }
        if(k0.c.getRegistry().isResourceEncoderAvailable(x1)) {
            t0 = k0.c.getRegistry().getResultEncoder(x1);
            encodeStrategy0 = t0.getEncodeStrategy(r0.p);
        }
        else {
            encodeStrategy0 = EncodeStrategy.NONE;
        }
        m m0 = r0.y;
        ArrayList arrayList0 = k0.b();
        int v = arrayList0.size();
        for(int v1 = 0; true; ++v1) {
            int v2 = 0;
            if(v1 >= v) {
                break;
            }
            if(((W)arrayList0.get(v1)).sourceKey.equals(m0)) {
                v2 = 1;
                break;
            }
        }
        if(r0.o.isResourceCacheable(((boolean)(v2 ^ 1)), dataSource0, encodeStrategy0)) {
            if(t0 == null) {
                throw new Registry.NoResultEncoderAvailableException(x1.get().getClass());
            }
            switch(l.c[encodeStrategy0.ordinal()]) {
                case 1: {
                    g0 = new g(r0.y, r0.j);
                    break;
                }
                case 2: {
                    g0 = new Z(k0.c.getArrayPool(), r0.y, r0.j, r0.m, r0.n, u1, class0, r0.p);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy0);
                }
            }
            com.bumptech.glide.load.engine.W w0 = (com.bumptech.glide.load.engine.W)W2.r.checkNotNull(((com.bumptech.glide.load.engine.W)com.bumptech.glide.load.engine.W.f.acquire()));
            w0.e = false;
            w0.d = true;
            w0.c = x1;
            r0.g.a = g0;
            r0.g.b = t0;
            r0.g.c = w0;
            return w0;
        }
        return x1;
    }
}

