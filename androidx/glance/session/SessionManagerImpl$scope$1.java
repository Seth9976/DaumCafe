package androidx.glance.session;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.work.B;
import androidx.work.D;
import androidx.work.ExistingWorkPolicy;
import androidx.work.U;
import androidx.work.V;
import androidx.work.WorkInfo.State;
import androidx.work.impl.q;
import androidx.work.l;
import androidx.work.m;
import com.google.common.util.concurrent.l1;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;

public final class SessionManagerImpl.scope.1 implements i {
    public final LinkedHashMap a;
    public final SessionManagerImpl b;

    public SessionManagerImpl.scope.1(SessionManagerImpl sessionManagerImpl0) {
        super();
        this.b = sessionManagerImpl0;
        this.a = new LinkedHashMap();
    }

    @Override  // androidx.glance.session.i
    public Object closeSession(String s, d d0) {
        Session session0 = (Session)this.a.remove(s);
        if(session0 != null) {
            session0.close();
        }
        return L.INSTANCE;
    }

    @Override  // androidx.glance.session.i
    public Session getSession(String s) {
        return (Session)this.a.get(s);
    }

    @Override  // androidx.glance.session.i
    @SuppressLint({"ListIterator"})
    public Object isSessionRunning(Context context0, String s, d d0) {
        SessionManagerImpl.scope.1 sessionManagerImpl$scope$10;
        androidx.glance.session.SessionManagerImpl.scope.1.isSessionRunning.1 sessionManagerImpl$scope$1$isSessionRunning$10;
        if(d0 instanceof androidx.glance.session.SessionManagerImpl.scope.1.isSessionRunning.1) {
            sessionManagerImpl$scope$1$isSessionRunning$10 = (androidx.glance.session.SessionManagerImpl.scope.1.isSessionRunning.1)d0;
            int v = sessionManagerImpl$scope$1$isSessionRunning$10.label;
            if((v & 0x80000000) == 0) {
                sessionManagerImpl$scope$1$isSessionRunning$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        SessionManagerImpl.scope.1.this = sessionManagerImpl$scope$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SessionManagerImpl.scope.1.this.isSessionRunning(null, null, this);
                    }
                };
            }
            else {
                sessionManagerImpl$scope$1$isSessionRunning$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionManagerImpl$scope$1$isSessionRunning$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    SessionManagerImpl.scope.1.this = sessionManagerImpl$scope$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SessionManagerImpl.scope.1.this.isSessionRunning(null, null, this);
                }
            };
        }
        Object object0 = sessionManagerImpl$scope$1$isSessionRunning$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(sessionManagerImpl$scope$1$isSessionRunning$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                l1 l10 = V.getInstance(context0).getWorkInfosForUniqueWork(s);
                sessionManagerImpl$scope$1$isSessionRunning$10.L$0 = this;
                sessionManagerImpl$scope$1$isSessionRunning$10.L$1 = s;
                sessionManagerImpl$scope$1$isSessionRunning$10.label = 1;
                object0 = ListenableFutureKt.await(l10, sessionManagerImpl$scope$1$isSessionRunning$10);
                if(object0 == object1) {
                    return object1;
                }
                sessionManagerImpl$scope$10 = this;
                break;
            }
            case 1: {
                s = (String)sessionManagerImpl$scope$1$isSessionRunning$10.L$1;
                sessionManagerImpl$scope$10 = (SessionManagerImpl.scope.1)sessionManagerImpl$scope$1$isSessionRunning$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        boolean z1 = false;
        if(!(((Iterable)object0) instanceof Collection) || !((Collection)(((Iterable)object0))).isEmpty()) {
            for(Object object2: ((Iterable)object0)) {
                if(h0.listOf(new WorkInfo.State[]{WorkInfo.State.RUNNING, WorkInfo.State.ENQUEUED}).contains(((U)object2).getState())) {
                    z1 = true;
                    break;
                }
            }
        }
        Session session0 = (Session)sessionManagerImpl$scope$10.a.get(s);
        if(!(session0 == null ? false : session0.isOpen$glance_release()) || !z1) {
            z = false;
        }
        return O7.a.boxBoolean(z);
    }

    @Override  // androidx.glance.session.i
    public Object startSession(Context context0, Session session0, d d0) {
        SessionManagerImpl.scope.1 sessionManagerImpl$scope$10;
        androidx.glance.session.SessionManagerImpl.scope.1.startSession.1 sessionManagerImpl$scope$1$startSession$10;
        if(d0 instanceof androidx.glance.session.SessionManagerImpl.scope.1.startSession.1) {
            sessionManagerImpl$scope$1$startSession$10 = (androidx.glance.session.SessionManagerImpl.scope.1.startSession.1)d0;
            int v = sessionManagerImpl$scope$1$startSession$10.label;
            if((v & 0x80000000) == 0) {
                sessionManagerImpl$scope$1$startSession$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        SessionManagerImpl.scope.1.this = sessionManagerImpl$scope$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SessionManagerImpl.scope.1.this.startSession(null, null, this);
                    }
                };
            }
            else {
                sessionManagerImpl$scope$1$startSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionManagerImpl$scope$1$startSession$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    SessionManagerImpl.scope.1.this = sessionManagerImpl$scope$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SessionManagerImpl.scope.1.this.startSession(null, null, this);
                }
            };
        }
        Object object0 = sessionManagerImpl$scope$1$startSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(sessionManagerImpl$scope$1$startSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Session session1 = (Session)this.a.put(session0.getKey(), session0);
                if(session1 != null) {
                    session1.close();
                }
                B b0 = new B(SessionManagerImpl.access$getWorkerClass$p(this.b));
                new Pair[]{t.to(this.b.getKeyParam(), session0.getKey())};
                Pair pair0 = t.to(this.b.getKeyParam(), session0.getKey());
                l l0 = new l();
                l0.put(((String)pair0.getFirst()), pair0.getSecond());
                m m0 = l0.build();
                A.checkNotNullExpressionValue(m0, "dataBuilder.build()");
                D d1 = (D)((B)b0.setInputData(m0)).build();
                l1 l10 = ((q)V.getInstance(context0).enqueueUniqueWork(session0.getKey(), ExistingWorkPolicy.REPLACE, d1)).getResult();
                sessionManagerImpl$scope$1$startSession$10.L$0 = this;
                sessionManagerImpl$scope$1$startSession$10.L$1 = context0;
                sessionManagerImpl$scope$1$startSession$10.label = 1;
                if(ListenableFutureKt.await(l10, sessionManagerImpl$scope$1$startSession$10) == object1) {
                    return object1;
                }
                sessionManagerImpl$scope$10 = this;
                break;
            }
            case 1: {
                context0 = (Context)sessionManagerImpl$scope$1$startSession$10.L$1;
                sessionManagerImpl$scope$10 = (SessionManagerImpl.scope.1)sessionManagerImpl$scope$1$startSession$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        SessionManagerImpl.access$enqueueDelayedWorker(sessionManagerImpl$scope$10.b, context0);
        return L.INSTANCE;
    }
}

