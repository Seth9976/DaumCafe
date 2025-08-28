package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class l {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;
    public final m e;

    public l() {
        super();
        this.e = m.getDefault();
    }

    public void __reset() {
        this.b(0, null);
    }

    public final int a(int v) {
        return v >= this.d ? 0 : this.b.getShort(this.c + v);
    }

    public final void b(int v, ByteBuffer byteBuffer0) {
        this.b = byteBuffer0;
        if(byteBuffer0 != null) {
            this.a = v;
            int v1 = v - byteBuffer0.getInt(v);
            this.c = v1;
            this.d = this.b.getShort(v1);
            return;
        }
        this.a = 0;
        this.c = 0;
        this.d = 0;
    }

    public final int c(int v) {
        int v1 = v + this.a;
        return this.b.getInt(v1) + v1 + 4;
    }

    public final ByteBuffer d(int v, int v1) {
        int v2 = this.a(v);
        if(v2 == 0) {
            return null;
        }
        ByteBuffer byteBuffer0 = this.b.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int v3 = this.c(v2);
        byteBuffer0.position(v3);
        byteBuffer0.limit(this.e(v2) * v1 + v3);
        return byteBuffer0;
    }

    public final int e(int v) {
        int v1 = v + this.a;
        int v2 = this.b.getInt(v1);
        return this.b.getInt(v2 + v1);
    }

    public ByteBuffer getByteBuffer() {
        return this.b;
    }
}

