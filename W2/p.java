package W2;

import java.io.FilterInputStream;
import java.io.InputStream;

public final class p extends FilterInputStream {
    public int b;

    public p(InputStream inputStream0) {
        super(inputStream0);
        this.b = 0x80000000;
    }

    public final long a(long v) {
        int v1 = this.b;
        if(v1 == 0) {
            return -1L;
        }
        return v1 == 0x80000000 || v <= ((long)v1) ? v : ((long)v1);
    }

    @Override
    public int available() {
        return this.b == 0x80000000 ? super.available() : Math.min(this.b, super.available());
    }

    public final void b(long v) {
        int v1 = this.b;
        if(v1 != 0x80000000 && v != -1L) {
            this.b = (int)(((long)v1) - v);
        }
    }

    @Override
    public void mark(int v) {
        __monitor_enter(this);
        try {
            super.mark(v);
            this.b = v;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public int read() {
        if(this.a(1L) == -1L) {
            return -1;
        }
        int v = super.read();
        this.b(1L);
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        int v2 = (int)this.a(((long)v1));
        if(v2 == -1) {
            return -1;
        }
        int v3 = super.read(arr_b, v, v2);
        this.b(((long)v3));
        return v3;
    }

    @Override
    public void reset() {
        __monitor_enter(this);
        try {
            super.reset();
            this.b = 0x80000000;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public long skip(long v) {
        long v1 = this.a(v);
        if(v1 == -1L) {
            return 0L;
        }
        long v2 = super.skip(v1);
        this.b(v2);
        return v2;
    }
}

