package t4;

import com.google.android.gms.common.api.internal.LifecycleCallback;

public final class q1 implements Runnable {
    public final LifecycleCallback b;
    public final String c;
    public final r1 d;

    public q1(r1 r10, LifecycleCallback lifecycleCallback0, String s) {
        super();
        this.d = r10;
        this.b = lifecycleCallback0;
        this.c = s;
    }

    @Override
    public final void run() {
        r1 r10 = this.d;
        LifecycleCallback lifecycleCallback0 = this.b;
        if(r10.c > 0) {
            lifecycleCallback0.onCreate((r10.d == null ? null : r10.d.getBundle(this.c)));
        }
        if(r10.c >= 2) {
            lifecycleCallback0.onStart();
        }
        if(r10.c >= 3) {
            lifecycleCallback0.onResume();
        }
        if(r10.c >= 4) {
            lifecycleCallback0.onStop();
        }
        if(r10.c >= 5) {
            lifecycleCallback0.onDestroy();
        }
    }
}

