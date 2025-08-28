package androidx.window.layout;

import android.app.Activity;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.A;

public final class z implements g {
    public final g a;
    public final ReentrantLock b;
    public final WeakHashMap c;

    public z(g g0) {
        A.checkNotNullParameter(g0, "callbackInterface");
        super();
        this.a = g0;
        this.b = new ReentrantLock();
        this.c = new WeakHashMap();
    }

    @Override  // androidx.window.layout.g
    public void onWindowLayoutChanged(Activity activity0, N n0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(n0, "newLayout");
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        WeakHashMap weakHashMap0 = this.c;
        try {
            if(!A.areEqual(n0, ((N)weakHashMap0.get(activity0)))) {
                N n1 = (N)weakHashMap0.put(activity0, n0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_11:
        reentrantLock0.unlock();
        this.a.onWindowLayoutChanged(activity0, n0);
        return;
    label_14:
        reentrantLock0.unlock();
    }
}

