package com.bumptech.glide.load.resource.bitmap;

import D2.r;
import D2.s;
import com.bumptech.glide.load.engine.X;
import java.nio.ByteBuffer;

public final class h implements s {
    public final z a;

    public h(z z0) {
        super();
        this.a = z0;
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((ByteBuffer)object0), v, v1, r0);
    }

    public X decode(ByteBuffer byteBuffer0, int v, int v1, r r0) {
        return this.a.decode(byteBuffer0, v, v1, r0);
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((ByteBuffer)object0), r0);
    }

    public boolean handles(ByteBuffer byteBuffer0, r r0) {
        return true;
    }
}

