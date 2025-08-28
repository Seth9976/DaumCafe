package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class e extends d {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();
    }

    public e() {
        super();
    }

    @Override  // androidx.emoji2.text.flatbuffer.d
    public ByteBuffer newByteBuffer(int v) {
        return ByteBuffer.allocate(v).order(ByteOrder.LITTLE_ENDIAN);
    }
}

