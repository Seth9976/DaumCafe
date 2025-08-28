package com.google.firebase.sessions;

import A5.i;
import U7.p;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.k;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.c;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.Collection;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

public final class FirebaseSessions {
    public static final o Companion;
    public final i a;
    public final SessionsSettings b;

    static {
        FirebaseSessions.Companion = new o(null);
    }

    public FirebaseSessions(i i0, SessionsSettings sessionsSettings0, m m0) {
        A.checkNotNullParameter(i0, "firebaseApp");
        A.checkNotNullParameter(sessionsSettings0, "settings");
        A.checkNotNullParameter(m0, "backgroundDispatcher");
        super();
        this.a = i0;
        this.b = sessionsSettings0;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        Context context0 = i0.getApplicationContext().getApplicationContext();
        if(context0 instanceof Application) {
            ((Application)context0).registerActivityLifecycleCallbacks(V.INSTANCE);
            l.launch$default(W.CoroutineScope(m0), null, null, new p(m0, null) {
                final m $backgroundDispatcher;
                int label;

                {
                    FirebaseSessions.this = firebaseSessions0;
                    this.$backgroundDispatcher = m0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.google.firebase.sessions.FirebaseSessions.1(FirebaseSessions.this, this.$backgroundDispatcher, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                }

                public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                    return ((com.google.firebase.sessions.FirebaseSessions.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            object0 = FirebaseSessionsDependencies.INSTANCE.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_9;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                        label_9:
                            Iterable iterable0 = ((Map)object0).values();
                            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                                for(Object object2: iterable0) {
                                    if(!((k)(((c)object2))).isDataCollectionEnabled()) {
                                        continue;
                                    }
                                    this.label = 2;
                                    if(FirebaseSessions.access$getSettings$p(FirebaseSessions.this).updateSettings(this) == object1) {
                                        return object1;
                                    }
                                    goto label_21;
                                }
                            }
                            Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events.");
                            return L.INSTANCE;
                        }
                        case 2: {
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    r.throwOnFailure(object0);
                label_21:
                    if(!FirebaseSessions.access$getSettings$p(FirebaseSessions.this).getSessionsEnabled()) {
                        Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events.");
                        return L.INSTANCE;
                    }
                    N n0 = new N(this.$backgroundDispatcher);
                    n0.bindToService();
                    V.INSTANCE.setLifecycleClient(n0);
                    FirebaseSessions.access$getFirebaseApp$p(FirebaseSessions.this).addLifecycleEventListener(new n());  // 初始化器: Ljava/lang/Object;-><init>()V
                    return L.INSTANCE;
                }

                private static final void invokeSuspend$lambda-1(String s, A5.p p0) {
                    Log.w("FirebaseSessions", "FirebaseApp instance deleted. Sessions library will stop collecting data.");
                    V.INSTANCE.setLifecycleClient(null);
                }
            }, 3, null);
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + context0.getClass() + '.');
    }

    public static final i access$getFirebaseApp$p(FirebaseSessions firebaseSessions0) {
        return firebaseSessions0.a;
    }

    public static final SessionsSettings access$getSettings$p(FirebaseSessions firebaseSessions0) {
        return firebaseSessions0.b;
    }
}

