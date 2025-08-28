package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.A;

public final class Z extends InputStream {
    public final a0 b;

    public Z(a0 a00) {
        this.b = a00;
        super();
    }

    @Override
    public int available() {
        a0 a00 = this.b;
        if(a00.closed) {
            throw new IOException("closed");
        }
        return (int)Math.min(a00.bufferField.size(), 0x7FFFFFFFL);
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override
    public int read() {
        a0 a00 = this.b;
        if(a00.closed) {
            throw new IOException("closed");
        }
        return a00.bufferField.size() != 0L || a00.source.read(a00.bufferField, 0x2000L) != -1L ? a00.bufferField.readByte() & 0xFF : -1;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "data");
        a0 a00 = this.b;
        if(a00.closed) {
            throw new IOException("closed");
        }
        b.checkOffsetAndCount(arr_b.length, v, v1);
        return a00.bufferField.size() != 0L || a00.source.read(a00.bufferField, 0x2000L) != -1L ? a00.bufferField.read(arr_b, v, v1) : -1;
    }

    @Override
    public String toString() {
        return this.b + ".inputStream()";
    }
}

