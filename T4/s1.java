package t4;

import com.google.android.gms.common.api.internal.LifecycleCallback;

public final class s1 implements Runnable {
    public final LifecycleCallback b;
    public final String c;
    public final t1 d;

    public s1(t1 t10, LifecycleCallback lifecycleCallback0, String s) {
        super();
        this.d = t10;
        this.b = lifecycleCallback0;
        this.c = s;
    }

    @Override
    public final void run() {
        t1 t10 = this.d;
        LifecycleCallback lifecycleCallback0 = this.b;
        if(t10.c > 0) {
            lifecycleCallback0.onCreate((t10.d == null ? null : t10.d.getBundle(this.c)));
        }
        if(t10.c >= 2) {
            lifecycleCallback0.onStart();
        }
        if(t10.c >= 3) {
            lifecycleCallback0.onResume();
        }
        if(t10.c >= 4) {
            lifecycleCallback0.onStop();
        }
        if(t10.c >= 5) {
            lifecycleCallback0.onDestroy();
        }
    }
}

