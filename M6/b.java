package m6;

import android.annotation.SuppressLint;
import com.google.firebase.messaging.threads.ThreadPriority;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class b implements a {
    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public void executeOneOff(String s, String s1, ThreadPriority threadPriority0, Runnable runnable0) {
        new Thread(runnable0, s1).start();
    }

    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public ScheduledExecutorService newScheduledThreadPool(int v, ThreadPriority threadPriority0) {
        return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(v));
    }

    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public ScheduledExecutorService newScheduledThreadPool(int v, ThreadFactory threadFactory0, ThreadPriority threadPriority0) {
        return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(v, threadFactory0));
    }

    @Override  // m6.a
    public ExecutorService newSingleThreadExecutor(ThreadPriority threadPriority0) {
        return this.newThreadPool(1, threadPriority0);
    }

    @Override  // m6.a
    public ExecutorService newSingleThreadExecutor(ThreadFactory threadFactory0, ThreadPriority threadPriority0) {
        return this.newThreadPool(1, threadFactory0, threadPriority0);
    }

    @Override  // m6.a
    public ExecutorService newThreadPool(int v, ThreadPriority threadPriority0) {
        return this.newThreadPool(v, Executors.defaultThreadFactory(), threadPriority0);
    }

    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public ExecutorService newThreadPool(int v, ThreadFactory threadFactory0, ThreadPriority threadPriority0) {
        ThreadPoolExecutor threadPoolExecutor0 = new ThreadPoolExecutor(v, v, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory0);
        threadPoolExecutor0.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(threadPoolExecutor0);
    }

    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public ExecutorService newThreadPool(ThreadPriority threadPriority0) {
        return Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
    }

    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public ExecutorService newThreadPool(ThreadFactory threadFactory0, ThreadPriority threadPriority0) {
        return Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(threadFactory0));
    }

    @Override  // m6.a
    @SuppressLint({"ThreadPoolCreation"})
    public Future submitOneOff(String s, String s1, ThreadPriority threadPriority0, Runnable runnable0) {
        Future future0 = new FutureTask(runnable0, null);
        new Thread(((Runnable)future0), s1).start();
        return future0;
    }
}

