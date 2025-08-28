package com.google.firebase.sessions;

import A5.i;
import N4.j;
import U7.p;
import android.util.Log;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.settings.SessionsSettings;
import d6.f;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.tasks.TasksKt;

public final class SessionFirelogPublisherImpl implements F {
    public static final G Companion;
    public final i a;
    public final f b;
    public final SessionsSettings c;
    public final m d;
    public final kotlin.coroutines.m e;
    public static final double f;

    static {
        SessionFirelogPublisherImpl.Companion = new G(null);
        SessionFirelogPublisherImpl.f = Math.random();
    }

    public SessionFirelogPublisherImpl(i i0, f f0, SessionsSettings sessionsSettings0, m m0, kotlin.coroutines.m m1) {
        A.checkNotNullParameter(i0, "firebaseApp");
        A.checkNotNullParameter(f0, "firebaseInstallations");
        A.checkNotNullParameter(sessionsSettings0, "sessionSettings");
        A.checkNotNullParameter(m0, "eventGDTLogger");
        A.checkNotNullParameter(m1, "backgroundDispatcher");
        super();
        this.a = i0;
        this.b = f0;
        this.c = sessionsSettings0;
        this.d = m0;
        this.e = m1;
    }

    public static final void access$attemptLoggingSessionEvent(SessionFirelogPublisherImpl sessionFirelogPublisherImpl0, C c0) {
        sessionFirelogPublisherImpl0.getClass();
        try {
            ((l)sessionFirelogPublisherImpl0.d).log(c0);
            Log.d("SessionFirelogPublisher", "Successfully logged Session Start event: " + c0.getSessionData().getSessionId());
        }
        catch(RuntimeException runtimeException0) {
            Log.e("SessionFirelogPublisher", "Error logging Session Start event to DataTransport: ", runtimeException0);
        }
    }

    public static final Object access$getFirebaseInstallationId(SessionFirelogPublisherImpl sessionFirelogPublisherImpl0, d d0) {
        SessionFirelogPublisherImpl.getFirebaseInstallationId.1 sessionFirelogPublisherImpl$getFirebaseInstallationId$10;
        sessionFirelogPublisherImpl0.getClass();
        if(d0 instanceof SessionFirelogPublisherImpl.getFirebaseInstallationId.1) {
            sessionFirelogPublisherImpl$getFirebaseInstallationId$10 = (SessionFirelogPublisherImpl.getFirebaseInstallationId.1)d0;
            int v = sessionFirelogPublisherImpl$getFirebaseInstallationId$10.label;
            if((v & 0x80000000) == 0) {
                sessionFirelogPublisherImpl$getFirebaseInstallationId$10 = new SessionFirelogPublisherImpl.getFirebaseInstallationId.1(sessionFirelogPublisherImpl0, d0);
            }
            else {
                sessionFirelogPublisherImpl$getFirebaseInstallationId$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionFirelogPublisherImpl$getFirebaseInstallationId$10 = new SessionFirelogPublisherImpl.getFirebaseInstallationId.1(sessionFirelogPublisherImpl0, d0);
        }
        Object object0 = sessionFirelogPublisherImpl$getFirebaseInstallationId$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(sessionFirelogPublisherImpl$getFirebaseInstallationId$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    j j0 = ((com.google.firebase.installations.a)sessionFirelogPublisherImpl0.b).getId();
                    A.checkNotNullExpressionValue(j0, "firebaseInstallations.id");
                    sessionFirelogPublisherImpl$getFirebaseInstallationId$10.label = 1;
                    object0 = TasksKt.await(j0, sessionFirelogPublisherImpl$getFirebaseInstallationId$10);
                    if(object0 == object1) {
                        return object1;
                    label_21:
                        r.throwOnFailure(object0);
                    }
                    return (String)object0;
                }
                catch(Exception exception0) {
                    break;
                }
            }
            case 1: {
                goto label_21;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Log.e("SessionFirelogPublisher", "Error getting Firebase Installation ID. Using an empty ID", exception0);
        return "";
    }

    public static final Object access$shouldLogSession(SessionFirelogPublisherImpl sessionFirelogPublisherImpl0, d d0) {
        SessionFirelogPublisherImpl.shouldLogSession.1 sessionFirelogPublisherImpl$shouldLogSession$10;
        sessionFirelogPublisherImpl0.getClass();
        if(d0 instanceof SessionFirelogPublisherImpl.shouldLogSession.1) {
            sessionFirelogPublisherImpl$shouldLogSession$10 = (SessionFirelogPublisherImpl.shouldLogSession.1)d0;
            int v = sessionFirelogPublisherImpl$shouldLogSession$10.label;
            if((v & 0x80000000) == 0) {
                sessionFirelogPublisherImpl$shouldLogSession$10 = new SessionFirelogPublisherImpl.shouldLogSession.1(sessionFirelogPublisherImpl0, d0);
            }
            else {
                sessionFirelogPublisherImpl$shouldLogSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionFirelogPublisherImpl$shouldLogSession$10 = new SessionFirelogPublisherImpl.shouldLogSession.1(sessionFirelogPublisherImpl0, d0);
        }
        Object object0 = sessionFirelogPublisherImpl$shouldLogSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(sessionFirelogPublisherImpl$shouldLogSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Log.d("SessionFirelogPublisher", "Data Collection is enabled for at least one Subscriber");
                sessionFirelogPublisherImpl$shouldLogSession$10.L$0 = sessionFirelogPublisherImpl0;
                sessionFirelogPublisherImpl$shouldLogSession$10.label = 1;
                if(sessionFirelogPublisherImpl0.c.updateSettings(sessionFirelogPublisherImpl$shouldLogSession$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                sessionFirelogPublisherImpl0 = (SessionFirelogPublisherImpl)sessionFirelogPublisherImpl$shouldLogSession$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!sessionFirelogPublisherImpl0.c.getSessionsEnabled()) {
            Log.d("SessionFirelogPublisher", "Sessions SDK disabled. Events will not be sent.");
            return O7.a.boxBoolean(false);
        }
        double f = sessionFirelogPublisherImpl0.c.getSamplingRate();
        if(SessionFirelogPublisherImpl.f <= f) {
            return O7.a.boxBoolean(true);
        }
        Log.d("SessionFirelogPublisher", "Sessions SDK has dropped this session due to sampling.");
        return O7.a.boxBoolean(false);
    }

    @Override  // com.google.firebase.sessions.F
    public void logSession(B b0) {
        A.checkNotNullParameter(b0, "sessionDetails");
        kotlinx.coroutines.l.launch$default(W.CoroutineScope(this.e), null, null, new p(b0, null) {
            final B $sessionDetails;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            {
                SessionFirelogPublisherImpl.this = sessionFirelogPublisherImpl0;
                this.$sessionDetails = b0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.google.firebase.sessions.SessionFirelogPublisherImpl.logSession.1(SessionFirelogPublisherImpl.this, this.$sessionDetails, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.google.firebase.sessions.SessionFirelogPublisherImpl.logSession.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                SessionsSettings sessionsSettings1;
                D d1;
                B b1;
                SessionFirelogPublisherImpl sessionFirelogPublisherImpl1;
                i i0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = SessionFirelogPublisherImpl.access$shouldLogSession(SessionFirelogPublisherImpl.this, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_9;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_9:
                        if(((Boolean)object0).booleanValue()) {
                            SessionFirelogPublisherImpl sessionFirelogPublisherImpl0 = SessionFirelogPublisherImpl.this;
                            D d0 = D.INSTANCE;
                            i0 = sessionFirelogPublisherImpl0.a;
                            B b0 = this.$sessionDetails;
                            SessionsSettings sessionsSettings0 = SessionFirelogPublisherImpl.this.c;
                            this.L$0 = sessionFirelogPublisherImpl0;
                            this.L$1 = d0;
                            this.L$2 = i0;
                            this.L$3 = b0;
                            this.L$4 = sessionsSettings0;
                            this.label = 2;
                            Object object2 = FirebaseSessionsDependencies.INSTANCE.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                            if(object2 == object1) {
                                return object1;
                            }
                            sessionFirelogPublisherImpl1 = sessionFirelogPublisherImpl0;
                            object0 = object2;
                            b1 = b0;
                            d1 = d0;
                            sessionsSettings1 = sessionsSettings0;
                            goto label_36;
                        }
                        break;
                    }
                    case 2: {
                        sessionsSettings1 = (SessionsSettings)this.L$4;
                        b1 = (B)this.L$3;
                        i0 = (i)this.L$2;
                        d1 = (D)this.L$1;
                        sessionFirelogPublisherImpl1 = (SessionFirelogPublisherImpl)this.L$0;
                        r.throwOnFailure(object0);
                    label_36:
                        this.L$0 = sessionFirelogPublisherImpl1;
                        this.L$1 = d1;
                        this.L$2 = i0;
                        this.L$3 = b1;
                        this.L$4 = sessionsSettings1;
                        this.L$5 = (Map)object0;
                        this.label = 3;
                        Object object3 = SessionFirelogPublisherImpl.access$getFirebaseInstallationId(SessionFirelogPublisherImpl.this, this);
                        if(object3 == object1) {
                            return object1;
                        }
                        A.checkNotNullExpressionValue(object3, "getFirebaseInstallationId()");
                        SessionFirelogPublisherImpl.access$attemptLoggingSessionEvent(sessionFirelogPublisherImpl1, d1.buildSession(i0, b1, sessionsSettings1, ((Map)object0), ((String)object3)));
                        return L.INSTANCE;
                    }
                    case 3: {
                        Map map0 = (Map)this.L$5;
                        SessionsSettings sessionsSettings2 = (SessionsSettings)this.L$4;
                        B b2 = (B)this.L$3;
                        i i1 = (i)this.L$2;
                        D d2 = (D)this.L$1;
                        SessionFirelogPublisherImpl sessionFirelogPublisherImpl2 = (SessionFirelogPublisherImpl)this.L$0;
                        r.throwOnFailure(object0);
                        A.checkNotNullExpressionValue(object0, "getFirebaseInstallationId()");
                        SessionFirelogPublisherImpl.access$attemptLoggingSessionEvent(sessionFirelogPublisherImpl2, d2.buildSession(i1, b2, sessionsSettings2, map0, ((String)object0)));
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

