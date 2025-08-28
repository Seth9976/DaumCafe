package com.google.common.util.concurrent;

import com.google.common.base.Q;
import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.R1;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class b1 {
    public static void addCallback(l1 l10, R0 r00, Executor executor0) {
        j0.checkNotNull(r00);
        l10.addListener(new V0(l10, r00), executor0);
    }

    public static l1 allAsList(Iterable iterable0) {
        return new y0(ImmutableList.copyOf(iterable0), true);
    }

    @SafeVarargs
    public static l1 allAsList(l1[] arr_l1) {
        return new y0(ImmutableList.copyOf(arr_l1), true);
    }

    public static l1 catching(l1 l10, Class class0, Q q0, Executor executor0) {
        l1 l11 = new b(l10, class0, q0);  // 初始化器: Lcom/google/common/util/concurrent/c;-><init>(Lcom/google/common/util/concurrent/l1;Ljava/lang/Class;Ljava/lang/Object;)V
        l10.addListener(((Runnable)l11), x1.a(executor0, ((M0)l11)));
        return l11;
    }

    public static l1 catchingAsync(l1 l10, Class class0, B b0, Executor executor0) {
        l1 l11 = new a(l10, class0, b0);  // 初始化器: Lcom/google/common/util/concurrent/c;-><init>(Lcom/google/common/util/concurrent/l1;Ljava/lang/Class;Ljava/lang/Object;)V
        l10.addListener(((Runnable)l11), x1.a(executor0, ((M0)l11)));
        return l11;
    }

    public static Object getChecked(Future future0, Class class0) {
        e1.a.validateClass(class0);
        try {
            return future0.get();
        }
        catch(InterruptedException interruptedException0) {
            Thread.currentThread().interrupt();
            throw f1.a(interruptedException0, class0);
        }
        catch(ExecutionException executionException0) {
            Throwable throwable0 = executionException0.getCause();
            if(throwable0 instanceof Error) {
                throw new ExecutionError(((Error)throwable0));
            }
            if(throwable0 instanceof RuntimeException) {
                throw new UncheckedExecutionException(throwable0);
            }
            throw f1.a(throwable0, class0);
        }
    }

    public static Object getChecked(Future future0, Class class0, long v, TimeUnit timeUnit0) {
        e1.a.validateClass(class0);
        try {
            return future0.get(v, timeUnit0);
        }
        catch(InterruptedException interruptedException0) {
            Thread.currentThread().interrupt();
            throw f1.a(interruptedException0, class0);
        }
        catch(TimeoutException timeoutException0) {
            throw f1.a(timeoutException0, class0);
        }
        catch(ExecutionException executionException0) {
            Throwable throwable0 = executionException0.getCause();
            if(throwable0 instanceof Error) {
                throw new ExecutionError(((Error)throwable0));
            }
            if(throwable0 instanceof RuntimeException) {
                throw new UncheckedExecutionException(throwable0);
            }
            throw f1.a(throwable0, class0);
        }
    }

    public static Object getDone(Future future0) {
        j0.checkState(future0.isDone(), "Future was expected to be done: %s", future0);
        return J1.getUninterruptibly(future0);
    }

    public static Object getUnchecked(Future future0) {
        j0.checkNotNull(future0);
        try {
            return J1.getUninterruptibly(future0);
        }
        catch(ExecutionException executionException0) {
            Throwable throwable0 = executionException0.getCause();
            if(throwable0 instanceof Error) {
                throw new ExecutionError(((Error)throwable0));
            }
            throw new UncheckedExecutionException(throwable0);
        }
    }

    public static l1 immediateCancelledFuture() {
        l1 l10 = g1.i;
        return l10 != null ? l10 : new g1();
    }

    public static l1 immediateFailedFuture(Throwable throwable0) {
        j0.checkNotNull(throwable0);
        l1 l10 = new h1();  // 初始化器: Ljava/lang/Object;-><init>()V
        ((r)l10).setException(throwable0);
        return l10;
    }

    public static l1 immediateFuture(Object object0) {
        return object0 == null ? i1.c : new i1(object0);
    }

    public static l1 immediateVoidFuture() {
        return i1.c;
    }

    public static ImmutableList inCompletionOrder(Iterable iterable0) {
        Collection collection0 = iterable0 instanceof Collection ? ((Collection)iterable0) : ImmutableList.copyOf(iterable0);
        l1[] arr_l1 = (l1[])collection0.toArray(new l1[0]);
        Z0 z00 = new Z0(arr_l1);
        R1 r10 = ImmutableList.builderWithExpectedSize(arr_l1.length);
        for(int v1 = 0; v1 < arr_l1.length; ++v1) {
            Y0 y00 = new Y0();  // 初始化器: Ljava/lang/Object;-><init>()V
            y00.i = z00;
            r10.add(y00);
        }
        ImmutableList immutableList0 = r10.build();
        for(int v = 0; v < arr_l1.length; ++v) {
            arr_l1[v].addListener(new U0(z00, immutableList0, v), x1.directExecutor());
        }
        return immutableList0;
    }

    public static Future lazyTransform(Future future0, Q q0) {
        j0.checkNotNull(future0);
        j0.checkNotNull(q0);
        return new T0(future0, q0);
    }

    public static l1 nonCancellationPropagating(l1 l10) {
        if(l10.isDone()) {
            return l10;
        }
        l1 l11 = new a1();  // 初始化器: Ljava/lang/Object;-><init>()V
        l11.i = l10;
        l10.addListener(((Runnable)l11), x1.directExecutor());
        return l11;
    }

    public static l1 scheduleAsync(A a0, long v, TimeUnit timeUnit0, ScheduledExecutorService scheduledExecutorService0) {
        l1 l10 = I1.n(a0);
        ((M0)l10).addListener(new S0(scheduledExecutorService0.schedule(((Runnable)l10), v, timeUnit0)), x1.directExecutor());
        return l10;
    }

    public static l1 submit(Runnable runnable0, Executor executor0) {
        l1 l10 = new I1(Executors.callable(runnable0, null));
        executor0.execute(((Runnable)l10));
        return l10;
    }

    public static l1 submit(Callable callable0, Executor executor0) {
        l1 l10 = new I1(callable0);
        executor0.execute(((Runnable)l10));
        return l10;
    }

    public static l1 submitAsync(A a0, Executor executor0) {
        l1 l10 = I1.n(a0);
        executor0.execute(((Runnable)l10));
        return l10;
    }

    public static l1 successfulAsList(Iterable iterable0) {
        return new y0(ImmutableList.copyOf(iterable0), false);
    }

    @SafeVarargs
    public static l1 successfulAsList(l1[] arr_l1) {
        return new y0(ImmutableList.copyOf(arr_l1), false);
    }

    public static l1 transform(l1 l10, Q q0, Executor executor0) {
        j0.checkNotNull(q0);
        l1 l11 = new u(l10, q0);  // 初始化器: Lcom/google/common/util/concurrent/v;-><init>(Lcom/google/common/util/concurrent/l1;Ljava/lang/Object;)V
        l10.addListener(((Runnable)l11), x1.a(executor0, ((M0)l11)));
        return l11;
    }

    public static l1 transformAsync(l1 l10, B b0, Executor executor0) {
        j0.checkNotNull(executor0);
        l1 l11 = new t(l10, b0);  // 初始化器: Lcom/google/common/util/concurrent/v;-><init>(Lcom/google/common/util/concurrent/l1;Ljava/lang/Object;)V
        l10.addListener(((Runnable)l11), x1.a(executor0, ((M0)l11)));
        return l11;
    }

    public static X0 whenAllComplete(Iterable iterable0) {
        return new X0(ImmutableList.copyOf(iterable0), false);
    }

    @SafeVarargs
    public static X0 whenAllComplete(l1[] arr_l1) {
        return new X0(ImmutableList.copyOf(arr_l1), false);
    }

    public static X0 whenAllSucceed(Iterable iterable0) {
        return new X0(ImmutableList.copyOf(iterable0), true);
    }

    @SafeVarargs
    public static X0 whenAllSucceed(l1[] arr_l1) {
        return new X0(ImmutableList.copyOf(arr_l1), true);
    }

    public static l1 withTimeout(l1 l10, long v, TimeUnit timeUnit0, ScheduledExecutorService scheduledExecutorService0) {
        if(l10.isDone()) {
            return l10;
        }
        H1 h10 = new H1();  // 初始化器: Ljava/lang/Object;-><init>()V
        h10.i = (l1)j0.checkNotNull(l10);
        G1 g10 = new G1();  // 初始化器: Ljava/lang/Object;-><init>()V
        g10.b = h10;
        h10.j = scheduledExecutorService0.schedule(g10, v, timeUnit0);
        l10.addListener(g10, x1.directExecutor());
        return h10;
    }
}

