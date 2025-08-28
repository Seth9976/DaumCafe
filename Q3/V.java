package Q3;

import android.net.Uri;
import h4.N;
import h4.i;
import h4.k;
import j4.E;
import j4.a;
import java.util.Map;

public final class v implements i {
    public final i a;
    public final int b;
    public final u c;
    public final byte[] d;
    public int e;

    public v(i i0, int v, u u0) {
        super();
        a.checkArgument(v > 0);
        this.a = i0;
        this.b = v;
        this.c = u0;
        this.d = new byte[1];
        this.e = v;
    }

    @Override  // h4.i
    public void addTransferListener(N n0) {
        this.a.addTransferListener(n0);
    }

    @Override  // h4.i
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override  // h4.i
    public Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override  // h4.i
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override  // h4.i
    public long open(k k0) {
        throw new UnsupportedOperationException();
    }

    @Override  // h4.i
    public int read(byte[] arr_b, int v, int v1) {
        i i0 = this.a;
        if(this.e == 0) {
            byte[] arr_b1 = this.d;
            int v2 = 0;
            if(i0.read(arr_b1, 0, 1) != -1) {
                int v3 = (arr_b1[0] & 0xFF) << 4;
                if(v3 != 0) {
                    byte[] arr_b2 = new byte[v3];
                    for(int v4 = v3; v4 > 0; v4 -= v5) {
                        int v5 = i0.read(arr_b2, v2, v4);
                        if(v5 == -1) {
                            return -1;
                        }
                        v2 += v5;
                    }
                    while(v3 > 0 && arr_b2[v3 - 1] == 0) {
                        --v3;
                    }
                    if(v3 > 0) {
                        E e0 = new E(arr_b2, v3);
                        ((T)this.c).onIcyMetadata(e0);
                    }
                }
                this.e = this.b;
                goto label_24;
            }
            return -1;
        }
    label_24:
        int v6 = i0.read(arr_b, v, Math.min(this.e, v1));
        if(v6 != -1) {
            this.e -= v6;
        }
        return v6;
    }
}

