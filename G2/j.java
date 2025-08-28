package G2;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class j implements ExecutorService {
    public final ThreadPoolExecutor b;
    public static final long c;
    public static volatile int d;

    static {
        j.c = TimeUnit.SECONDS.toMillis(10L);
    }

    public j(ThreadPoolExecutor threadPoolExecutor0) {
        super();
        this.b = threadPoolExecutor0;
    }

    @Override
    public boolean awaitTermination(long v, TimeUnit timeUnit0) {
        return this.b.awaitTermination(v, timeUnit0);
    }

    public static int calculateBestThreadCount() {
        if(j.d == 0) {
            j.d = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return j.d;
    }

    @Override
    public void execute(Runnable runnable0) {
        this.b.execute(runnable0);
    }

    @Override
    public List invokeAll(Collection collection0) {
        return this.b.invokeAll(collection0);
    }

    @Override
    public List invokeAll(Collection collection0, long v, TimeUnit timeUnit0) {
        return this.b.invokeAll(collection0, v, timeUnit0);
    }

    @Override
    public Object invokeAny(Collection collection0) {
        return this.b.invokeAny(collection0);
    }

    @Override
    public Object invokeAny(Collection collection0, long v, TimeUnit timeUnit0) {
        return this.b.invokeAny(collection0, v, timeUnit0);
    }

    @Override
    public boolean isShutdown() {
        return this.b.isShutdown();
    }

    @Override
    public boolean isTerminated() {
        return this.b.isTerminated();
    }

    public static a newAnimationBuilder() {
        return j.calculateBestThreadCount() < 4 ? new a(true).setThreadCount(1).setName("animation") : new a(true).setThreadCount(2).setName("animation");
    }

    public static j newAnimationExecutor() {
        return j.newAnimationBuilder().build();
    }

    @Deprecated
    public static j newAnimationExecutor(int v, i i0) {
        return j.newAnimationBuilder().setThreadCount(v).setUncaughtThrowableStrategy(i0).build();
    }

    public static a newDiskCacheBuilder() {
        return new a(true).setThreadCount(1).setName("disk-cache");
    }

    public static j newDiskCacheExecutor() {
        return j.newDiskCacheBuilder().build();
    }

    @Deprecated
    public static j newDiskCacheExecutor(int v, String s, i i0) {
        return j.newDiskCacheBuilder().setThreadCount(v).setName(s).setUncaughtThrowableStrategy(i0).build();
    }

    @Deprecated
    public static j newDiskCacheExecutor(i i0) {
        return j.newDiskCacheBuilder().setUncaughtThrowableStrategy(i0).build();
    }

    public static a newSourceBuilder() {
        return new a(false).setThreadCount(j.calculateBestThreadCount()).setName("source");
    }

    public static j newSourceExecutor() {
        return j.newSourceBuilder().build();
    }

    @Deprecated
    public static j newSourceExecutor(int v, String s, i i0) {
        return j.newSourceBuilder().setThreadCount(v).setName(s).setUncaughtThrowableStrategy(i0).build();
    }

    @Deprecated
    public static j newSourceExecutor(i i0) {
        return j.newSourceBuilder().setUncaughtThrowableStrategy(i0).build();
    }

    public static j newUnlimitedSourceExecutor() {
        TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
        SynchronousQueue synchronousQueue0 = new SynchronousQueue();
        e e0 = new e(new c(), "source-unlimited", i.DEFAULT, false);  // 初始化器: Ljava/lang/Object;-><init>()V
        return new j(new ThreadPoolExecutor(0, 0x7FFFFFFF, j.c, timeUnit0, synchronousQueue0, e0));
    }

    @Override
    public void shutdown() {
        this.b.shutdown();
    }

    @Override
    public List shutdownNow() {
        return this.b.shutdownNow();
    }

    @Override
    public Future submit(Runnable runnable0) {
        return this.b.submit(runnable0);
    }

    @Override
    public Future submit(Runnable runnable0, Object object0) {
        return this.b.submit(runnable0, object0);
    }

    @Override
    public Future submit(Callable callable0) {
        return this.b.submit(callable0);
    }

    @Override
    public String toString() {
        return this.b.toString();
    }
}

