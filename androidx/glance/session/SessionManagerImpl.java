package androidx.glance.session;

import U7.p;
import android.content.Context;
import androidx.work.B;
import androidx.work.D;
import androidx.work.ExistingWorkPolicy;
import androidx.work.V;
import androidx.work.h;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class SessionManagerImpl implements f {
    public static final int $stable = 0;
    @Deprecated
    public static final boolean DEBUG = false;
    @Deprecated
    public static final String TAG = "GlanceSessionManager";
    public final Class a;
    public final b b;
    public final SessionManagerImpl.scope.1 c;

    static {
        new g(null);
        SessionManagerImpl.$stable = 8;
    }

    public SessionManagerImpl(Class class0) {
        super();
        this.a = class0;
        this.b = MutexKt.Mutex$default(false, 1, null);
        this.c = new SessionManagerImpl.scope.1(this);
    }

    public static final void access$enqueueDelayedWorker(SessionManagerImpl sessionManagerImpl0, Context context0) {
        sessionManagerImpl0.getClass();
        V v0 = V.getInstance(context0);
        D d0 = (D)((B)((B)new B(sessionManagerImpl0.a).setInitialDelay(3650L, TimeUnit.DAYS)).setConstraints(new h().setRequiresCharging(true).build())).build();
        v0.enqueueUniqueWork("sessionWorkerKeepEnabled", ExistingWorkPolicy.KEEP, d0);
    }

    public static final Class access$getWorkerClass$p(SessionManagerImpl sessionManagerImpl0) {
        return sessionManagerImpl0.a;
    }

    @Override  // androidx.glance.session.f
    public String getKeyParam() {
        return f.super.getKeyParam();
    }

    @Override  // androidx.glance.session.f
    public Object runWithLock(p p0, d d0) {
        b b2;
        Throwable throwable1;
        Object object2;
        SessionManagerImpl sessionManagerImpl0;
        b b0;
        androidx.glance.session.SessionManagerImpl.runWithLock.1 sessionManagerImpl$runWithLock$10;
        if(d0 instanceof androidx.glance.session.SessionManagerImpl.runWithLock.1) {
            sessionManagerImpl$runWithLock$10 = (androidx.glance.session.SessionManagerImpl.runWithLock.1)d0;
            int v = sessionManagerImpl$runWithLock$10.label;
            if((v & 0x80000000) == 0) {
                sessionManagerImpl$runWithLock$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        SessionManagerImpl.this = sessionManagerImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SessionManagerImpl.this.runWithLock(null, this);
                    }
                };
            }
            else {
                sessionManagerImpl$runWithLock$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionManagerImpl$runWithLock$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    SessionManagerImpl.this = sessionManagerImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SessionManagerImpl.this.runWithLock(null, this);
                }
            };
        }
        Object object0 = sessionManagerImpl$runWithLock$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(sessionManagerImpl$runWithLock$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                sessionManagerImpl$runWithLock$10.L$0 = this;
                sessionManagerImpl$runWithLock$10.L$1 = p0;
                b0 = this.b;
                sessionManagerImpl$runWithLock$10.L$2 = b0;
                sessionManagerImpl$runWithLock$10.label = 1;
                if(b0.lock(null, sessionManagerImpl$runWithLock$10) == object1) {
                    return object1;
                }
                sessionManagerImpl0 = this;
                goto label_29;
            }
            case 1: {
                b b1 = (b)sessionManagerImpl$runWithLock$10.L$2;
                p p1 = (p)sessionManagerImpl$runWithLock$10.L$1;
                sessionManagerImpl0 = (SessionManagerImpl)sessionManagerImpl$runWithLock$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                p0 = p1;
                try {
                label_29:
                    sessionManagerImpl$runWithLock$10.L$0 = b0;
                    sessionManagerImpl$runWithLock$10.L$1 = null;
                    sessionManagerImpl$runWithLock$10.L$2 = null;
                    sessionManagerImpl$runWithLock$10.label = 2;
                    object2 = p0.invoke(sessionManagerImpl0.c, sessionManagerImpl$runWithLock$10);
                }
                catch(Throwable throwable0) {
                    throwable1 = throwable0;
                    b2 = b0;
                    b2.unlock(null);
                    throw throwable1;
                }
                if(object2 == object1) {
                    return object1;
                }
                object0 = object2;
                b2 = b0;
                break;
            }
            case 2: {
                b2 = (b)sessionManagerImpl$runWithLock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
                b2.unlock(null);
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        return object0;
    }
}

