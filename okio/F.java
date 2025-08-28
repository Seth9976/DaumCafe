package okio;

import java.io.IOException;
import kotlin.jvm.internal.A;

public final class f implements g0 {
    public final g b;
    public final g0 c;

    public f(g g0, g0 g00) {
        super();
        this.b = g0;
        this.c = g00;
    }

    @Override  // okio.g0
    public void close() {
        g g0 = this.b;
        g0.enter();
        try {
            try {
                this.c.close();
            }
            catch(IOException iOException0) {
                if(g0.exit()) {
                    iOException0 = g0.access$newTimeoutException(iOException0);
                }
                throw iOException0;
            }
        }
        catch(Throwable throwable0) {
            g0.exit();
            throw throwable0;
        }
        if(g0.exit()) {
            throw g0.access$newTimeoutException(null);
        }
    }

    @Override  // okio.g0
    public long read(l l0, long v) {
        long v1;
        A.checkNotNullParameter(l0, "sink");
        g g0 = this.b;
        g0.enter();
        try {
            try {
                v1 = this.c.read(l0, v);
            }
            catch(IOException iOException0) {
                if(g0.exit()) {
                    iOException0 = g0.access$newTimeoutException(iOException0);
                }
                throw iOException0;
            }
        }
        catch(Throwable throwable0) {
            g0.exit();
            throw throwable0;
        }
        if(g0.exit()) {
            throw g0.access$newTimeoutException(null);
        }
        return v1;
    }

    public g timeout() {
        return this.b;
    }

    @Override  // okio.g0
    public j0 timeout() {
        return this.timeout();
    }

    @Override
    public String toString() {
        return "AsyncTimeout.source(" + this.c + ')';
    }
}

