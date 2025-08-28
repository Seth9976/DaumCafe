package h2;

import coil.request.p;
import java.nio.ByteBuffer;

public final class a implements d {
    public a() {
        super();
    }

    @Override  // h2.d
    public Object map(Object object0, p p0) {
        return this.map(((byte[])object0), p0);
    }

    public ByteBuffer map(byte[] arr_b, p p0) {
        return ByteBuffer.wrap(arr_b);
    }
}

