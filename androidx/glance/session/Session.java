package androidx.glance.session;

import U7.l;
import U7.p;
import android.content.Context;
import android.util.Log;
import androidx.glance.s;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;

public abstract class Session {
    public static final int $stable = 8;
    public final String a;
    public final AtomicBoolean b;
    public final k c;

    public Session(String s) {
        super();
        this.a = s;
        this.b = new AtomicBoolean(true);
        this.c = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
    }

    public final Object a(Object object0, d d0) {
        Object object1 = this.c.send(object0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public final void close() {
        B.close$default(this.c, null, 1, null);
        this.b.set(false);
        this.onClosed();
    }

    public abstract s createRootEmittable();

    public final String getKey() {
        return this.a;
    }

    public final boolean isOpen$glance_release() {
        return this.b.get();
    }

    public void onClosed() {
    }

    public Object onCompositionError(Context context0, Throwable throwable0, d d0) {
        Log.e("GlanceSession", "Error running composition", throwable0);
        return L.INSTANCE;
    }

    public abstract Object processEmittableTree(Context arg1, s arg2, d arg3);

    public abstract Object processEvent(Context arg1, Object arg2, d arg3);

    public abstract p provideGlance(Context arg1);

    public final Object receiveEvents(Context context0, l l0, d d0) {
        Session session1;
        Context context1;
        m m1;
        Session session0;
        m m0;
        androidx.glance.session.Session.receiveEvents.1 session$receiveEvents$10;
        if(d0 instanceof androidx.glance.session.Session.receiveEvents.1) {
            session$receiveEvents$10 = (androidx.glance.session.Session.receiveEvents.1)d0;
            int v = session$receiveEvents$10.label;
            if((v & 0x80000000) == 0) {
                session$receiveEvents$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        Session.this = session0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Session.this.receiveEvents(null, null, this);
                    }
                };
            }
            else {
                session$receiveEvents$10.label = v ^ 0x80000000;
            }
        }
        else {
            session$receiveEvents$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    Session.this = session0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Session.this.receiveEvents(null, null, this);
                }
            };
        }
        Object object0 = session$receiveEvents$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(session$receiveEvents$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m0 = this.c.iterator();
                    session0 = this;
                    goto label_31;
                }
                catch(ClosedReceiveChannelException unused_ex) {
                    return L.INSTANCE;
                }
            }
            case 1: {
                m1 = (m)session$receiveEvents$10.L$3;
                l0 = (l)session$receiveEvents$10.L$2;
                context1 = (Context)session$receiveEvents$10.L$1;
                session1 = (Session)session$receiveEvents$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_43;
                }
                catch(ClosedReceiveChannelException unused_ex) {
                    return L.INSTANCE;
                }
            }
            case 2: {
                m m2 = (m)session$receiveEvents$10.L$3;
                l0 = (l)session$receiveEvents$10.L$2;
                context1 = (Context)session$receiveEvents$10.L$1;
                session1 = (Session)session$receiveEvents$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    do {
                        m0 = m2;
                        context0 = context1;
                        session0 = session1;
                    label_31:
                        session$receiveEvents$10.L$0 = session0;
                        session$receiveEvents$10.L$1 = context0;
                        session$receiveEvents$10.L$2 = l0;
                        session$receiveEvents$10.L$3 = m0;
                        session$receiveEvents$10.label = 1;
                        Object object2 = ((g)m0).hasNext(session$receiveEvents$10);
                        if(object2 == object1) {
                            return object1;
                        }
                        context1 = context0;
                        m1 = (g)m0;
                        object0 = object2;
                        session1 = session0;
                    label_43:
                        if(!((Boolean)object0).booleanValue()) {
                            return L.INSTANCE;
                        }
                        m2 = (g)m1;
                        Object object3 = ((g)m2).next();
                        l0.invoke(object3);
                        session$receiveEvents$10.L$0 = session1;
                        session$receiveEvents$10.L$1 = context1;
                        session$receiveEvents$10.L$2 = l0;
                        session$receiveEvents$10.L$3 = m2;
                        session$receiveEvents$10.label = 2;
                    }
                    while(session1.processEvent(context1, object3, session$receiveEvents$10) != object1);
                    break;
                }
                catch(ClosedReceiveChannelException unused_ex) {
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }
}

