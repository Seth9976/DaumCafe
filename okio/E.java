package okio;

import java.io.IOException;
import kotlin.jvm.internal.A;

public final class e implements e0 {
    public final g b;
    public final e0 c;

    public e(g g0, e0 e00) {
        super();
        this.b = g0;
        this.c = e00;
    }

    @Override  // okio.e0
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

    @Override  // okio.e0
    public void flush() {
        g g0 = this.b;
        g0.enter();
        try {
            try {
                this.c.flush();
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

    public g timeout() {
        return this.b;
    }

    @Override  // okio.e0
    public j0 timeout() {
        return this.timeout();
    }

    @Override
    public String toString() {
        return "AsyncTimeout.sink(" + this.c + ')';
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        b.checkOffsetAndCount(l0.size(), 0L, v);
        while(true) {
            long v1 = 0L;
            if(v <= 0L) {
                break;
            }
            c0 c00 = l0.head;
            A.checkNotNull(c00);
            while(v1 < 0x10000L) {
                v1 += (long)(c00.limit - c00.pos);
                if(v1 >= v) {
                    v1 = v;
                    break;
                }
                c00 = c00.next;
                A.checkNotNull(c00);
            }
            g g0 = this.b;
            g0.enter();
            try {
                try {
                    this.c.write(l0, v1);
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
            v -= v1;
        }
    }
}

