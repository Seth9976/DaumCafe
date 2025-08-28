package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public final class g extends a {
    public g() {
        super();
    }

    public g __assign(int v, ByteBuffer byteBuffer0) {
        this.a(v, 4, byteBuffer0);
        return this;
    }

    public int get(int v) {
        return this.d.getInt(v * this.c + this.a);
    }

    public long getAsUnsigned(int v) {
        return ((long)this.get(v)) & 0xFFFFFFFFL;
    }
}

