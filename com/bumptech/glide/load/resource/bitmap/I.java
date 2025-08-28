package com.bumptech.glide.load.resource.bitmap;

import D2.r;
import D2.s;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.engine.X;
import java.nio.ByteBuffer;

public final class i implements s {
    public final d a;

    public i() {
        super();
        this.a = new d();
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((ByteBuffer)object0), v, v1, r0);
    }

    public X decode(ByteBuffer byteBuffer0, int v, int v1, r r0) {
        ImageDecoder.Source imageDecoder$Source0 = ImageDecoder.createSource(byteBuffer0);
        return this.a.decode(imageDecoder$Source0, v, v1, r0);
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((ByteBuffer)object0), r0);
    }

    public boolean handles(ByteBuffer byteBuffer0, r r0) {
        return true;
    }
}

