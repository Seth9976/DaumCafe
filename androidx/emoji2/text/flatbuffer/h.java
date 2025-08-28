package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public final class h extends a {
    public h() {
        super();
    }

    public h __assign(int v, int v1, ByteBuffer byteBuffer0) {
        this.a(v, v1, byteBuffer0);
        return this;
    }

    public i get(int v) {
        return this.get(new i(), v);
    }

    public i get(i i0, int v) {
        int v1 = v * this.c + this.a;
        return i0.__assign(this.d.getInt(v1) + v1, this.d);
    }
}

