package androidx.window.layout;

import android.app.Activity;
import androidx.core.util.a;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;

public final class i implements Consumer {
    public final Activity b;
    public final ReentrantLock c;
    public N d;
    public final LinkedHashSet e;

    public i(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        super();
        this.b = activity0;
        this.c = new ReentrantLock();
        this.e = new LinkedHashSet();
    }

    public void accept(WindowLayoutInfo windowLayoutInfo0) {
        A.checkNotNullParameter(windowLayoutInfo0, "value");
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            this.d = k.INSTANCE.translate$window_release(this.b, windowLayoutInfo0);
            for(Object object0: this.e) {
                ((a)object0).accept(this.d);
            }
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    @Override
    public void accept(Object object0) {
        this.accept(((WindowLayoutInfo)object0));
    }

    public final void addListener(a a0) {
        A.checkNotNullParameter(a0, "listener");
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            N n0 = this.d;
            if(n0 != null) {
                a0.accept(n0);
            }
            this.e.add(a0);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public final boolean isEmpty() {
        return this.e.isEmpty();
    }

    public final void removeListener(a a0) {
        A.checkNotNullParameter(a0, "listener");
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            this.e.remove(a0);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }
}

