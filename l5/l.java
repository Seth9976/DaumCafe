package L5;

import java.io.InputStream;

public final class l extends InputStream {
    public int b;
    public int c;
    public final n d;

    public l(n n0, k k0) {
        this.d = n0;
        super();
        this.b = n0.f(k0.a + 4);
        this.c = k0.b;
    }

    @Override
    public int read() {
        if(this.c == 0) {
            return -1;
        }
        this.d.b.seek(((long)this.b));
        int v = this.d.b.read();
        this.b = this.d.f(this.b + 1);
        --this.c;
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        if(arr_b == null) {
            throw new NullPointerException("buffer");
        }
        if((v | v1) < 0 || v1 > arr_b.length - v) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int v2 = this.c;
        if(v2 > 0) {
            if(v1 > v2) {
                v1 = v2;
            }
            this.d.d(this.b, v, v1, arr_b);
            this.b = this.d.f(this.b + v1);
            this.c -= v1;
            return v1;
        }
        return -1;
    }
}

