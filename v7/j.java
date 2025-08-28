package v7;

import G7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.util.h;

public final class J implements a, b, Runnable {
    public final Runnable b;
    public final L c;
    public volatile boolean d;

    public J(Runnable runnable0, L l0) {
        super();
        this.b = runnable0;
        this.c = l0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d = true;
        this.c.dispose();
    }

    @Override  // G7.a
    public Runnable getWrappedRunnable() {
        return this.b;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d;
    }

    @Override
    public void run() {
        if(!this.d) {
            try {
                this.b.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.c.dispose();
                throw h.wrapOrThrow(throwable0);
            }
        }
    }
}

