package z4;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import u4.s;

public final class c implements ThreadFactory {
    public final String b;
    public final AtomicInteger c;
    public final ThreadFactory d;

    public c(String s) {
        super();
        this.c = new AtomicInteger();
        this.d = Executors.defaultThreadFactory();
        s.checkNotNull(s, "Name must not be null");
        this.b = s;
    }

    @Override
    public final Thread newThread(Runnable runnable0) {
        d d0 = new d(runnable0, 0);
        Thread thread0 = this.d.newThread(d0);
        int v = this.c.getAndIncrement();
        thread0.setName(this.b + "[" + v + "]");
        return thread0;
    }
}

