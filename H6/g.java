package H6;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public final class g implements Closeable {
    public final InputStream b;
    public final Charset c;
    public byte[] d;
    public int e;
    public int f;

    public g(InputStream inputStream0, int v, Charset charset0) {
        super();
        if(inputStream0 == null || charset0 == null) {
            throw null;
        }
        if(v < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if(!charset0.equals(h.a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.b = inputStream0;
        this.c = charset0;
        this.d = new byte[v];
    }

    public g(InputStream inputStream0, Charset charset0) {
        this(inputStream0, 0x2000, charset0);
    }

    @Override
    public void close() {
        InputStream inputStream0 = this.b;
        __monitor_enter(inputStream0);
        try {
            if(this.d != null) {
                this.d = null;
                this.b.close();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(inputStream0);
            throw throwable0;
        }
        __monitor_exit(inputStream0);
    }

    public boolean hasUnterminatedLine() {
        return this.f == -1;
    }

    public String readLine() {
        String s;
        int v6;
        int v3;
        f f0;
        int v1;
        InputStream inputStream0 = this.b;
        __monitor_enter(inputStream0);
        try {
            byte[] arr_b = this.d;
            if(arr_b == null) {
                throw new IOException("LineReader is closed");
            }
            if(this.e >= this.f) {
                int v = this.b.read(arr_b, 0, arr_b.length);
                if(v == -1) {
                    throw new EOFException();
                }
                this.e = 0;
                this.f = v;
            }
            v1 = this.e;
            while(true) {
            label_12:
                if(v1 == this.f) {
                    f0 = new f(this, this.f - this.e + 80);
                    do {
                        f0.write(this.d, this.e, this.f - this.e);
                        this.f = -1;
                        int v2 = this.b.read(this.d, 0, this.d.length);
                        if(v2 == -1) {
                            throw new EOFException();
                        }
                        this.e = 0;
                        this.f = v2;
                        v3 = 0;
                    label_22:
                    }
                    while(v3 == this.f);
                    byte[] arr_b1 = this.d;
                    if(arr_b1[v3] != 10) {
                        ++v3;
                        goto label_22;
                    }
                    int v4 = this.e;
                    if(v3 != v4) {
                        f0.write(arr_b1, v4, v3 - v4);
                    }
                    this.e = v3 + 1;
                    break;
                }
                goto label_33;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(inputStream0);
            throw throwable0;
        }
        __monitor_exit(inputStream0);
        return f0.toString();
        try {
        label_33:
            byte[] arr_b2 = this.d;
            if(arr_b2[v1] != 10) {
                ++v1;
                goto label_12;
            }
            int v5 = this.e;
            if(v1 == v5) {
                v6 = v1;
            }
            else {
                v6 = v1 - 1;
                if(arr_b2[v6] != 13) {
                    v6 = v1;
                }
            }
            s = new String(arr_b2, v5, v6 - v5, this.c.name());
            this.e = v1 + 1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(inputStream0);
            throw throwable0;
        }
        __monitor_exit(inputStream0);
        return s;
    }
}

