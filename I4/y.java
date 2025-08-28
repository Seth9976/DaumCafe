package i4;

import android.os.ConditionVariable;

public final class y extends Thread {
    public final ConditionVariable b;
    public final z c;

    public y(z z0, ConditionVariable conditionVariable0) {
        this.c = z0;
        this.b = conditionVariable0;
        super("SimpleCache.initialize()");
    }

    @Override
    public void run() {
        z z0 = this.c;
        __monitor_enter(z0);
        try {
            this.b.open();
            z.a(this.c);
            ((x)this.c.b).onCacheInitialized();
        }
        catch(Throwable throwable0) {
            __monitor_exit(z0);
            throw throwable0;
        }
        __monitor_exit(z0);
    }
}

