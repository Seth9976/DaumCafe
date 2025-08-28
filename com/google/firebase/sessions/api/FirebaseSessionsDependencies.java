package com.google.firebase.sessions.api;

import android.util.Log;
import com.google.firebase.crashlytics.internal.common.k;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class FirebaseSessionsDependencies {
    public static final FirebaseSessionsDependencies INSTANCE;
    public static final Map a;

    static {
        FirebaseSessionsDependencies.INSTANCE = new FirebaseSessionsDependencies();  // 初始化器: Ljava/lang/Object;-><init>()V
        FirebaseSessionsDependencies.a = Collections.synchronizedMap(new LinkedHashMap());
    }

    public static a a(SessionSubscriber.Name sessionSubscriber$Name0) {
        A.checkNotNullExpressionValue(FirebaseSessionsDependencies.a, "dependencies");
        Object object0 = FirebaseSessionsDependencies.a.get(sessionSubscriber$Name0);
        if(object0 == null) {
            throw new IllegalStateException("Cannot get dependency " + sessionSubscriber$Name0 + ". Dependencies should be added at class load time.");
        }
        A.checkNotNullExpressionValue(object0, "dependencies.getOrElse(s…load time.\"\n      )\n    }");
        return (a)object0;
    }

    public static final void addDependency(SessionSubscriber.Name sessionSubscriber$Name0) {
        A.checkNotNullParameter(sessionSubscriber$Name0, "subscriberName");
        if(sessionSubscriber$Name0 == SessionSubscriber.Name.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map map0 = FirebaseSessionsDependencies.a;
        if(map0.containsKey(sessionSubscriber$Name0)) {
            Log.d("SessionsDependencies", "Dependency " + sessionSubscriber$Name0 + " already added.");
            return;
        }
        A.checkNotNullExpressionValue(map0, "dependencies");
        map0.put(sessionSubscriber$Name0, new a(MutexKt.Mutex(true), null, 2, null));
        Log.d("SessionsDependencies", "Dependency to " + sessionSubscriber$Name0 + " added.");
    }

    public final Object getRegisteredSubscribers$com_google_firebase_firebase_sessions(d d0) {
        c c0;
        Object object4;
        SessionSubscriber.Name sessionSubscriber$Name0;
        b b0;
        Object object3;
        Iterator iterator0;
        Object object2;
        com.google.firebase.sessions.api.FirebaseSessionsDependencies.getRegisteredSubscribers.1 firebaseSessionsDependencies$getRegisteredSubscribers$10;
        if(d0 instanceof com.google.firebase.sessions.api.FirebaseSessionsDependencies.getRegisteredSubscribers.1) {
            firebaseSessionsDependencies$getRegisteredSubscribers$10 = (com.google.firebase.sessions.api.FirebaseSessionsDependencies.getRegisteredSubscribers.1)d0;
            int v = firebaseSessionsDependencies$getRegisteredSubscribers$10.label;
            if((v & 0x80000000) == 0) {
                firebaseSessionsDependencies$getRegisteredSubscribers$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    int label;
                    Object result;

                    {
                        FirebaseSessionsDependencies.this = firebaseSessionsDependencies0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FirebaseSessionsDependencies.this.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                    }
                };
            }
            else {
                firebaseSessionsDependencies$getRegisteredSubscribers$10.label = v ^ 0x80000000;
            }
        }
        else {
            firebaseSessionsDependencies$getRegisteredSubscribers$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int label;
                Object result;

                {
                    FirebaseSessionsDependencies.this = firebaseSessionsDependencies0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FirebaseSessionsDependencies.this.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                }
            };
        }
        Object object0 = firebaseSessionsDependencies$getRegisteredSubscribers$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(firebaseSessionsDependencies$getRegisteredSubscribers$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                A.checkNotNullExpressionValue(FirebaseSessionsDependencies.a, "dependencies");
                object2 = new LinkedHashMap(F0.mapCapacity(FirebaseSessionsDependencies.a.size()));
                iterator0 = FirebaseSessionsDependencies.a.entrySet().iterator();
                goto label_33;
            }
            case 1: {
                object3 = firebaseSessionsDependencies$getRegisteredSubscribers$10.L$5;
                object2 = (Map)firebaseSessionsDependencies$getRegisteredSubscribers$10.L$4;
                b0 = (b)firebaseSessionsDependencies$getRegisteredSubscribers$10.L$3;
                sessionSubscriber$Name0 = (SessionSubscriber.Name)firebaseSessionsDependencies$getRegisteredSubscribers$10.L$2;
                iterator0 = (Iterator)firebaseSessionsDependencies$getRegisteredSubscribers$10.L$1;
                object4 = (Map)firebaseSessionsDependencies$getRegisteredSubscribers$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            try {
                c0 = FirebaseSessionsDependencies.INSTANCE.getSubscriber$com_google_firebase_firebase_sessions(sessionSubscriber$Name0);
            }
            catch(Throwable throwable0) {
                b0.unlock(null);
                throw throwable0;
            }
            b0.unlock(null);
            ((Map)object2).put(object3, c0);
            object2 = object4;
        label_33:
            if(!iterator0.hasNext()) {
                break;
            }
            Object object5 = iterator0.next();
            object3 = ((Map.Entry)object5).getKey();
            sessionSubscriber$Name0 = (SessionSubscriber.Name)((Map.Entry)object5).getKey();
            b0 = ((a)((Map.Entry)object5).getValue()).getMutex();
            firebaseSessionsDependencies$getRegisteredSubscribers$10.L$0 = object2;
            firebaseSessionsDependencies$getRegisteredSubscribers$10.L$1 = iterator0;
            firebaseSessionsDependencies$getRegisteredSubscribers$10.L$2 = sessionSubscriber$Name0;
            firebaseSessionsDependencies$getRegisteredSubscribers$10.L$3 = b0;
            firebaseSessionsDependencies$getRegisteredSubscribers$10.L$4 = object2;
            firebaseSessionsDependencies$getRegisteredSubscribers$10.L$5 = object3;
            firebaseSessionsDependencies$getRegisteredSubscribers$10.label = 1;
            if(b0.lock(null, firebaseSessionsDependencies$getRegisteredSubscribers$10) == object1) {
                return object1;
            }
            object4 = object2;
        }
        return object2;
    }

    public final c getSubscriber$com_google_firebase_firebase_sessions(SessionSubscriber.Name sessionSubscriber$Name0) {
        A.checkNotNullParameter(sessionSubscriber$Name0, "subscriberName");
        c c0 = FirebaseSessionsDependencies.a(sessionSubscriber$Name0).getSubscriber();
        if(c0 == null) {
            throw new IllegalStateException("Subscriber " + sessionSubscriber$Name0 + " has not been registered.");
        }
        return c0;
    }

    public static final void register(c c0) {
        A.checkNotNullParameter(c0, "subscriber");
        SessionSubscriber.Name sessionSubscriber$Name0 = ((k)c0).getSessionSubscriberName();
        FirebaseSessionsDependencies.INSTANCE.getClass();
        a a0 = FirebaseSessionsDependencies.a(sessionSubscriber$Name0);
        if(a0.getSubscriber() != null) {
            Log.d("SessionsDependencies", "Subscriber " + sessionSubscriber$Name0 + " already registered.");
            return;
        }
        a0.setSubscriber(((k)c0));
        Log.d("SessionsDependencies", "Subscriber " + sessionSubscriber$Name0 + " registered.");
        kotlinx.coroutines.sync.a.unlock$default(a0.getMutex(), null, 1, null);
    }

    public final void reset$com_google_firebase_firebase_sessions() {
        FirebaseSessionsDependencies.a.clear();
    }
}

