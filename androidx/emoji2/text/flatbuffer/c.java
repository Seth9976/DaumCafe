package androidx.emoji2.text.flatbuffer;

import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

public final class c extends InputStream {
    public final ByteBuffer b;

    public c(ByteBuffer byteBuffer0) {
        super();
        this.b = byteBuffer0;
    }

    @Override
    public int read() {
        try {
            return this.b.get() & 0xFF;
        }
        catch(BufferUnderflowException unused_ex) {
            return -1;
        }
    }
}

