package G2;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class e implements ThreadFactory {
    public final c b;
    public final String c;
    public final i d;
    public final boolean e;
    public final AtomicInteger f;

    public e(c c0, String s, i i0, boolean z) {
        super();
        this.f = new AtomicInteger();
        this.b = c0;
        this.c = s;
        this.d = i0;
        this.e = z;
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        d d0 = new d(this, runnable0);
        Thread thread0 = this.b.newThread(d0);
        thread0.setName("glide-" + this.c + "-thread-" + this.f.getAndIncrement());
        return thread0;
    }
}

