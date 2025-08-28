package s;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class d extends e {
    public final Object a;
    public final ExecutorService b;
    public volatile Handler c;

    public d() {
        super();
        this.a = new Object();
        this.b = Executors.newFixedThreadPool(4, new b());
    }

    @Override  // s.e
    public void executeOnDiskIO(Runnable runnable0) {
        this.b.execute(runnable0);
    }

    @Override  // s.e
    public boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override  // s.e
    public void postToMainThread(Runnable runnable0) {
        if(this.c == null) {
            Object object0 = this.a;
            __monitor_enter(object0);
            try {
                if(this.c == null) {
                    this.c = c.createAsync(Looper.getMainLooper());
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        this.c.post(runnable0);
    }
}

