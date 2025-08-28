package w2;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class e implements ThreadFactory {
    public final ThreadGroup b;
    public final AtomicInteger c;
    public final String d;
    public static final AtomicInteger e;

    static {
        e.e = new AtomicInteger(1);
    }

    public e() {
        super();
        this.c = new AtomicInteger(1);
        SecurityManager securityManager0 = System.getSecurityManager();
        this.b = securityManager0 == null ? Thread.currentThread().getThreadGroup() : securityManager0.getThreadGroup();
        this.d = "lottie-" + e.e.getAndIncrement() + "-thread-";
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        Thread thread0 = new Thread(this.b, runnable0, this.d + this.c.getAndIncrement(), 0L);
        thread0.setDaemon(false);
        thread0.setPriority(10);
        return thread0;
    }
}

