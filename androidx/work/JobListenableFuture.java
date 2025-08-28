package androidx.work;

import U7.l;
import androidx.work.impl.utils.futures.i;
import com.google.common.util.concurrent.l1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.N0;

public final class JobListenableFuture implements l1 {
    public final i b;

    public JobListenableFuture(N0 n00, i i0) {
        A.checkNotNullParameter(n00, "job");
        A.checkNotNullParameter(i0, "underlying");
        super();
        this.b = i0;
        n00.invokeOnCompletion(new l() {
            {
                JobListenableFuture.this = jobListenableFuture0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(throwable0 != null) {
                    if(throwable0 instanceof CancellationException) {
                        JobListenableFuture.access$getUnderlying$p(JobListenableFuture.this).cancel(true);
                        return;
                    }
                    i i0 = JobListenableFuture.access$getUnderlying$p(JobListenableFuture.this);
                    Throwable throwable1 = throwable0.getCause();
                    if(throwable1 != null) {
                        throwable0 = throwable1;
                    }
                    i0.setException(throwable0);
                }
                else if(!JobListenableFuture.access$getUnderlying$p(JobListenableFuture.this).isDone()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        });
    }

    public JobListenableFuture(N0 n00, i i0, int v, s s0) {
        if((v & 2) != 0) {
            i0 = i.create();
            A.checkNotNullExpressionValue(i0, "create()");
        }
        this(n00, i0);
    }

    public static final i access$getUnderlying$p(JobListenableFuture jobListenableFuture0) {
        return jobListenableFuture0.b;
    }

    @Override  // com.google.common.util.concurrent.l1
    public void addListener(Runnable runnable0, Executor executor0) {
        this.b.addListener(runnable0, executor0);
    }

    @Override
    public boolean cancel(boolean z) {
        return this.b.cancel(z);
    }

    public final void complete(Object object0) {
        this.b.set(object0);
    }

    @Override
    public Object get() {
        return this.b.get();
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        return this.b.get(v, timeUnit0);
    }

    @Override
    public boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override
    public boolean isDone() {
        return this.b.isDone();
    }
}

