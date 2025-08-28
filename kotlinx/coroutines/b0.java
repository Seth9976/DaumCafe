package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.internal.e;

public final class B0 extends A0 implements e0 {
    public final Executor b;

    public B0(Executor executor0) {
        super();
        this.b = executor0;
        e.removeFutureOnCancel(this.getExecutor());
    }

    @Override  // kotlinx.coroutines.A0
    public void close() {
        Executor executor0 = this.getExecutor();
        ExecutorService executorService0 = executor0 instanceof ExecutorService ? ((ExecutorService)executor0) : null;
        if(executorService0 != null) {
            executorService0.shutdown();
        }
    }

    @Override  // kotlinx.coroutines.e0
    @f
    public Object delay(long v, d d0) {
        return d0.delay(this, v, d0);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        Runnable runnable1;
        try {
            Executor executor0 = this.getExecutor();
            b b0 = c.access$getTimeSource$p();
            if(b0 == null) {
                runnable1 = runnable0;
            }
            else {
                runnable1 = b0.wrapTask(runnable0);
                if(runnable1 == null) {
                    runnable1 = runnable0;
                }
            }
            executor0.execute(runnable1);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            b b1 = c.access$getTimeSource$p();
            if(b1 != null) {
                b1.unTrackTask();
            }
            Q0.cancel(m0, y0.CancellationException("The task was rejected", rejectedExecutionException0));
            j0.getIO().dispatch(m0, runnable0);
        }
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof B0 && ((B0)object0).getExecutor() == this.getExecutor();
    }

    @Override  // kotlinx.coroutines.A0
    public Executor getExecutor() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this.getExecutor());
    }

    @Override  // kotlinx.coroutines.e0
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        Executor executor0 = this.getExecutor();
        ScheduledFuture scheduledFuture0 = null;
        ScheduledExecutorService scheduledExecutorService0 = executor0 instanceof ScheduledExecutorService ? ((ScheduledExecutorService)executor0) : null;
        if(scheduledExecutorService0 != null) {
            try {
                scheduledFuture0 = scheduledExecutorService0.schedule(runnable0, v, TimeUnit.MILLISECONDS);
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
                Q0.cancel(m0, y0.CancellationException("The task was rejected", rejectedExecutionException0));
            }
        }
        return scheduledFuture0 != null ? new k0(scheduledFuture0) : Z.INSTANCE.invokeOnTimeout(v, runnable0, m0);
    }

    @Override  // kotlinx.coroutines.e0
    public void scheduleResumeAfterDelay(long v, r r0) {
        Executor executor0 = this.getExecutor();
        ScheduledFuture scheduledFuture0 = null;
        ScheduledExecutorService scheduledExecutorService0 = executor0 instanceof ScheduledExecutorService ? ((ScheduledExecutorService)executor0) : null;
        if(scheduledExecutorService0 != null) {
            k1 k10 = new k1(this, r0);
            m m0 = r0.getContext();
            try {
                scheduledFuture0 = scheduledExecutorService0.schedule(k10, v, TimeUnit.MILLISECONDS);
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
                Q0.cancel(m0, y0.CancellationException("The task was rejected", rejectedExecutionException0));
            }
        }
        if(scheduledFuture0 != null) {
            Q0.cancelFutureOnCancellation(r0, scheduledFuture0);
            return;
        }
        Z.INSTANCE.scheduleResumeAfterDelay(v, r0);
    }

    @Override  // kotlinx.coroutines.L
    public String toString() {
        return this.getExecutor().toString();
    }
}

