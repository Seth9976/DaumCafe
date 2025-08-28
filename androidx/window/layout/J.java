package androidx.window.layout;

import android.app.Activity;
import androidx.core.util.a;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class j implements H {
    public final WindowLayoutComponent a;
    public final ReentrantLock b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;

    public j(WindowLayoutComponent windowLayoutComponent0) {
        A.checkNotNullParameter(windowLayoutComponent0, "component");
        super();
        this.a = windowLayoutComponent0;
        this.b = new ReentrantLock();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @Override  // androidx.window.layout.H
    public void registerLayoutChangeCallback(Activity activity0, Executor executor0, a a0) {
        L l0;
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(executor0, "executor");
        A.checkNotNullParameter(a0, "callback");
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        LinkedHashMap linkedHashMap0 = this.c;
        try {
            i i0 = (i)linkedHashMap0.get(activity0);
            LinkedHashMap linkedHashMap1 = this.d;
            if(i0 == null) {
                l0 = null;
            }
            else {
                i0.addListener(a0);
                linkedHashMap1.put(a0, activity0);
                l0 = L.INSTANCE;
            }
            if(l0 == null) {
                i i1 = new i(activity0);
                linkedHashMap0.put(activity0, i1);
                linkedHashMap1.put(a0, activity0);
                i1.addListener(a0);
                this.a.addWindowLayoutInfoListener(activity0, i1);
            }
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    @Override  // androidx.window.layout.H
    public void unregisterLayoutChangeCallback(a a0) {
        A.checkNotNullParameter(a0, "callback");
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        try {
            Activity activity0 = (Activity)this.d.get(a0);
            if(activity0 != null) {
                i i0 = (i)this.c.get(activity0);
                if(i0 != null) {
                    i0.removeListener(a0);
                    if(i0.isEmpty()) {
                        this.a.removeWindowLayoutInfoListener(i0);
                    }
                    goto label_14;
                }
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_14:
        reentrantLock0.unlock();
        return;
    label_16:
        reentrantLock0.unlock();
        return;
    label_18:
        reentrantLock0.unlock();
    }
}

