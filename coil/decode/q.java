package coil.decode;

import java.io.Closeable;
import okio.N;
import okio.V;
import okio.n;
import okio.x;

public final class q extends y {
    public final V b;
    public final x c;
    public final String d;
    public final Closeable e;
    public final coil.decode.x f;
    public boolean g;
    public n h;

    public q(V v0, x x0, String s, Closeable closeable0, coil.decode.x x1) {
        super(null);
        this.b = v0;
        this.c = x0;
        this.d = s;
        this.e = closeable0;
        this.f = x1;
    }

    @Override
    public void close() {
        __monitor_enter(this);
        try {
            this.g = true;
            n n0 = this.h;
            if(n0 != null) {
                coil.util.q.closeQuietly(n0);
            }
            Closeable closeable0 = this.e;
            if(closeable0 != null) {
                coil.util.q.closeQuietly(closeable0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // coil.decode.y
    public V file() {
        __monitor_enter(this);
        try {
            if(this.g) {
                throw new IllegalStateException("closed");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.b;
    }

    @Override  // coil.decode.y
    public V fileOrNull() {
        return this.file();
    }

    public final String getDiskCacheKey$coil_base_release() {
        return this.d;
    }

    public final V getFile$coil_base_release() {
        return this.b;
    }

    @Override  // coil.decode.y
    public x getFileSystem() {
        return this.c;
    }

    @Override  // coil.decode.y
    public coil.decode.x getMetadata() {
        return this.f;
    }

    @Override  // coil.decode.y
    public n source() {
        n n1;
        n n0;
        __monitor_enter(this);
        try {
            if(this.g) {
                throw new IllegalStateException("closed");
            }
            n0 = this.h;
            if(n0 == null) {
                n1 = N.buffer(this.getFileSystem().source(this.b));
                this.h = n1;
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return n1;
    label_13:
        __monitor_exit(this);
        return n0;
    }

    @Override  // coil.decode.y
    public n sourceOrNull() {
        __monitor_enter(this);
        try {
            if(this.g) {
                throw new IllegalStateException("closed");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.h;
    }
}

