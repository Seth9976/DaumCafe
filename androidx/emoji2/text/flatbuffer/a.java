package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public class a {
    public int a;
    public int b;
    public int c;
    public ByteBuffer d;

    public a() {
        super();
    }

    public final void a(int v, int v1, ByteBuffer byteBuffer0) {
        this.d = byteBuffer0;
        if(byteBuffer0 != null) {
            this.a = v;
            this.b = byteBuffer0.getInt(v - 4);
            this.c = v1;
            return;
        }
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }

    public int length() {
        return this.b;
    }

    public void reset() {
        this.a(0, 0, null);
    }
}

