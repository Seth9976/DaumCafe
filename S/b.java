package s;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class b implements ThreadFactory {
    public final AtomicInteger b;

    public b() {
        super();
        this.b = new AtomicInteger(0);
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        Thread thread0 = new Thread(runnable0);
        thread0.setName("arch_disk_io_" + this.b.getAndIncrement());
        return thread0;
    }
}

