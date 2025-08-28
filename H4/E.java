package h4;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Map;

public abstract class e implements i {
    public final boolean a;
    public final ArrayList b;
    public int c;
    public k d;

    public e(boolean z) {
        super();
        this.a = z;
        this.b = new ArrayList(1);
    }

    public final void a(int v) {
        k k0 = this.d;
        for(int v1 = 0; v1 < this.c; ++v1) {
            ((p)(((N)this.b.get(v1)))).onBytesTransferred(this, k0, this.a, v);
        }
    }

    @Override  // h4.i
    public final void addTransferListener(N n0) {
        ArrayList arrayList0 = this.b;
        if(!arrayList0.contains(n0)) {
            arrayList0.add(n0);
            ++this.c;
        }
    }

    public final void b() {
        k k0 = this.d;
        for(int v = 0; v < this.c; ++v) {
            ((p)(((N)this.b.get(v)))).onTransferEnd(this, k0, this.a);
        }
        this.d = null;
    }

    public final void c(k k0) {
        for(int v = 0; v < this.c; ++v) {
            ((p)(((N)this.b.get(v)))).onTransferInitializing(this, k0, this.a);
        }
    }

    @Override  // h4.i
    public abstract void close();

    public final void d(k k0) {
        this.d = k0;
        for(int v = 0; v < this.c; ++v) {
            ((p)(((N)this.b.get(v)))).onTransferStart(this, k0, this.a);
        }
    }

    @Override  // h4.i
    public Map getResponseHeaders() {
        return i.super.getResponseHeaders();
    }

    @Override  // h4.i
    public abstract Uri getUri();

    @Override  // h4.i
    public abstract long open(k arg1);

    @Override  // h4.i
    public abstract int read(byte[] arg1, int arg2, int arg3);
}

