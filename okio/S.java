package okio;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.A;

public final class s implements e0 {
    public final u b;
    public long c;
    public boolean d;

    public s(u u0, long v) {
        A.checkNotNullParameter(u0, "fileHandle");
        super();
        this.b = u0;
        this.c = v;
    }

    @Override  // okio.e0
    public void close() {
        if(this.d) {
            return;
        }
        this.d = true;
        u u0 = this.b;
        ReentrantLock reentrantLock0 = u0.getLock();
        reentrantLock0.lock();
        try {
            --u0.d;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        if(u0.d == 0 && u0.c) {
            reentrantLock0.unlock();
            u0.a();
            return;
        }
        reentrantLock0.unlock();
    }

    @Override  // okio.e0
    public void flush() {
        if(this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.b();
    }

    public final boolean getClosed() {
        return this.d;
    }

    public final u getFileHandle() {
        return this.b;
    }

    public final long getPosition() {
        return this.c;
    }

    public final void setClosed(boolean z) {
        this.d = z;
    }

    public final void setPosition(long v) {
        this.c = v;
    }

    @Override  // okio.e0
    public j0 timeout() {
        return j0.NONE;
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        if(this.d) {
            throw new IllegalStateException("closed");
        }
        this.b.h(this.c, l0, v);
        this.c += v;
    }
}

