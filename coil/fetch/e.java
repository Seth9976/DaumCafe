package coil.fetch;

import coil.i;
import coil.request.p;
import java.nio.ByteBuffer;

public final class e implements m {
    public e() {
        super();
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, i i0) {
        return this.create(((ByteBuffer)object0), p0, i0);
    }

    public n create(ByteBuffer byteBuffer0, p p0, i i0) {
        return new f(byteBuffer0, p0);
    }
}

