package androidx.concurrent.futures;

import com.google.common.util.concurrent.l1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class l implements l1 {
    public final WeakReference b;
    public final k c;

    public l(i i0) {
        super();
        this.c = new k(this);
        this.b = new WeakReference(i0);
    }

    @Override  // com.google.common.util.concurrent.l1
    public void addListener(Runnable runnable0, Executor executor0) {
        this.c.addListener(runnable0, executor0);
    }

    @Override
    public boolean cancel(boolean z) {
        i i0 = (i)this.b.get();
        boolean z1 = this.c.cancel(z);
        if(z1 && i0 != null) {
            i0.a = null;
            i0.b = null;
            i0.c.set(null);
        }
        return z1;
    }

    @Override
    public Object get() {
        return this.c.get();
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        return this.c.get(v, timeUnit0);
    }

    @Override
    public boolean isCancelled() {
        return this.c.isCancelled();
    }

    @Override
    public boolean isDone() {
        return this.c.isDone();
    }

    @Override
    public String toString() {
        return this.c.toString();
    }
}

