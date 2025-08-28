package com.google.firebase.sessions;

import S0.b;
import U7.p;
import U7.q;
import X7.f;
import android.content.Context;
import android.util.Log;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.datastore.preferences.core.e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

public final class SessionDatastoreImpl implements w {
    public final Context a;
    public final m b;
    public final AtomicReference c;
    public final A d;
    public static final y e;
    public static final f f;

    static {
        SessionDatastoreImpl.e = new y(null);
        SessionDatastoreImpl.f = PreferenceDataStoreDelegateKt.preferencesDataStore$default(u.INSTANCE.getSESSIONS_CONFIG_NAME(), new b(SessionDatastoreImpl.Companion.dataStore.2.INSTANCE), null, null, 12, null);
    }

    public SessionDatastoreImpl(Context context0, m m0) {
        kotlin.jvm.internal.A.checkNotNullParameter(context0, "context");
        kotlin.jvm.internal.A.checkNotNullParameter(m0, "backgroundDispatcher");
        super();
        this.a = context0;
        this.b = m0;
        this.c = new AtomicReference();
        this.d = new A(j.catch(y.access$getDataStore(SessionDatastoreImpl.e, context0).getData(), new q() {
            private Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                com.google.firebase.sessions.SessionDatastoreImpl.firebaseSessionDataFlow.1 sessionDatastoreImpl$firebaseSessionDataFlow$10 = new com.google.firebase.sessions.SessionDatastoreImpl.firebaseSessionDataFlow.1(d0);
                sessionDatastoreImpl$firebaseSessionDataFlow$10.L$0 = i0;
                sessionDatastoreImpl$firebaseSessionDataFlow$10.L$1 = throwable0;
                return sessionDatastoreImpl$firebaseSessionDataFlow$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        Log.e("FirebaseSessionsRepo", "Error reading stored session data.", ((Throwable)this.L$1));
                        e e0 = androidx.datastore.preferences.core.f.createEmpty();
                        this.L$0 = null;
                        this.label = 1;
                        return i0.emit(e0, this) == object1 ? object1 : L.INSTANCE;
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
        }), this);
        l.launch$default(W.CoroutineScope(m0), null, null, new p(null) {
            int label;

            {
                SessionDatastoreImpl.this = sessionDatastoreImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.google.firebase.sessions.SessionDatastoreImpl.1(SessionDatastoreImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.google.firebase.sessions.SessionDatastoreImpl.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        x x0 = new x(SessionDatastoreImpl.this);
                        this.label = 1;
                        return SessionDatastoreImpl.access$getFirebaseSessionDataFlow$p(SessionDatastoreImpl.this).collect(x0, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    public static final h access$getFirebaseSessionDataFlow$p(SessionDatastoreImpl sessionDatastoreImpl0) {
        return sessionDatastoreImpl0.d;
    }

    public static final com.google.firebase.sessions.p access$mapSessionsData(SessionDatastoreImpl sessionDatastoreImpl0, e e0) {
        sessionDatastoreImpl0.getClass();
        return new com.google.firebase.sessions.p(((String)e0.get(z.INSTANCE.getSESSION_ID())));
    }

    @Override  // com.google.firebase.sessions.w
    public String getCurrentSessionId() {
        com.google.firebase.sessions.p p0 = (com.google.firebase.sessions.p)this.c.get();
        return p0 == null ? null : p0.getSessionId();
    }

    @Override  // com.google.firebase.sessions.w
    public void updateSessionId(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "sessionId");
        l.launch$default(W.CoroutineScope(this.b), null, null, new p(s, null) {
            final String $sessionId;
            int label;

            {
                SessionDatastoreImpl.this = sessionDatastoreImpl0;
                this.$sessionId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.google.firebase.sessions.SessionDatastoreImpl.updateSessionId.1(SessionDatastoreImpl.this, this.$sessionId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.google.firebase.sessions.SessionDatastoreImpl.updateSessionId.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.datastore.core.i i0 = y.access$getDataStore(SessionDatastoreImpl.e, SessionDatastoreImpl.this.a);
                        com.google.firebase.sessions.SessionDatastoreImpl.updateSessionId.1.1 sessionDatastoreImpl$updateSessionId$1$10 = new p(null) {
                            final String $sessionId;
                            Object L$0;
                            int label;

                            {
                                this.$sessionId = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.google.firebase.sessions.SessionDatastoreImpl.updateSessionId.1.1(this.$sessionId, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                                return ((com.google.firebase.sessions.SessionDatastoreImpl.updateSessionId.1.1)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((MutablePreferences)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                ((MutablePreferences)this.L$0).set(z.INSTANCE.getSESSION_ID(), this.$sessionId);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return PreferencesKt.edit(i0, sessionDatastoreImpl$updateSessionId$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }
}

