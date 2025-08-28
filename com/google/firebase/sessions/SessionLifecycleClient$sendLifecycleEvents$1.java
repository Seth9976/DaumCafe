package com.google.firebase.sessions;

import O7.d;
import U7.p;
import android.os.Message;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.k;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.c;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.google.firebase.sessions.SessionLifecycleClient$sendLifecycleEvents$1", f = "SessionLifecycleClient.kt", i = {}, l = {0x97}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 7, 1})
final class SessionLifecycleClient.sendLifecycleEvents.1 extends SuspendLambda implements p {
    final List $messages;
    int label;

    public SessionLifecycleClient.sendLifecycleEvents.1(N n0, List list0, kotlin.coroutines.d d0) {
        N.this = n0;
        this.$messages = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SessionLifecycleClient.sendLifecycleEvents.1(N.this, this.$messages, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SessionLifecycleClient.sendLifecycleEvents.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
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
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((Map)object0).isEmpty()) {
            Log.d("SessionLifecycleClient", "Sessions SDK did not have any dependent SDKs register as dependencies. Events will not be sent.");
            return L.INSTANCE;
        }
        Iterable iterable0 = ((Map)object0).values();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object2: iterable0) {
                if(!((k)(((c)object2))).isDataCollectionEnabled()) {
                    continue;
                }
                Iterable iterable1 = s0.sortedWith(s0.filterNotNull(h0.mutableListOf(new Message[]{N.access$getLatestByCode(N.this, this.$messages, 2), N.access$getLatestByCode(N.this, this.$messages, 1)})), new com.google.firebase.sessions.L());
                N n0 = N.this;
                for(Object object3: iterable1) {
                    N.access$sendMessageToServer(n0, ((Message)object3));
                }
                return L.INSTANCE;
            }
        }
        Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
        return L.INSTANCE;
    }
}

