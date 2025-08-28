package kotlinx.coroutines.rx2;

import F7.a;
import U7.l;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import v7.M;

public abstract class j {
    public static final b access$scheduleTask(V v0, Runnable runnable0, long v1, l l0) {
        m m0 = v0.getCoroutineContext();
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        b b0 = c.fromRunnable(new gb.m(ref$ObjectRef0, 3));
        Runnable runnable1 = (Runnable)l0.invoke(new RxSchedulerKt.scheduleTask.toSchedule.1(b0, m0, a.onSchedule(runnable0)));
        if(!W.isActive(v0)) {
            return c.disposed();
        }
        if(v1 <= 0L) {
            runnable1.run();
            return b0;
        }
        ref$ObjectRef0.element = DelayKt.getDelay(m0).invokeOnTimeout(v1, runnable1, m0);
        return b0;
    }

    public static final Object access$scheduleTask$task(b b0, m m0, Runnable runnable0, d d0) {
        RxSchedulerKt.scheduleTask.task.1 rxSchedulerKt$scheduleTask$task$10;
        if(d0 instanceof RxSchedulerKt.scheduleTask.task.1) {
            rxSchedulerKt$scheduleTask$task$10 = (RxSchedulerKt.scheduleTask.task.1)d0;
            int v = rxSchedulerKt$scheduleTask$task$10.label;
            if((v & 0x80000000) == 0) {
                rxSchedulerKt$scheduleTask$task$10 = new RxSchedulerKt.scheduleTask.task.1(d0);
            }
            else {
                rxSchedulerKt$scheduleTask$task$10.label = v ^ 0x80000000;
            }
        }
        else {
            rxSchedulerKt$scheduleTask$task$10 = new RxSchedulerKt.scheduleTask.task.1(d0);
        }
        Object object0 = rxSchedulerKt$scheduleTask$task$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(rxSchedulerKt$scheduleTask$task$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(b0.isDisposed()) {
                    return L.INSTANCE;
                }
                try {
                    RxSchedulerKt.scheduleTask.task.2 rxSchedulerKt$scheduleTask$task$20 = new RxSchedulerKt.scheduleTask.task.2(runnable0);
                    rxSchedulerKt$scheduleTask$task$10.L$0 = m0;
                    rxSchedulerKt$scheduleTask$task$10.label = 1;
                    if(InterruptibleKt.runInterruptible$default(null, rxSchedulerKt$scheduleTask$task$20, rxSchedulerKt$scheduleTask$task$10, 1, null) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    g.handleUndeliverableException(throwable0, m0);
                }
                return L.INSTANCE;
            }
            case 1: {
                m0 = (m)rxSchedulerKt$scheduleTask$task$10.L$0;
                try {
                    r.throwOnFailure(object0);
                }
                catch(Throwable throwable0) {
                    g.handleUndeliverableException(throwable0, m0);
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final kotlinx.coroutines.L asCoroutineDispatcher(M m0) {
        return m0 instanceof DispatcherScheduler ? ((DispatcherScheduler)m0).dispatcher : new kotlinx.coroutines.rx2.l(m0);
    }

    @f
    public static final kotlinx.coroutines.rx2.l asCoroutineDispatcher(M m0) {
        return new kotlinx.coroutines.rx2.l(m0);
    }

    public static final M asScheduler(kotlinx.coroutines.L l0) {
        return l0 instanceof kotlinx.coroutines.rx2.l ? ((kotlinx.coroutines.rx2.l)l0).getScheduler() : new DispatcherScheduler(l0);
    }
}

