package androidx.work;

import Ab.k;
import U7.p;
import X1.d;
import android.content.Context;
import androidx.work.impl.utils.futures.i;
import com.google.common.util.concurrent.l1;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000BJ\u0013\u0010\f\u001A\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000F\u001A\u00020\u000EH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000F\u0010\rJ\u001B\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0011\u001A\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001B\u0010\u0016\u001A\u00020\u00122\u0006\u0010\u0015\u001A\u00020\u000EH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u000E0\b¢\u0006\u0004\b\u0018\u0010\u000BJ\r\u0010\u0019\u001A\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001AR\u001A\u0010\u001C\u001A\u00020\u001B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR \u0010!\u001A\b\u0012\u0004\u0012\u00020\t0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010$R \u0010&\u001A\u00020%8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b&\u0010\'\u0012\u0004\b*\u0010\u001A\u001A\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/x;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/l1;", "Landroidx/work/w;", "startWork", "()Lcom/google/common/util/concurrent/l1;", "doWork", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroidx/work/n;", "getForegroundInfo", "Landroidx/work/m;", "data", "Lkotlin/L;", "setProgress", "(Landroidx/work/m;Lkotlin/coroutines/d;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Landroidx/work/n;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Lkotlinx/coroutines/D;", "job", "Lkotlinx/coroutines/D;", "getJob$work_runtime_release", "()Lkotlinx/coroutines/D;", "Landroidx/work/impl/utils/futures/i;", "future", "Landroidx/work/impl/utils/futures/i;", "getFuture$work_runtime_release", "()Landroidx/work/impl/utils/futures/i;", "Lkotlinx/coroutines/L;", "coroutineContext", "Lkotlinx/coroutines/L;", "getCoroutineContext", "()Lkotlinx/coroutines/L;", "getCoroutineContext$annotations", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public abstract class CoroutineWorker extends x {
    private final L coroutineContext;
    private final i future;
    private final D job;

    public CoroutineWorker(Context context0, WorkerParameters workerParameters0) {
        A.checkNotNullParameter(context0, "appContext");
        A.checkNotNullParameter(workerParameters0, "params");
        super(context0, workerParameters0);
        this.job = Q0.Job$default(null, 1, null);
        i i0 = i.create();
        A.checkNotNullExpressionValue(i0, "create()");
        this.future = i0;
        i0.addListener(new k(this, 16), ((d)this.getTaskExecutor()).getSerialTaskExecutor());
        this.coroutineContext = j0.getDefault();
    }

    public static void a(CoroutineWorker coroutineWorker0) {
        A.checkNotNullParameter(coroutineWorker0, "this$0");
        if(coroutineWorker0.future.isCancelled()) {
            L0.cancel$default(coroutineWorker0.job, null, 1, null);
        }
    }

    public abstract Object doWork(kotlin.coroutines.d arg1);

    public L getCoroutineContext() {
        return this.coroutineContext;
    }

    @f
    public static void getCoroutineContext$annotations() {
    }

    public Object getForegroundInfo(kotlin.coroutines.d d0) {
        return CoroutineWorker.getForegroundInfo$suspendImpl(this, d0);
    }

    public static Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker0, kotlin.coroutines.d d0) {
        throw new IllegalStateException("Not implemented");
    }

    @Override  // androidx.work.x
    public final l1 getForegroundInfoAsync() {
        D d0 = Q0.Job$default(null, 1, null);
        V v0 = W.CoroutineScope(this.getCoroutineContext().plus(d0));
        l1 l10 = new JobListenableFuture(d0, null, 2, null);
        l.launch$default(v0, null, null, new p(this, null) {
            final JobListenableFuture $jobFuture;
            Object L$0;
            int label;

            {
                this.$jobFuture = jobListenableFuture0;
                CoroutineWorker.this = coroutineWorker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.work.CoroutineWorker.getForegroundInfoAsync.1(this.$jobFuture, CoroutineWorker.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.work.CoroutineWorker.getForegroundInfoAsync.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                JobListenableFuture jobListenableFuture1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        JobListenableFuture jobListenableFuture0 = this.$jobFuture;
                        this.L$0 = jobListenableFuture0;
                        this.label = 1;
                        Object object2 = CoroutineWorker.this.getForegroundInfo(this);
                        if(object2 == object1) {
                            return object1;
                        }
                        jobListenableFuture1 = jobListenableFuture0;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        jobListenableFuture1 = (JobListenableFuture)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                jobListenableFuture1.complete(object0);
                return kotlin.L.INSTANCE;
            }
        }, 3, null);
        return l10;
    }

    public final i getFuture$work_runtime_release() {
        return this.future;
    }

    public final D getJob$work_runtime_release() {
        return this.job;
    }

    @Override  // androidx.work.x
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(n n0, kotlin.coroutines.d d0) {
        l1 l10 = this.setForegroundAsync(n0);
        A.checkNotNullExpressionValue(l10, "setForegroundAsync(foregroundInfo)");
        if(l10.isDone()) {
            try {
                l10.get();
                return kotlin.L.INSTANCE;
            }
            catch(ExecutionException executionException0) {
                Throwable throwable0 = executionException0.getCause();
                if(throwable0 != null) {
                    executionException0 = throwable0;
                }
                throw executionException0;
            }
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        l10.addListener(new androidx.work.s(s0, l10), DirectExecutor.INSTANCE);
        s0.invokeOnCancellation(new ListenableFutureKt.await.2.2(l10));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    public final Object setProgress(m m0, kotlin.coroutines.d d0) {
        l1 l10 = this.setProgressAsync(m0);
        A.checkNotNullExpressionValue(l10, "setProgressAsync(data)");
        if(l10.isDone()) {
            try {
                l10.get();
                return kotlin.L.INSTANCE;
            }
            catch(ExecutionException executionException0) {
                Throwable throwable0 = executionException0.getCause();
                if(throwable0 != null) {
                    executionException0 = throwable0;
                }
                throw executionException0;
            }
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        l10.addListener(new androidx.work.s(s0, l10), DirectExecutor.INSTANCE);
        s0.invokeOnCancellation(new ListenableFutureKt.await.2.2(l10));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    @Override  // androidx.work.x
    public final l1 startWork() {
        l.launch$default(W.CoroutineScope(this.getCoroutineContext().plus(this.job)), null, null, new p(null) {
            int label;

            {
                CoroutineWorker.this = coroutineWorker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.work.CoroutineWorker.startWork.1(CoroutineWorker.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.work.CoroutineWorker.startWork.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            object0 = CoroutineWorker.this.doWork(this);
                            if(object0 == object1) {
                                return object1;
                            label_8:
                                r.throwOnFailure(object0);
                            }
                            CoroutineWorker.this.getFuture$work_runtime_release().set(((w)object0));
                            return kotlin.L.INSTANCE;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 1: {
                        goto label_8;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CoroutineWorker.this.getFuture$work_runtime_release().setException(throwable0);
                return kotlin.L.INSTANCE;
            }
        }, 3, null);
        return this.future;
    }
}

