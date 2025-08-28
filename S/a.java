package s;

import androidx.privacysandbox.ads.adservices.adid.b;
import java.util.concurrent.Executor;

public final class a extends e {
    public e a;
    public final d b;
    public static volatile a c;
    public static final b d;
    public static final b e;

    static {
        a.d = new b(1);
        a.e = new b(2);
    }

    public a() {
        super();
        d d0 = new d();
        this.b = d0;
        this.a = d0;
    }

    @Override  // s.e
    public void executeOnDiskIO(Runnable runnable0) {
        this.a.executeOnDiskIO(runnable0);
    }

    public static Executor getIOThreadExecutor() {
        return a.e;
    }

    public static a getInstance() {
        if(a.c != null) {
            return a.c;
        }
        Class class0 = a.class;
        __monitor_enter(class0);
        try {
            if(a.c == null) {
                a.c = new a();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return a.c;
    }

    public static Executor getMainThreadExecutor() {
        return a.d;
    }

    @Override  // s.e
    public boolean isMainThread() {
        return this.a.isMainThread();
    }

    @Override  // s.e
    public void postToMainThread(Runnable runnable0) {
        this.a.postToMainThread(runnable0);
    }

    public void setDelegate(e e0) {
        if(e0 == null) {
            e0 = this.b;
        }
        this.a = e0;
    }
}

