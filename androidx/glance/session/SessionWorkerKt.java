package androidx.glance.session;

import U7.a;
import android.content.Context;
import androidx.compose.runtime.A;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.u;
import androidx.glance.b;
import androidx.glance.s;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.N;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

public abstract class SessionWorkerKt {
    public static final Object a(q q0, Context context0, Session session0, p p0, a a0, d d0) {
        Recomposer recomposer2;
        InteractiveFrameClock interactiveFrameClock1;
        u u2;
        p p2;
        N0 n03;
        d d1;
        Recomposer recomposer1;
        u u1;
        SessionWorkerKt.runSession.1 sessionWorkerKt$runSession$10;
        q q1 = q0;
        Context context1 = context0;
        Session session1 = session0;
        if(d0 instanceof SessionWorkerKt.runSession.1) {
            sessionWorkerKt$runSession$10 = (SessionWorkerKt.runSession.1)d0;
            int v = sessionWorkerKt$runSession$10.label;
            if((v & 0x80000000) == 0) {
                sessionWorkerKt$runSession$10 = new SessionWorkerKt.runSession.1(d0);
            }
            else {
                sessionWorkerKt$runSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionWorkerKt$runSession$10 = new SessionWorkerKt.runSession.1(d0);
        }
        Object object0 = sessionWorkerKt$runSession$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(sessionWorkerKt$runSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                InteractiveFrameClock interactiveFrameClock0 = new InteractiveFrameClock(q0, 0, 0, 0L, null, 30, null);
                N0 n00 = l.launch$default(q0, null, null, new SessionWorkerKt.runSession.snapshotMonitor.1(null), 3, null);
                s s0 = session0.createRootEmittable();
                P p1 = f0.MutableStateFlow(O7.a.boxBoolean(false));
                k k0 = new k(N.Key, q1, session1, context1);
                N0 n01 = (N0)a0.invoke();
                N0 n02 = (N0)q0.getCoroutineContext().get(N0.Key);
                if(n02 != null) {
                    n02.invokeOnCompletion(new SessionWorkerKt.runSession.effectCoroutineContext.1.1(n01));
                }
                Recomposer recomposer0 = new Recomposer(q0.getCoroutineContext().plus(n01).plus(k0));
                u u0 = A.Composition(new b(s0), recomposer0);
                u1 = u0;
                try {
                    l.launch$default(q0, interactiveFrameClock0, null, new SessionWorkerKt.runSession.3(u0, session0, context0, recomposer0, q0, null), 2, null);
                }
                catch(Throwable throwable0) {
                    recomposer1 = recomposer0;
                    d1 = interactiveFrameClock0;
                    n03 = n00;
                    u2 = u1;
                    interactiveFrameClock1 = d1;
                    recomposer2 = recomposer1;
                    goto label_104;
                }
                try {
                    l.launch$default(q0, null, null, new SessionWorkerKt.runSession.4(recomposer0, session0, p1, context0, s0, q0, p0, null), 3, null);
                    recomposer1 = recomposer0;
                    d1 = interactiveFrameClock0;
                    n03 = n00;
                    SessionWorkerKt.runSession.5 sessionWorkerKt$runSession$50 = new SessionWorkerKt.runSession.5(null);
                    sessionWorkerKt$runSession$10.L$0 = q1;
                    sessionWorkerKt$runSession$10.L$1 = context1;
                    sessionWorkerKt$runSession$10.L$2 = session1;
                    p2 = p0;
                    sessionWorkerKt$runSession$10.L$3 = p2;
                    d1 = interactiveFrameClock0;
                    sessionWorkerKt$runSession$10.L$4 = d1;
                    n03 = n00;
                    sessionWorkerKt$runSession$10.L$5 = n03;
                    recomposer1 = recomposer0;
                    sessionWorkerKt$runSession$10.L$6 = recomposer1;
                    sessionWorkerKt$runSession$10.L$7 = u1;
                    sessionWorkerKt$runSession$10.label = 1;
                    if(j.first(p1, sessionWorkerKt$runSession$50, sessionWorkerKt$runSession$10) == object1) {
                        return object1;
                    }
                    interactiveFrameClock1 = d1;
                    recomposer2 = recomposer1;
                    goto label_79;
                }
                catch(Throwable throwable0) {
                }
                u2 = u1;
                interactiveFrameClock1 = d1;
                recomposer2 = recomposer1;
                goto label_104;
            }
            case 1: {
                u2 = (u)sessionWorkerKt$runSession$10.L$7;
                recomposer2 = (Recomposer)sessionWorkerKt$runSession$10.L$6;
                n03 = (N0)sessionWorkerKt$runSession$10.L$5;
                interactiveFrameClock1 = (InteractiveFrameClock)sessionWorkerKt$runSession$10.L$4;
                p p3 = (p)sessionWorkerKt$runSession$10.L$3;
                Session session2 = (Session)sessionWorkerKt$runSession$10.L$2;
                Context context2 = (Context)sessionWorkerKt$runSession$10.L$1;
                q q2 = (q)sessionWorkerKt$runSession$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    u1 = u2;
                    session1 = session2;
                    context1 = context2;
                    p2 = p3;
                    q1 = q2;
                }
                catch(Throwable throwable0) {
                    goto label_104;
                }
                try {
                label_79:
                    SessionWorkerKt.runSession.6 sessionWorkerKt$runSession$60 = new SessionWorkerKt.runSession.6(q1, p2, session1, interactiveFrameClock1);
                    sessionWorkerKt$runSession$10.L$0 = interactiveFrameClock1;
                    sessionWorkerKt$runSession$10.L$1 = n03;
                    sessionWorkerKt$runSession$10.L$2 = recomposer2;
                    sessionWorkerKt$runSession$10.L$3 = u1;
                    sessionWorkerKt$runSession$10.L$4 = null;
                    sessionWorkerKt$runSession$10.L$5 = null;
                    sessionWorkerKt$runSession$10.L$6 = null;
                    sessionWorkerKt$runSession$10.L$7 = null;
                    sessionWorkerKt$runSession$10.label = 2;
                    if(session1.receiveEvents(context1, sessionWorkerKt$runSession$60, sessionWorkerKt$runSession$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    u2 = u1;
                    goto label_104;
                }
                u2 = u1;
                break;
            }
            case 2: {
                u2 = (u)sessionWorkerKt$runSession$10.L$3;
                recomposer2 = (Recomposer)sessionWorkerKt$runSession$10.L$2;
                n03 = (N0)sessionWorkerKt$runSession$10.L$1;
                interactiveFrameClock1 = (InteractiveFrameClock)sessionWorkerKt$runSession$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
            label_104:
                u2.dispose();
                interactiveFrameClock1.stopInteractive();
                L0.cancel$default(n03, null, 1, null);
                recomposer2.cancel();
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        u2.dispose();
        interactiveFrameClock1.stopInteractive();
        L0.cancel$default(n03, null, 1, null);
        recomposer2.cancel();
        return L.INSTANCE;
    }

    public static final Object access$runSession(q q0, Context context0, Session session0, p p0, a a0, d d0) {
        return SessionWorkerKt.a(q0, context0, session0, p0, a0, d0);
    }

    public static final Object runSession(Session session0, Context context0, d d0) {
        Object object0 = TimerScopeKt.noopTimer(new U7.p(context0, session0, null) {
            final Context $context;
            final Session $this_runSession;
            private Object L$0;
            int label;

            {
                this.$context = context0;
                this.$this_runSession = session0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.session.SessionWorkerKt.runSession.8(this.$context, this.$this_runSession, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(q q0, d d0) {
                return ((androidx.glance.session.SessionWorkerKt.runSession.8)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((q)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        q q0 = (q)this.L$0;
                        p p0 = new p(0L, 0L, 0L, null, 15, null);
                        this.label = 1;
                        return SessionWorkerKt.a(q0, this.$context, this.$this_runSession, p0, SessionWorkerKt.runSession.2.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

