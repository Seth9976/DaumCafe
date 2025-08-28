package z4;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import u4.s;

public final class b implements ThreadFactory {
    public final String b;
    public final ThreadFactory c;

    public b(String s) {
        super();
        this.c = Executors.defaultThreadFactory();
        s.checkNotNull(s, "Name must not be null");
        this.b = s;
    }

    @Override
    public final Thread newThread(Runnable runnable0) {
        d d0 = new d(runnable0, 0);
        Thread thread0 = this.c.newThread(d0);
        thread0.setName(this.b);
        return thread0;
    }
}

