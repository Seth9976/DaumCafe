package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.A;

public final class X extends OutputStream {
    public final Y b;

    public X(Y y0) {
        this.b = y0;
        super();
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override
    public void flush() {
        Y y0 = this.b;
        if(!y0.closed) {
            y0.flush();
        }
    }

    @Override
    public String toString() {
        return this.b + ".outputStream()";
    }

    @Override
    public void write(int v) {
        Y y0 = this.b;
        if(y0.closed) {
            throw new IOException("closed");
        }
        y0.bufferField.writeByte(((int)(((byte)v))));
        y0.emitCompleteSegments();
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "data");
        Y y0 = this.b;
        if(y0.closed) {
            throw new IOException("closed");
        }
        y0.bufferField.write(arr_b, v, v1);
        y0.emitCompleteSegments();
    }
}

