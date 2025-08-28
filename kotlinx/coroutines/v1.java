package kotlinx.coroutines;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class v1 implements ThreadFactory {
    public final int b;
    public final String c;
    public final AtomicInteger d;

    public v1(int v, String s, AtomicInteger atomicInteger0) {
        super();
        this.b = v;
        this.c = s;
        this.d = atomicInteger0;
    }

    @Override
    public final Thread newThread(Runnable runnable0) {
        Thread thread0 = new Thread(runnable0, (this.b == 1 ? this.c : this.c + '-' + this.d.incrementAndGet()));
        thread0.setDaemon(true);
        return thread0;
    }
}

