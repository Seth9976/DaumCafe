package kotlin.reflect.jvm.internal.impl.storage;

import U7.l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.A;

public final class c extends d {
    public final Runnable b;
    public final l c;

    public c(Runnable runnable0, l l0) {
        A.checkNotNullParameter(runnable0, "checkCancelled");
        A.checkNotNullParameter(l0, "interruptedExceptionHandler");
        this(new ReentrantLock(), runnable0, l0);
    }

    public c(Lock lock0, Runnable runnable0, l l0) {
        A.checkNotNullParameter(lock0, "lock");
        A.checkNotNullParameter(runnable0, "checkCancelled");
        A.checkNotNullParameter(l0, "interruptedExceptionHandler");
        super(lock0);
        this.b = runnable0;
        this.c = l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.d
    public void lock() {
        while(true) {
            try {
                if(this.a.tryLock(50L, TimeUnit.MILLISECONDS)) {
                    break;
                }
                this.b.run();
            }
            catch(InterruptedException interruptedException0) {
                this.c.invoke(interruptedException0);
                break;
            }
        }
    }
}

