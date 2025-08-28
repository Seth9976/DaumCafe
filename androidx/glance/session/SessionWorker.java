package androidx.glance.session;

import U7.l;
import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.j0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\f\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u000B\u001A\u00020\n8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0014\u0010\u0015R*\u0010 \u001A\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000E¢\u0006\u0018\n\u0004\b\u0019\u0010\u001A\u0012\u0004\b\u001F\u0010\u0017\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001E¨\u0006#"}, d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Landroidx/glance/session/f;", "sessionManager", "Landroidx/glance/session/p;", "timeouts", "Lkotlinx/coroutines/L;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Landroidx/glance/session/f;Landroidx/glance/session/p;Lkotlinx/coroutines/L;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/w;", "doWork", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "e", "Lkotlinx/coroutines/L;", "getCoroutineContext", "()Lkotlinx/coroutines/L;", "getCoroutineContext$annotations", "()V", "Lkotlinx/coroutines/N0;", "g", "Lkotlinx/coroutines/N0;", "getEffectJob$glance_release", "()Lkotlinx/coroutines/N0;", "setEffectJob$glance_release", "(Lkotlinx/coroutines/N0;)V", "getEffectJob$glance_release$annotations", "effectJob", "Companion", "androidx/glance/session/j", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SessionWorker extends CoroutineWorker {
    public static final int $stable = 0;
    public static final j Companion = null;
    public static final boolean DEBUG = false;
    public static final String TAG = "GlanceSessionWorker";
    public static final String TimeoutExitReason = "TIMEOUT_EXIT_REASON";
    public final WorkerParameters b;
    public final f c;
    public final p d;
    public final L e;
    public final String f;
    public N0 g;

    static {
        SessionWorker.Companion = new j(null);
        SessionWorker.$stable = 8;
    }

    public SessionWorker(Context context0, WorkerParameters workerParameters0) {
        this(context0, workerParameters0, h.getGlanceSessionManager(), null, null, 24, null);
    }

    public SessionWorker(Context context0, WorkerParameters workerParameters0, f f0, p p0, L l0) {
        super(context0, workerParameters0);
        this.b = workerParameters0;
        this.c = f0;
        this.d = p0;
        this.e = l0;
        String s = this.getInputData().getString(((SessionManagerImpl)f0).getKeyParam());
        if(s == null) {
            throw new IllegalStateException("SessionWorker must be started with a key");
        }
        this.f = s;
    }

    public SessionWorker(Context context0, WorkerParameters workerParameters0, f f0, p p0, L l0, int v, s s0) {
        f f1 = (v & 4) == 0 ? f0 : h.getGlanceSessionManager();
        p p1 = (v & 8) == 0 ? p0 : new p(0L, 0L, 0L, null, 15, null);
        L l1 = (v & 16) == 0 ? l0 : j0.getMain();
        this(context0, workerParameters0, f1, p1, l1);
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        androidx.glance.session.SessionWorker.doWork.1 sessionWorker$doWork$10;
        if(d0 instanceof androidx.glance.session.SessionWorker.doWork.1) {
            sessionWorker$doWork$10 = (androidx.glance.session.SessionWorker.doWork.1)d0;
            int v = sessionWorker$doWork$10.label;
            if((v & 0x80000000) == 0) {
                sessionWorker$doWork$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        SessionWorker.this = sessionWorker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SessionWorker.this.doWork(this);
                    }
                };
            }
            else {
                sessionWorker$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionWorker$doWork$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    SessionWorker.this = sessionWorker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SessionWorker.this.doWork(this);
                }
            };
        }
        Object object0 = sessionWorker$doWork$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(sessionWorker$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.glance.session.SessionWorker.doWork.2 sessionWorker$doWork$20 = new U7.p(null) {
                    private Object L$0;
                    int label;

                    {
                        SessionWorker.this = sessionWorker0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.glance.session.SessionWorker.doWork.2(SessionWorker.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(q q0, d d0) {
                        return ((androidx.glance.session.SessionWorker.doWork.2)this.create(q0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((q)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                q q0 = (q)this.L$0;
                                androidx.glance.session.SessionWorker.doWork.2.1 sessionWorker$doWork$2$10 = new l(SessionWorker.this, null) {
                                    final q $$this$withTimerOrNull;
                                    int label;

                                    {
                                        this.$$this$withTimerOrNull = q0;
                                        SessionWorker.this = sessionWorker0;
                                        super(1, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(d d0) {
                                        return new androidx.glance.session.SessionWorker.doWork.2.1(this.$$this$withTimerOrNull, SessionWorker.this, d0);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        return this.invoke(((d)object0));
                                    }

                                    public final Object invoke(d d0) {
                                        return ((androidx.glance.session.SessionWorker.doWork.2.1)this.create(d0)).invokeSuspend(kotlin.L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        long v = SessionWorker.this.d.getIdleTimeout-UwyO8pc();
                                        this.$$this$withTimerOrNull.startTimer-LRDsOJo(v);
                                        return kotlin.L.INSTANCE;
                                    }
                                };
                                androidx.glance.session.SessionWorker.doWork.2.2 sessionWorker$doWork$2$20 = new l(q0, null) {
                                    final q $$this$withTimerOrNull;
                                    Object L$0;
                                    int label;

                                    {
                                        SessionWorker.this = sessionWorker0;
                                        this.$$this$withTimerOrNull = q0;
                                        super(1, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(d d0) {
                                        return new androidx.glance.session.SessionWorker.doWork.2.2(SessionWorker.this, this.$$this$withTimerOrNull, d0);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        return this.invoke(((d)object0));
                                    }

                                    public final Object invoke(d d0) {
                                        return ((androidx.glance.session.SessionWorker.doWork.2.2)this.create(d0)).invokeSuspend(kotlin.L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Throwable throwable0;
                                        Session session0;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                androidx.glance.session.SessionWorker.doWork.2.2.session.1 sessionWorker$doWork$2$2$session$10 = new U7.p(null) {
                                                    private Object L$0;
                                                    int label;

                                                    {
                                                        SessionWorker.this = sessionWorker0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        d d1 = new androidx.glance.session.SessionWorker.doWork.2.2.session.1(SessionWorker.this, d0);
                                                        d1.L$0 = object0;
                                                        return d1;
                                                    }

                                                    public final Object invoke(i i0, d d0) {
                                                        return ((androidx.glance.session.SessionWorker.doWork.2.2.session.1)this.create(i0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((i)object0), ((d)object1));
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        if(this.label != 0) {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                        r.throwOnFailure(object0);
                                                        return ((SessionManagerImpl.scope.1)(((i)this.L$0))).getSession(SessionWorker.this.f);
                                                    }
                                                };
                                                this.label = 1;
                                                object0 = ((SessionManagerImpl)SessionWorker.this.c).runWithLock(sessionWorker$doWork$2$2$session$10, this);
                                                if(object0 == object1) {
                                                    return object1;
                                                }
                                                break;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            case 2: {
                                                session0 = (Session)this.L$0;
                                                try {
                                                    r.throwOnFailure(object0);
                                                    goto label_39;
                                                }
                                                catch(Throwable throwable1) {
                                                    goto label_31;
                                                }
                                            }
                                            case 3: {
                                                r.throwOnFailure(object0);
                                                return w.success();
                                            }
                                            case 4: {
                                                throwable0 = (Throwable)this.L$0;
                                                r.throwOnFailure(object0);
                                                throw throwable0;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        session0 = (Session)object0;
                                        if(session0 == null) {
                                            if(SessionWorker.this.b.getRunAttemptCount() == 0) {
                                                throw new IllegalStateException(("No session available for key " + SessionWorker.this.f).toString());
                                            }
                                            Log.w("GlanceSessionWorker", "SessionWorker attempted restart but Session is not available for " + SessionWorker.this.f);
                                            return w.success();
                                        }
                                        try {
                                            androidx.glance.session.SessionWorker.doWork.2.2.1 sessionWorker$doWork$2$2$10 = new U7.a() {
                                                {
                                                    SessionWorker.this = sessionWorker0;
                                                    super(0);
                                                }

                                                @Override  // U7.a
                                                public Object invoke() {
                                                    return this.invoke();
                                                }

                                                public final N0 invoke() {
                                                    N0 n00 = Q0.Job$default(null, 1, null);
                                                    SessionWorker.this.setEffectJob$glance_release(n00);
                                                    return n00;
                                                }
                                            };
                                            this.L$0 = session0;
                                            this.label = 2;
                                            if(SessionWorkerKt.access$runSession(this.$$this$withTimerOrNull, SessionWorker.this.getApplicationContext(), session0, SessionWorker.this.d, sessionWorker$doWork$2$2$10, this) == object1) {
                                                return object1;
                                            }
                                        }
                                        catch(Throwable throwable1) {
                                        label_31:
                                            androidx.glance.session.SessionWorker.doWork.2.2.2 sessionWorker$doWork$2$2$20 = new U7.p(session0, null) {
                                                final Session $session;
                                                int label;

                                                {
                                                    SessionWorker.this = sessionWorker0;
                                                    this.$session = session0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.glance.session.SessionWorker.doWork.2.2.2(SessionWorker.this, this.$session, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.glance.session.SessionWorker.doWork.2.2.2)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            androidx.glance.session.SessionWorker.doWork.2.2.2.1 sessionWorker$doWork$2$2$2$10 = new U7.p(null) {
                                                                final Session $session;
                                                                private Object L$0;
                                                                int label;

                                                                {
                                                                    this.$session = session0;
                                                                    super(2, d0);
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final d create(Object object0, d d0) {
                                                                    d d1 = new androidx.glance.session.SessionWorker.doWork.2.2.2.1(this.$session, d0);
                                                                    d1.L$0 = object0;
                                                                    return d1;
                                                                }

                                                                public final Object invoke(i i0, d d0) {
                                                                    return ((androidx.glance.session.SessionWorker.doWork.2.2.2.1)this.create(i0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                                                }

                                                                @Override  // U7.p
                                                                public Object invoke(Object object0, Object object1) {
                                                                    return this.invoke(((i)object0), ((d)object1));
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object object0) {
                                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                                    switch(this.label) {
                                                                        case 0: {
                                                                            r.throwOnFailure(object0);
                                                                            this.label = 1;
                                                                            return ((SessionManagerImpl.scope.1)(((i)this.L$0))).closeSession(this.$session.getKey(), this) == object1 ? object1 : kotlin.L.INSTANCE;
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
                                                            };
                                                            this.label = 1;
                                                            return ((SessionManagerImpl)SessionWorker.this.c).runWithLock(sessionWorker$doWork$2$2$2$10, this) == object1 ? object1 : kotlin.L.INSTANCE;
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
                                            };
                                            this.L$0 = throwable1;
                                            this.label = 4;
                                            if(kotlinx.coroutines.j.withContext(e1.INSTANCE, sessionWorker$doWork$2$2$20, this) == object1) {
                                                return object1;
                                            }
                                            throwable0 = throwable1;
                                            throw throwable0;
                                        }
                                    label_39:
                                        androidx.glance.session.SessionWorker.doWork.2.2.2 sessionWorker$doWork$2$2$21 = new U7.p(session0, null) {
                                            final Session $session;
                                            int label;

                                            {
                                                SessionWorker.this = sessionWorker0;
                                                this.$session = session0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.glance.session.SessionWorker.doWork.2.2.2(SessionWorker.this, this.$session, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.glance.session.SessionWorker.doWork.2.2.2)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        androidx.glance.session.SessionWorker.doWork.2.2.2.1 sessionWorker$doWork$2$2$2$10 = new U7.p(null) {
                                                            final Session $session;
                                                            private Object L$0;
                                                            int label;

                                                            {
                                                                this.$session = session0;
                                                                super(2, d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final d create(Object object0, d d0) {
                                                                d d1 = new androidx.glance.session.SessionWorker.doWork.2.2.2.1(this.$session, d0);
                                                                d1.L$0 = object0;
                                                                return d1;
                                                            }

                                                            public final Object invoke(i i0, d d0) {
                                                                return ((androidx.glance.session.SessionWorker.doWork.2.2.2.1)this.create(i0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                return this.invoke(((i)object0), ((d)object1));
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final Object invokeSuspend(Object object0) {
                                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                                switch(this.label) {
                                                                    case 0: {
                                                                        r.throwOnFailure(object0);
                                                                        this.label = 1;
                                                                        return ((SessionManagerImpl.scope.1)(((i)this.L$0))).closeSession(this.$session.getKey(), this) == object1 ? object1 : kotlin.L.INSTANCE;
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
                                                        };
                                                        this.label = 1;
                                                        return ((SessionManagerImpl)SessionWorker.this.c).runWithLock(sessionWorker$doWork$2$2$2$10, this) == object1 ? object1 : kotlin.L.INSTANCE;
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
                                        };
                                        this.L$0 = null;
                                        this.label = 3;
                                        return kotlinx.coroutines.j.withContext(e1.INSTANCE, sessionWorker$doWork$2$2$21, this) == object1 ? object1 : w.success();
                                    }
                                };
                                this.label = 1;
                                object0 = IdleEventBroadcastReceiverKt.observeIdleEvents(SessionWorker.this.getApplicationContext(), sessionWorker$doWork$2$10, sessionWorker$doWork$2$20, this);
                                return object0 == object1 ? object1 : object0;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return object0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                sessionWorker$doWork$10.label = 1;
                object0 = TimerScopeKt.withTimerOrNull(this.d.getTimeSource(), sessionWorker$doWork$20, sessionWorker$doWork$10);
                if(object0 == object1) {
                    return object1;
                }
                return ((w)object0) == null ? w.success(new androidx.work.l().putBoolean("TIMEOUT_EXIT_REASON", true).build()) : ((w)object0);
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((w)object0) == null ? w.success(new androidx.work.l().putBoolean("TIMEOUT_EXIT_REASON", true).build()) : ((w)object0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // androidx.work.CoroutineWorker
    public L getCoroutineContext() {
        return this.e;
    }

    @Override  // androidx.work.CoroutineWorker
    @kotlin.f
    public static void getCoroutineContext$annotations() {
    }

    public final N0 getEffectJob$glance_release() {
        return this.g;
    }

    public static void getEffectJob$glance_release$annotations() {
    }

    public final void setEffectJob$glance_release(N0 n00) {
        this.g = n00;
    }
}

