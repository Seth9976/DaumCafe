package be;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;

public final class i implements g {
    public final ThreadPoolExecutor a;

    public i(ThreadFactory threadFactory0) {
        A.checkNotNullParameter(threadFactory0, "threadFactory");
        super();
        this.a = new ThreadPoolExecutor(0, 0x7FFFFFFF, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory0);
    }

    @Override  // be.g
    public void beforeTask(k k0) {
        A.checkNotNullParameter(k0, "taskRunner");
    }

    @Override  // be.g
    public void coordinatorNotify(k k0) {
        A.checkNotNullParameter(k0, "taskRunner");
        k0.notify();
    }

    @Override  // be.g
    public void coordinatorWait(k k0, long v) {
        A.checkNotNullParameter(k0, "taskRunner");
        if(v / 1000000L > 0L || v > 0L) {
            k0.wait(v / 1000000L, ((int)(v - 1000000L * (v / 1000000L))));
        }
    }

    @Override  // be.g
    public void execute(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "runnable");
        this.a.execute(runnable0);
    }

    @Override  // be.g
    public long nanoTime() {
        return System.nanoTime();
    }

    public final void shutdown() {
        this.a.shutdown();
    }
}

