package okio;

import java.io.OutputStream;
import kotlin.jvm.internal.A;

public final class k extends OutputStream {
    public final l b;

    public k(l l0) {
        this.b = l0;
        super();
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    @Override
    public String toString() {
        return this.b + ".outputStream()";
    }

    @Override
    public void write(int v) {
        this.b.writeByte(v);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "data");
        this.b.write(arr_b, v, v1);
    }
}

