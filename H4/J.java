package h4;

import j4.a;
import java.io.InputStream;

public final class j extends InputStream {
    public final i b;
    public final k c;
    public final byte[] d;
    public boolean e;
    public boolean f;
    public long g;

    public j(i i0, k k0) {
        super();
        this.e = false;
        this.f = false;
        this.b = i0;
        this.c = k0;
        this.d = new byte[1];
    }

    public long bytesRead() {
        return this.g;
    }

    @Override
    public void close() {
        if(!this.f) {
            this.b.close();
            this.f = true;
        }
    }

    public void open() {
        if(!this.e) {
            this.b.open(this.c);
            this.e = true;
        }
    }

    @Override
    public int read() {
        return this.read(this.d) == -1 ? -1 : this.d[0] & 0xFF;
    }

    @Override
    public int read(byte[] arr_b) {
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        a.checkState(!this.f);
        i i0 = this.b;
        if(!this.e) {
            i0.open(this.c);
            this.e = true;
        }
        int v2 = i0.read(arr_b, v, v1);
        if(v2 == -1) {
            return -1;
        }
        this.g += (long)v2;
        return v2;
    }
}

