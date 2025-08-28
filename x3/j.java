package x3;

import h4.i;
import j4.Y;
import j4.a;
import java.io.EOFException;
import java.util.Arrays;

public final class j implements n {
    public final byte[] a;
    public final i b;
    public final long c;
    public long d;
    public byte[] e;
    public int f;
    public int g;

    public j(i i0, long v, long v1) {
        super();
        this.b = i0;
        this.d = v;
        this.c = v1;
        this.e = new byte[0x10000];
        this.a = new byte[0x1000];
    }

    public final void a(int v) {
        int v1 = this.f + v;
        byte[] arr_b = this.e;
        if(v1 > arr_b.length) {
            this.e = Arrays.copyOf(this.e, Y.constrainValue(arr_b.length * 2, v1 + 0x10000, v1 + 0x80000));
        }
    }

    @Override  // x3.n
    public void advancePeekPosition(int v) {
        this.advancePeekPosition(v, false);
    }

    @Override  // x3.n
    public boolean advancePeekPosition(int v, boolean z) {
        this.a(v);
        int v1 = this.g - this.f;
        while(v1 < v) {
            v1 = this.b(this.e, this.f, v, v1, z);
            if(v1 == -1) {
                return false;
            }
            this.g = this.f + v1;
        }
        this.f += v;
        return true;
    }

    public final int b(byte[] arr_b, int v, int v1, int v2, boolean z) {
        if(Thread.interrupted()) {
            throw new InterruptedException();
        }
        int v3 = this.b.read(arr_b, v + v2, v1 - v2);
        if(v3 == -1) {
            if(v2 != 0 || !z) {
                throw new EOFException();
            }
            return -1;
        }
        return v2 + v3;
    }

    public final void c(int v) {
        int v1 = this.g - v;
        this.g = v1;
        this.f = 0;
        byte[] arr_b = this.e;
        byte[] arr_b1 = v1 >= arr_b.length - 0x80000 ? arr_b : new byte[v1 + 0x10000];
        System.arraycopy(arr_b, v, arr_b1, 0, v1);
        this.e = arr_b1;
    }

    @Override  // x3.n
    public long getLength() {
        return this.c;
    }

    @Override  // x3.n
    public long getPeekPosition() {
        return this.d + ((long)this.f);
    }

    @Override  // x3.n
    public long getPosition() {
        return this.d;
    }

    @Override  // x3.n
    public int peek(byte[] arr_b, int v, int v1) {
        int v4;
        this.a(v1);
        int v2 = this.f;
        int v3 = this.g - v2;
        if(v3 == 0) {
            v4 = this.b(this.e, v2, v1, 0, true);
            if(v4 == -1) {
                return -1;
            }
            this.g += v4;
        }
        else {
            v4 = Math.min(v1, v3);
        }
        System.arraycopy(this.e, this.f, arr_b, v, v4);
        this.f += v4;
        return v4;
    }

    @Override  // x3.n
    public void peekFully(byte[] arr_b, int v, int v1) {
        this.peekFully(arr_b, v, v1, false);
    }

    @Override  // x3.n
    public boolean peekFully(byte[] arr_b, int v, int v1, boolean z) {
        if(!this.advancePeekPosition(v1, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - v1, arr_b, v, v1);
        return true;
    }

    @Override  // x3.n
    public int read(byte[] arr_b, int v, int v1) {
        int v2 = this.g;
        int v3 = 0;
        if(v2 != 0) {
            int v4 = Math.min(v2, v1);
            System.arraycopy(this.e, 0, arr_b, v, v4);
            this.c(v4);
            v3 = v4;
        }
        if(v3 == 0) {
            v3 = this.b(arr_b, v, v1, 0, true);
        }
        if(v3 != -1) {
            this.d += (long)v3;
        }
        return v3;
    }

    @Override  // x3.n
    public void readFully(byte[] arr_b, int v, int v1) {
        this.readFully(arr_b, v, v1, false);
    }

    @Override  // x3.n
    public boolean readFully(byte[] arr_b, int v, int v1, boolean z) {
        int v3;
        int v2 = this.g;
        if(v2 == 0) {
            v3 = 0;
        }
        else {
            v3 = Math.min(v2, v1);
            System.arraycopy(this.e, 0, arr_b, v, v3);
            this.c(v3);
        }
        int v4;
        for(v4 = v3; v4 < v1 && v4 != -1; v4 = this.b(arr_b, v, v1, v4, z)) {
        }
        if(v4 != -1) {
            this.d += (long)v4;
        }
        return v4 != -1;
    }

    @Override  // x3.n
    public void resetPeekPosition() {
        this.f = 0;
    }

    @Override  // x3.n
    public void setRetryPosition(long v, Throwable throwable0) {
        a.checkArgument(v >= 0L);
        this.d = v;
        throw throwable0;
    }

    @Override  // x3.n
    public int skip(int v) {
        int v1 = Math.min(this.g, v);
        this.c(v1);
        if(v1 == 0) {
            v1 = this.b(this.a, 0, Math.min(v, this.a.length), 0, true);
        }
        if(v1 != -1) {
            this.d += (long)v1;
        }
        return v1;
    }

    @Override  // x3.n
    public void skipFully(int v) {
        this.skipFully(v, false);
    }

    @Override  // x3.n
    public boolean skipFully(int v, boolean z) {
        int v1 = Math.min(this.g, v);
        this.c(v1);
        int v2;
        for(v2 = v1; v2 < v && v2 != -1; v2 = this.b(this.a, -v2, Math.min(v, this.a.length + v2), v2, z)) {
        }
        if(v2 != -1) {
            this.d += (long)v2;
        }
        return v2 != -1;
    }
}

