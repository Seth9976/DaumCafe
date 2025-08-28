package okio;

import java.io.InputStream;
import kotlin.jvm.internal.A;

public final class j extends InputStream {
    public final l b;

    public j(l l0) {
        this.b = l0;
        super();
    }

    @Override
    public int available() {
        return (int)Math.min(this.b.size(), 0x7FFFFFFFL);
    }

    @Override
    public void close() {
    }

    @Override
    public int read() {
        return this.b.size() <= 0L ? -1 : this.b.readByte() & 0xFF;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "sink");
        return this.b.read(arr_b, v, v1);
    }

    @Override
    public String toString() {
        return this.b + ".inputStream()";
    }
}

