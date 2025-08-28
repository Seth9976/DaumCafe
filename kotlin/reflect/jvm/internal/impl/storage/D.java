package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public class d implements B {
    public final Lock a;

    public d() {
        this(null, 1, null);
    }

    public d(Lock lock0) {
        A.checkNotNullParameter(lock0, "lock");
        super();
        this.a = lock0;
    }

    public d(Lock lock0, int v, s s0) {
        if((v & 1) != 0) {
            lock0 = new ReentrantLock();
        }
        this(lock0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.B
    public void lock() {
        this.a.lock();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.B
    public void unlock() {
        this.a.unlock();
    }
}

