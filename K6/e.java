package k6;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class e extends FilterInputStream {
    public long b;
    public long c;

    public e(InputStream inputStream0, long v) {
        super(inputStream0);
        this.c = -1L;
        this.b = v;
    }

    @Override
    public int available() {
        return (int)Math.min(this.in.available(), this.b);
    }

    @Override
    public void mark(int v) {
        __monitor_enter(this);
        try {
            this.in.mark(v);
            this.c = this.b;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public int read() {
        if(Long.compare(this.b, 0L) == 0) {
            return -1;
        }
        int v = this.in.read();
        if(v != -1) {
            --this.b;
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        long v2 = this.b;
        if(Long.compare(v2, 0L) == 0) {
            return -1;
        }
        int v3 = this.in.read(arr_b, v, ((int)Math.min(v1, v2)));
        if(v3 != -1) {
            this.b -= (long)v3;
        }
        return v3;
    }

    @Override
    public void reset() {
        __monitor_enter(this);
        try {
            if(!this.in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if(this.c == -1L) {
                throw new IOException("Mark not set");
            }
            this.in.reset();
            this.b = this.c;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public long skip(long v) {
        long v1 = this.in.skip(Math.min(v, this.b));
        this.b -= v1;
        return v1;
    }
}

