package kotlinx.coroutines.rx2;

import U7.p;
import androidx.compose.animation.j0;
import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import v7.L;

public final class DispatcherScheduler.DispatcherWorker extends L {
    public final long b;
    public final kotlinx.coroutines.L c;
    public final D d;
    public final V e;
    public final k f;

    public DispatcherScheduler.DispatcherWorker(long v, kotlinx.coroutines.L l0, N0 n00) {
        super();
        this.b = v;
        this.c = l0;
        D d0 = o1.SupervisorJob(n00);
        this.d = d0;
        V v1 = W.CoroutineScope(((JobSupport)d0).plus(l0));
        this.e = v1;
        this.f = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
        l.launch$default(v1, null, null, new p(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                DispatcherScheduler.DispatcherWorker.this = dispatcherScheduler$DispatcherWorker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.rx2.DispatcherScheduler.DispatcherWorker.1(DispatcherScheduler.DispatcherWorker.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.rx2.DispatcherScheduler.DispatcherWorker.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                m m1;
                m m0;
                A a0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        a0 = DispatcherScheduler.DispatcherWorker.access$getBlockChannel$p(DispatcherScheduler.DispatcherWorker.this);
                        try {
                            m0 = a0.iterator();
                            goto label_15;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 1: {
                        m1 = (m)this.L$1;
                        a0 = (A)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_22;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 2: {
                        m m2 = (m)this.L$1;
                        a0 = (A)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            while(true) {
                                m0 = m2;
                            label_15:
                                this.L$0 = a0;
                                this.L$1 = m0;
                                this.label = 1;
                                m1 = (g)m0;
                                object0 = ((g)m1).hasNext(this);
                                if(object0 == object1) {
                                    return object1;
                                }
                            label_22:
                                if(!((Boolean)object0).booleanValue()) {
                                    goto label_34;
                                }
                                m2 = (g)m1;
                                U7.l l0 = (U7.l)((g)m2).next();
                                this.L$0 = a0;
                                this.L$1 = m2;
                                this.label = 2;
                                if(l0.invoke(this) != object1) {
                                    continue;
                                }
                                return object1;
                            }
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                t.cancelConsumed(a0, throwable0);
                throw throwable0;
            label_34:
                t.cancelConsumed(a0, null);
                return kotlin.L.INSTANCE;
            }
        }, 3, null);
    }

    @Override  // v7.L
    public void dispose() {
        B.close$default(this.f, null, 1, null);
        L0.cancel$default(this.d, null, 1, null);
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return !W.isActive(this.e);
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toMillis(v);
        kotlinx.coroutines.rx2.DispatcherScheduler.DispatcherWorker.schedule.1 dispatcherScheduler$DispatcherWorker$schedule$10 = new U7.l() {
            {
                DispatcherScheduler.DispatcherWorker.this = dispatcherScheduler$DispatcherWorker0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U7.l)object0));
            }

            public final Runnable invoke(U7.l l0) {
                return new kotlinx.coroutines.rx2.a(DispatcherScheduler.DispatcherWorker.this, l0);
            }
        };
        return j.access$scheduleTask(this.e, runnable0, v1, dispatcherScheduler$DispatcherWorker$schedule$10);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.c);
        stringBuilder0.append(" (worker ");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", ");
        return this.isDisposed() ? j0.q(stringBuilder0, "disposed", ')') : j0.q(stringBuilder0, "active", ')');
    }
}

