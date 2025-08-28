package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.A;
import okio.e0;
import okio.l;
import okio.y;

public final class c extends y {
    public final long b;
    public boolean c;
    public long d;
    public boolean e;
    public final e f;

    public c(e e0, e0 e00, long v) {
        A.checkNotNullParameter(e00, "delegate");
        this.f = e0;
        super(e00);
        this.b = v;
    }

    public final IOException a(IOException iOException0) {
        if(this.c) {
            return iOException0;
        }
        this.c = true;
        return this.f.bodyComplete(this.d, false, true, iOException0);
    }

    @Override  // okio.y
    public void close() {
        if(this.e) {
            return;
        }
        this.e = true;
        if(this.b != -1L && this.d != this.b) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            this.a(null);
        }
        catch(IOException iOException0) {
            throw this.a(iOException0);
        }
    }

    @Override  // okio.y
    public void flush() {
        try {
            super.flush();
        }
        catch(IOException iOException0) {
            throw this.a(iOException0);
        }
    }

    @Override  // okio.y
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        if(!this.e) {
            long v1 = this.b;
            if(v1 != -1L && this.d + v > v1) {
                throw new ProtocolException("expected " + v1 + " bytes but received " + (this.d + v));
            }
            try {
                super.write(l0, v);
                this.d += v;
                return;
            }
            catch(IOException iOException0) {
                throw this.a(iOException0);
            }
        }
        throw new IllegalStateException("closed");
    }
}

