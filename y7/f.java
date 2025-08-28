package y7;

import F7.a;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import v7.L;
import v7.M;

public final class f extends M {
    public final Handler d;
    public final boolean e;

    public f(Handler handler0, boolean z) {
        super();
        this.d = handler0;
        this.e = z;
    }

    @Override  // v7.M
    public L createWorker() {
        return new d(this.d, this.e);
    }

    @Override  // v7.M
    @SuppressLint({"NewApi"})
    public b scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
        if(runnable0 == null) {
            throw new NullPointerException("run == null");
        }
        if(timeUnit0 == null) {
            throw new NullPointerException("unit == null");
        }
        Runnable runnable1 = a.onSchedule(runnable0);
        Handler handler0 = this.d;
        b b0 = new e(handler0, runnable1);
        Message message0 = Message.obtain(handler0, ((Runnable)b0));
        if(this.e) {
            message0.setAsynchronous(true);
        }
        handler0.sendMessageDelayed(message0, timeUnit0.toMillis(v));
        return b0;
    }
}

