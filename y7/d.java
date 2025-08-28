package y7;

import F7.a;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.TimeUnit;
import v7.L;

public final class d extends L {
    public final Handler b;
    public final boolean c;
    public volatile boolean d;

    public d(Handler handler0, boolean z) {
        super();
        this.b = handler0;
        this.c = z;
    }

    @Override  // v7.L
    public void dispose() {
        this.d = true;
        this.b.removeCallbacksAndMessages(this);
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return this.d;
    }

    @Override  // v7.L
    @SuppressLint({"NewApi"})
    public b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        if(runnable0 == null) {
            throw new NullPointerException("run == null");
        }
        if(timeUnit0 == null) {
            throw new NullPointerException("unit == null");
        }
        if(this.d) {
            return c.disposed();
        }
        Runnable runnable1 = a.onSchedule(runnable0);
        b b0 = new e(this.b, runnable1);
        Message message0 = Message.obtain(this.b, ((Runnable)b0));
        message0.obj = this;
        if(this.c) {
            message0.setAsynchronous(true);
        }
        long v1 = timeUnit0.toMillis(v);
        this.b.sendMessageDelayed(message0, v1);
        if(this.d) {
            this.b.removeCallbacks(((Runnable)b0));
            return c.disposed();
        }
        return b0;
    }
}

