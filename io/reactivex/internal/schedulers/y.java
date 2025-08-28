package io.reactivex.internal.schedulers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class y {
    public static final boolean PURGE_ENABLED;
    public static final int PURGE_PERIOD_SECONDS;
    public static final AtomicReference a;
    public static final ConcurrentHashMap b;

    static {
        boolean z;
        y.a = new AtomicReference();
        y.b = new ConcurrentHashMap();
        x x0 = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        int v = 1;
        try {
            String s = (String)x0.apply("rx2.purge-enabled");
            if(s == null) {
            label_8:
                z = true;
            }
            else {
                z = "true".equals(s);
            }
        }
        catch(Throwable unused_ex) {
            goto label_8;
        }
        y.PURGE_ENABLED = z;
        if(z) {
            try {
                String s1 = (String)x0.apply("rx2.purge-period-seconds");
                if(s1 != null) {
                    v = Integer.parseInt(s1);
                }
            }
            catch(Throwable unused_ex) {
            }
        }
        y.PURGE_PERIOD_SECONDS = v;
        y.start();
    }

    public static ScheduledExecutorService create(ThreadFactory threadFactory0) {
        ScheduledExecutorService scheduledExecutorService0 = Executors.newScheduledThreadPool(1, threadFactory0);
        if(y.PURGE_ENABLED && scheduledExecutorService0 instanceof ScheduledThreadPoolExecutor) {
            y.b.put(((ScheduledThreadPoolExecutor)scheduledExecutorService0), scheduledExecutorService0);
        }
        return scheduledExecutorService0;
    }

    public static void shutdown() {
        ScheduledExecutorService scheduledExecutorService0 = (ScheduledExecutorService)y.a.getAndSet(null);
        if(scheduledExecutorService0 != null) {
            scheduledExecutorService0.shutdownNow();
        }
        y.b.clear();
    }

    public static void start() {
        if(y.PURGE_ENABLED) {
            while(true) {
                AtomicReference atomicReference0 = y.a;
                if(((ScheduledExecutorService)atomicReference0.get()) != null) {
                    break;
                }
                ScheduledExecutorService scheduledExecutorService0 = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                do {
                    if(atomicReference0.compareAndSet(null, scheduledExecutorService0)) {
                        scheduledExecutorService0.scheduleAtFixedRate(new w(), ((long)y.PURGE_PERIOD_SECONDS), ((long)y.PURGE_PERIOD_SECONDS), TimeUnit.SECONDS);  // 初始化器: Ljava/lang/Object;-><init>()V
                        return;
                    }
                }
                while(atomicReference0.get() == null);
                scheduledExecutorService0.shutdownNow();
            }
        }
    }
}

