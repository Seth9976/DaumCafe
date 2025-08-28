package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.A;
import okio.g0;
import okio.l;
import okio.z;

public final class d extends z {
    public final long c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final e h;

    public d(e e0, g0 g00, long v) {
        A.checkNotNullParameter(g00, "delegate");
        this.h = e0;
        super(g00);
        this.c = v;
        this.e = true;
        if(v == 0L) {
            this.complete(null);
        }
    }

    @Override  // okio.z
    public void close() {
        if(this.g) {
            return;
        }
        try {
            this.g = true;
            super.close();
            this.complete(null);
        }
        catch(IOException iOException0) {
            throw this.complete(iOException0);
        }
    }

    public final IOException complete(IOException iOException0) {
        if(this.f) {
            return iOException0;
        }
        this.f = true;
        if(iOException0 == null && this.e) {
            this.e = false;
            this.h.getEventListener$okhttp().responseBodyStart(this.h.getCall$okhttp());
        }
        return this.h.bodyComplete(this.d, true, false, iOException0);
    }

    @Override  // okio.z
    public long read(l l0, long v) {
        e e0 = this.h;
        A.checkNotNullParameter(l0, "sink");
        if(this.g) {
            throw new IllegalStateException("closed");
        }
        try {
            long v1 = this.delegate().read(l0, v);
            if(this.e) {
                this.e = false;
                e0.getEventListener$okhttp().responseBodyStart(e0.getCall$okhttp());
            }
            if(Long.compare(v1, -1L) == 0) {
                this.complete(null);
                return -1L;
            }
            long v2 = this.d + v1;
            long v3 = this.c;
            if(v3 != -1L && v2 > v3) {
                throw new ProtocolException("expected " + v3 + " bytes but received " + v2);
            }
            this.d = v2;
            if(v2 == v3) {
                this.complete(null);
            }
            return v1;
        }
        catch(IOException iOException0) {
        }
        throw this.complete(iOException0);
    }
}

