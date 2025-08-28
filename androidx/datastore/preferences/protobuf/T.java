package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

public final class t extends InputStream {
    public final ByteBuffer b;

    public t(NioByteString byteString$NioByteString0) {
        super();
        this.b = byteString$NioByteString0.buffer.slice();
    }

    @Override
    public int available() {
        return this.b.remaining();
    }

    @Override
    public void mark(int v) {
        this.b.mark();
    }

    @Override
    public boolean markSupported() {
        return true;
    }

    @Override
    public int read() {
        return this.b.hasRemaining() ? this.b.get() & 0xFF : -1;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        ByteBuffer byteBuffer0 = this.b;
        if(!byteBuffer0.hasRemaining()) {
            return -1;
        }
        int v2 = Math.min(v1, byteBuffer0.remaining());
        byteBuffer0.get(arr_b, v, v2);
        return v2;
    }

    @Override
    public void reset() {
        try {
            this.b.reset();
        }
        catch(InvalidMarkException invalidMarkException0) {
            throw new IOException(invalidMarkException0);
        }
    }
}

