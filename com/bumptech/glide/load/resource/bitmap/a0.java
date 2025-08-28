package com.bumptech.glide.load.resource.bitmap;

import D2.p;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public final class a0 implements p {
    public final ByteBuffer a;

    public a0() {
        super();
        this.a = ByteBuffer.allocate(4);
    }

    public void update(byte[] arr_b, Integer integer0, MessageDigest messageDigest0) {
        if(integer0 == null) {
            return;
        }
        messageDigest0.update(arr_b);
        ByteBuffer byteBuffer0 = this.a;
        __monitor_enter(byteBuffer0);
        try {
            this.a.position(0);
            messageDigest0.update(this.a.putInt(((int)integer0)).array());
        }
        catch(Throwable throwable0) {
            __monitor_exit(byteBuffer0);
            throw throwable0;
        }
        __monitor_exit(byteBuffer0);
    }

    @Override  // D2.p
    public void update(byte[] arr_b, Object object0, MessageDigest messageDigest0) {
        this.update(arr_b, ((Integer)object0), messageDigest0);
    }
}

