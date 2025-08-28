package coil.decode;

import java.io.InputStream;

public final class m extends InputStream {
    public final InputStream b;
    public int c;

    public m(InputStream inputStream0) {
        super();
        this.b = inputStream0;
        this.c = 0x40000000;
    }

    @Override
    public int available() {
        return this.c;
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override
    public int read() {
        int v = this.b.read();
        if(v == -1) {
            this.c = 0;
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b) {
        int v = this.b.read(arr_b);
        if(v == -1) {
            this.c = 0;
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        int v2 = this.b.read(arr_b, v, v1);
        if(v2 == -1) {
            this.c = 0;
        }
        return v2;
    }

    @Override
    public long skip(long v) {
        return this.b.skip(v);
    }
}

