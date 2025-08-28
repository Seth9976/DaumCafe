package z1;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;

public final class a {
    public final U7.a a;
    public final AtomicInteger b;
    public final AtomicBoolean c;

    public a(U7.a a0) {
        A.checkNotNullParameter(a0, "closeAction");
        super();
        this.a = a0;
        this.b = new AtomicInteger(0);
        this.c = new AtomicBoolean(false);
    }

    public final boolean block$room_runtime_release() {
        __monitor_enter(this);
        try {
            if(!this.c.get()) {
                this.b.incrementAndGet();
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_7:
        __monitor_exit(this);
        return true;
    label_9:
        __monitor_exit(this);
        return false;
    }

    public final void close$room_runtime_release() {
        __monitor_enter(this);
        try {
            if(!this.c.compareAndSet(false, true)) {
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        __monitor_exit(this);
        return;
    label_8:
        __monitor_exit(this);
        AtomicInteger atomicInteger0 = this.b;
        while(atomicInteger0.get() != 0) {
        }
        this.a.invoke();
    }

    public final void unblock$room_runtime_release() {
        __monitor_enter(this);
        try {
            this.b.decrementAndGet();
            if(this.b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

