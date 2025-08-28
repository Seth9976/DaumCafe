package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.N;
import java.io.InputStream;

public final class r implements g {
    public final N a;

    public r(InputStream inputStream0, b b0) {
        super();
        N n0 = new N(inputStream0, b0);
        this.a = n0;
        n0.mark(0x500000);
    }

    @Override  // com.bumptech.glide.load.data.g
    public void cleanup() {
        this.a.release();
    }

    public void fixMarkLimits() {
        this.a.fixMarkLimit();
    }

    public InputStream rewindAndGet() {
        this.a.reset();
        return this.a;
    }

    @Override  // com.bumptech.glide.load.data.g
    public Object rewindAndGet() {
        return this.rewindAndGet();
    }
}

