package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.d;

public final class v extends F {
    private volatile int _resumed$volatile;
    public static final AtomicIntegerFieldUpdater b;

    static {
        v.b = AtomicIntegerFieldUpdater.newUpdater(v.class, "_resumed$volatile");
    }

    public v(d d0, Throwable throwable0, boolean z) {
        if(throwable0 == null) {
            throwable0 = new CancellationException("Continuation " + d0 + " was cancelled normally");
        }
        super(throwable0, z);
        this._resumed$volatile = 0;
    }

    public final boolean makeResumed() {
        return v.b.compareAndSet(this, 0, 1);
    }
}

