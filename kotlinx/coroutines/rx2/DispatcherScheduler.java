package kotlinx.coroutines.rx2;

import O7.d;
import U7.l;
import U7.p;
import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.o1;
import v7.M;

public final class DispatcherScheduler extends M {
    public final D d;
    public final L dispatcher;
    public final V e;
    public static final AtomicLongFieldUpdater f;
    private volatile long workerCounter$volatile;

    static {
        DispatcherScheduler.f = AtomicLongFieldUpdater.newUpdater(DispatcherScheduler.class, "workerCounter$volatile");
    }

    public DispatcherScheduler(L l0) {
        super();
        this.dispatcher = l0;
        D d0 = o1.SupervisorJob$default(null, 1, null);
        this.d = d0;
        this.e = W.CoroutineScope(((JobSupport)d0).plus(l0));
        this.workerCounter$volatile = 1L;
    }

    @Override  // v7.M
    public v7.L createWorker() {
        return new DispatcherScheduler.DispatcherWorker(DispatcherScheduler.f.getAndIncrement(this), this.dispatcher, this.d);
    }

    @Override  // v7.M
    public b scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toMillis(v);
        kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1 dispatcherScheduler$scheduleDirect$10 = new l() {
            {
                DispatcherScheduler.this = dispatcherScheduler0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((l)object0));
            }

            public final Runnable invoke(l l0) {
                return new kotlinx.coroutines.rx2.b(DispatcherScheduler.this, l0);

                @d(c = "kotlinx.coroutines.rx2.DispatcherScheduler$scheduleDirect$1$1$1", f = "RxScheduler.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
                final class kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1.1.1 extends SuspendLambda implements p {
                    final l $task;
                    int label;

                    public kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1.1.1(l l0, kotlin.coroutines.d d0) {
                        this.$task = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1.1.1(this.$task, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$task.invoke(this) == object1 ? object1 : kotlin.L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return kotlin.L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }

            }
        };
        return j.access$scheduleTask(this.e, runnable0, v1, dispatcherScheduler$scheduleDirect$10);
    }

    @Override  // v7.M
    public void shutdown() {
        L0.cancel$default(this.d, null, 1, null);
    }

    @Override
    public String toString() {
        return this.dispatcher.toString();
    }
}

