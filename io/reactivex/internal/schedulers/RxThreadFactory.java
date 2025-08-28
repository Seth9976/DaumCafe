package io.reactivex.internal.schedulers;

import androidx.compose.animation.j0;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    final boolean nonBlocking;
    final String prefix;
    final int priority;
    private static final long serialVersionUID = -7789753024099756196L;

    public RxThreadFactory(String s) {
        this(s, 5, false);
    }

    public RxThreadFactory(String s, int v) {
        this(s, v, false);
    }

    public RxThreadFactory(String s, int v, boolean z) {
        super();
        this.prefix = s;
        this.priority = v;
        this.nonBlocking = z;
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        String s = this.prefix + '-' + this.incrementAndGet();
        Thread thread0 = this.nonBlocking ? new t(runnable0, s) : new Thread(runnable0, s);  // 初始化器: Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V
        thread0.setPriority(this.priority);
        thread0.setDaemon(true);
        return thread0;
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("RxThreadFactory["), this.prefix, "]");
    }
}

