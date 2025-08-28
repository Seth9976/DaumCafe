package J1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class f extends FilterInputStream {
    public final g b;

    public f(g g0, InputStream inputStream0) {
        this.b = g0;
        super(inputStream0);
    }

    @Override
    public int read() {
        g g0 = this.b;
        if(g0.l != -1 && g0.j >= g0.l) {
            throw new IOException();
        }
        int v = super.read();
        ++g0.j;
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        g g0 = this.b;
        if(g0.l != -1 && g0.j >= g0.l) {
            throw new IOException();
        }
        int v2 = super.read(arr_b, v, v1);
        if(v2 > 0) {
            g0.j += v2;
        }
        return v2;
    }

    @Override
    public long skip(long v) {
        g g0 = this.b;
        if(g0.l != -1 && g0.j >= g0.l) {
            throw new IOException();
        }
        long v1 = super.skip(v);
        if(v1 > 0L) {
            g0.j += (int)v1;
        }
        return v1;
    }
}

