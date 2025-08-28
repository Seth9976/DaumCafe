package J5;

import I5.g;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class c implements a, b {
    public final e b;
    public final int c;
    public final TimeUnit d;
    public final Object e;
    public CountDownLatch f;

    public c(e e0, int v, TimeUnit timeUnit0) {
        super();
        this.e = new Object();
        this.b = e0;
        this.c = v;
        this.d = timeUnit0;
    }

    @Override  // J5.a
    public void logEvent(String s, Bundle bundle0) {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            g.getLogger().v("Logging event " + s + " to Firebase Analytics with params " + bundle0);
            this.f = new CountDownLatch(1);
            this.b.logEvent(s, bundle0);
            g.getLogger().v("Awaiting app exception callback from Analytics...");
            try {
                if(this.f.await(((long)this.c), this.d)) {
                    g.getLogger().v("App exception callback received from Analytics listener.");
                }
                else {
                    g.getLogger().w("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                }
            }
            catch(InterruptedException unused_ex) {
                g.getLogger().e("Interrupted while awaiting app exception callback from Analytics listener.");
            }
            this.f = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // J5.b
    public void onEvent(String s, Bundle bundle0) {
        CountDownLatch countDownLatch0 = this.f;
        if(countDownLatch0 == null) {
            return;
        }
        if("_ae".equals(s)) {
            countDownLatch0.countDown();
        }
    }
}

