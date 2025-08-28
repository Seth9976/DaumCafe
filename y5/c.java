package Y5;

import java.io.OutputStream;

public final class c extends OutputStream {
    public long b;

    @Override
    public void write(int v) {
        ++this.b;
    }

    @Override
    public void write(byte[] arr_b) {
        this.b += (long)arr_b.length;
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        if(v < 0 || v > arr_b.length || v1 < 0 || (v + v1 > arr_b.length || v + v1 < 0)) {
            throw new IndexOutOfBoundsException();
        }
        this.b += (long)v1;
    }
}

