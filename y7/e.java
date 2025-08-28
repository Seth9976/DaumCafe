package y7;

import F7.a;
import android.os.Handler;
import io.reactivex.disposables.b;

public final class e implements b, Runnable {
    public final Handler b;
    public final Runnable c;
    public volatile boolean d;

    public e(Handler handler0, Runnable runnable0) {
        super();
        this.b = handler0;
        this.c = runnable0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.b.removeCallbacks(this);
        this.d = true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d;
    }

    @Override
    public void run() {
        try {
            this.c.run();
        }
        catch(Throwable throwable0) {
            a.onError(throwable0);
        }
    }
}

