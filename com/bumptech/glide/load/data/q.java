package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.InputStream;

public final class q implements f {
    public final b a;

    public q(b b0) {
        super();
        this.a = b0;
    }

    public g build(InputStream inputStream0) {
        return new r(inputStream0, this.a);
    }

    @Override  // com.bumptech.glide.load.data.f
    public g build(Object object0) {
        return this.build(((InputStream)object0));
    }

    @Override  // com.bumptech.glide.load.data.f
    public Class getDataClass() {
        return InputStream.class;
    }
}

