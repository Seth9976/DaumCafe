package v7;

import G7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.schedulers.r;

public final class I implements a, b, Runnable {
    public final Runnable b;
    public final L c;
    public Thread d;

    public I(Runnable runnable0, L l0) {
        super();
        this.b = runnable0;
        this.c = l0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        L l0 = this.c;
        if(this.d == Thread.currentThread() && l0 instanceof r) {
            ((r)l0).shutdown();
            return;
        }
        l0.dispose();
    }

    @Override  // G7.a
    public Runnable getWrappedRunnable() {
        return this.b;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override
    public void run() {
        try {
            this.d = Thread.currentThread();
            this.b.run();
        }
        catch(Throwable throwable0) {
            this.dispose();
            this.d = null;
            throw throwable0;
        }
        this.dispose();
        this.d = null;
    }
}

