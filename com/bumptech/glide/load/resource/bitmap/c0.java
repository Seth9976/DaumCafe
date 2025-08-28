package com.bumptech.glide.load.resource.bitmap;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

public final class c0 extends MediaDataSource {
    public final ByteBuffer b;

    public c0(ByteBuffer byteBuffer0) {
        this.b = byteBuffer0;
        super();
    }

    @Override
    public void close() {
    }

    @Override  // android.media.MediaDataSource
    public long getSize() {
        return (long)this.b.limit();
    }

    @Override  // android.media.MediaDataSource
    public int readAt(long v, byte[] arr_b, int v1, int v2) {
        ByteBuffer byteBuffer0 = this.b;
        if(v >= ((long)byteBuffer0.limit())) {
            return -1;
        }
        byteBuffer0.position(((int)v));
        int v3 = Math.min(v2, byteBuffer0.remaining());
        byteBuffer0.get(arr_b, v1, v3);
        return v3;
    }
}

