package com.google.firebase.sessions.settings;

import U7.p;
import android.os.Build.VERSION;
import android.os.Build;
import android.util.Log;
import androidx.datastore.core.i;
import com.google.firebase.sessions.b;
import d6.f;
import java.util.Arrays;
import java.util.Map;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.t;
import kotlin.text.Regex;
import kotlin.time.DurationUnit;
import kotlin.time.g;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.tasks.TasksKt;
import org.json.JSONException;
import org.json.JSONObject;

public final class RemoteSettings implements j {
    @Deprecated
    public static final String FORWARD_SLASH_STRING = "/";
    @Deprecated
    public static final String TAG = "SessionConfigFetcher";
    public final m a;
    public final f b;
    public final b c;
    public final a d;
    public final SettingsCache e;
    public final kotlinx.coroutines.sync.b f;

    static {
        new d(null);
    }

    public RemoteSettings(m m0, f f0, b b0, a a0, i i0) {
        A.checkNotNullParameter(m0, "backgroundDispatcher");
        A.checkNotNullParameter(f0, "firebaseInstallationsApi");
        A.checkNotNullParameter(b0, "appInfo");
        A.checkNotNullParameter(a0, "configsFetcher");
        A.checkNotNullParameter(i0, "dataStore");
        super();
        this.a = m0;
        this.b = f0;
        this.c = b0;
        this.d = a0;
        this.e = new SettingsCache(i0);
        this.f = MutexKt.Mutex$default(false, 1, null);
    }

    public final void clearCachedSettings$com_google_firebase_firebase_sessions() {
        l.launch$default(W.CoroutineScope(this.a), null, null, new p(null) {
            int label;

            {
                RemoteSettings.this = remoteSettings0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new com.google.firebase.sessions.settings.RemoteSettings.clearCachedSettings.1(RemoteSettings.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((com.google.firebase.sessions.settings.RemoteSettings.clearCachedSettings.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return RemoteSettings.this.e.removeConfigs$com_google_firebase_firebase_sessions(this) == object1 ? object1 : L.INSTANCE;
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

    @Override  // com.google.firebase.sessions.settings.j
    public Double getSamplingRate() {
        return this.e.sessionSamplingRate();
    }

    @Override  // com.google.firebase.sessions.settings.j
    public Boolean getSessionEnabled() {
        return this.e.sessionsEnabled();
    }

    @Override  // com.google.firebase.sessions.settings.j
    public g getSessionRestartTimeout-FghU774() {
        Integer integer0 = this.e.sessionRestartTimeout();
        return integer0 == null ? null : g.box-impl(kotlin.time.i.toDuration(((int)integer0), DurationUnit.SECONDS));
    }

    @Override  // com.google.firebase.sessions.settings.j
    public boolean isSettingsStale() {
        return this.e.hasCacheExpired$com_google_firebase_firebase_sessions();
    }

    @Override  // com.google.firebase.sessions.settings.j
    public Object updateSettings(kotlin.coroutines.d d0) {
        kotlinx.coroutines.sync.b b2;
        RemoteSettings remoteSettings0;
        kotlinx.coroutines.sync.b b1;
        com.google.firebase.sessions.settings.RemoteSettings.updateSettings.1 remoteSettings$updateSettings$10;
        if(d0 instanceof com.google.firebase.sessions.settings.RemoteSettings.updateSettings.1) {
            remoteSettings$updateSettings$10 = (com.google.firebase.sessions.settings.RemoteSettings.updateSettings.1)d0;
            int v = remoteSettings$updateSettings$10.label;
            if((v & 0x80000000) == 0) {
                remoteSettings$updateSettings$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        RemoteSettings.this = remoteSettings0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RemoteSettings.this.updateSettings(this);
                    }
                };
            }
            else {
                remoteSettings$updateSettings$10.label = v ^ 0x80000000;
            }
        }
        else {
            remoteSettings$updateSettings$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    RemoteSettings.this = remoteSettings0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RemoteSettings.this.updateSettings(this);
                }
            };
        }
        Object object0 = remoteSettings$updateSettings$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(remoteSettings$updateSettings$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                kotlinx.coroutines.sync.b b0 = this.f;
                if(!b0.isLocked() && !this.e.hasCacheExpired$com_google_firebase_firebase_sessions()) {
                    return L.INSTANCE;
                }
                remoteSettings$updateSettings$10.L$0 = this;
                remoteSettings$updateSettings$10.L$1 = b0;
                remoteSettings$updateSettings$10.label = 1;
                if(b0.lock(null, remoteSettings$updateSettings$10) == object1) {
                    return object1;
                }
                b1 = b0;
                remoteSettings0 = this;
                goto label_28;
            }
            case 1: {
                b1 = (kotlinx.coroutines.sync.b)remoteSettings$updateSettings$10.L$1;
                remoteSettings0 = (RemoteSettings)remoteSettings$updateSettings$10.L$0;
                r.throwOnFailure(object0);
                try {
                label_28:
                    if(!remoteSettings0.e.hasCacheExpired$com_google_firebase_firebase_sessions()) {
                        Log.d("SessionConfigFetcher", "Remote settings cache not expired. Using cached values.");
                        goto label_38;
                    }
                    N4.j j0 = ((com.google.firebase.installations.a)remoteSettings0.b).getId();
                    A.checkNotNullExpressionValue(j0, "firebaseInstallationsApi.id");
                    remoteSettings$updateSettings$10.L$0 = remoteSettings0;
                    remoteSettings$updateSettings$10.L$1 = b1;
                    remoteSettings$updateSettings$10.label = 2;
                    object0 = TasksKt.await(j0, remoteSettings$updateSettings$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_43;
                }
                catch(Throwable throwable0) {
                    b2 = b1;
                    b2.unlock(null);
                    throw throwable0;
                }
            label_38:
                b1.unlock(null);
                return L.INSTANCE;
            }
            case 2: {
                b1 = (kotlinx.coroutines.sync.b)remoteSettings$updateSettings$10.L$1;
                remoteSettings0 = (RemoteSettings)remoteSettings$updateSettings$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_43:
                    if(((String)object0) == null) {
                        Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                        goto label_45;
                    }
                    goto label_47;
                }
                catch(Throwable throwable0) {
                    b2 = b1;
                    b2.unlock(null);
                    throw throwable0;
                }
            label_45:
                b1.unlock(null);
                return L.INSTANCE;
                try {
                label_47:
                    Pair pair0 = t.to("X-Crashlytics-Installation-ID", ((String)object0));
                    String s = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                    A.checkNotNullExpressionValue(s, "format(format, *args)");
                    remoteSettings0.getClass();
                    Pair pair1 = t.to("X-Crashlytics-Device-Model", new Regex("/").replace(s, ""));
                    String s1 = Build.VERSION.INCREMENTAL;
                    A.checkNotNullExpressionValue(s1, "INCREMENTAL");
                    Pair pair2 = t.to("X-Crashlytics-OS-Build-Version", new Regex("/").replace(s1, ""));
                    String s2 = Build.VERSION.RELEASE;
                    A.checkNotNullExpressionValue(s2, "RELEASE");
                    Map map0 = G0.mapOf(new Pair[]{pair0, pair1, pair2, t.to("X-Crashlytics-OS-Display-Version", new Regex("/").replace(s2, "")), t.to("X-Crashlytics-API-Client-Version", remoteSettings0.c.getSessionSdkVersion())});
                    Log.d("SessionConfigFetcher", "Fetching settings from server.");
                    com.google.firebase.sessions.settings.RemoteSettings.updateSettings.2.1 remoteSettings$updateSettings$2$10 = new p(null) {
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        int label;

                        {
                            RemoteSettings.this = remoteSettings0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new com.google.firebase.sessions.settings.RemoteSettings.updateSettings.2.1(RemoteSettings.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((JSONObject)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(JSONObject jSONObject0, kotlin.coroutines.d d0) {
                            return ((com.google.firebase.sessions.settings.RemoteSettings.updateSettings.2.1)this.create(jSONObject0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            L l0;
                            Ref.ObjectRef ref$ObjectRef4;
                            Ref.ObjectRef ref$ObjectRef3;
                            Boolean boolean0;
                            Ref.ObjectRef ref$ObjectRef1;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    JSONObject jSONObject0 = (JSONObject)this.L$0;
                                    Log.d("SessionConfigFetcher", "Fetched settings: " + jSONObject0);
                                    Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                                    ref$ObjectRef1 = new Ref.ObjectRef();
                                    Ref.ObjectRef ref$ObjectRef2 = new Ref.ObjectRef();
                                    if(jSONObject0.has("app_quality")) {
                                        Object object2 = jSONObject0.get("app_quality");
                                        A.checkNotNull(object2, "null cannot be cast to non-null type org.json.JSONObject");
                                        JSONObject jSONObject1 = (JSONObject)object2;
                                        try {
                                            boolean0 = jSONObject1.has("sessions_enabled") ? ((Boolean)jSONObject1.get("sessions_enabled")) : null;
                                        }
                                        catch(JSONException jSONException0) {
                                            boolean0 = null;
                                            goto label_31;
                                        }
                                        try {
                                            if(jSONObject1.has("sampling_rate")) {
                                                ref$ObjectRef0.element = (Double)jSONObject1.get("sampling_rate");
                                            }
                                            if(jSONObject1.has("session_timeout_seconds")) {
                                                ref$ObjectRef1.element = (Integer)jSONObject1.get("session_timeout_seconds");
                                            }
                                            if(jSONObject1.has("cache_duration")) {
                                                ref$ObjectRef2.element = (Integer)jSONObject1.get("cache_duration");
                                            }
                                            goto label_34;
                                        }
                                        catch(JSONException jSONException0) {
                                        }
                                    label_31:
                                        Log.e("SessionConfigFetcher", "Error parsing the configs remotely fetched: ", jSONException0);
                                    }
                                    else {
                                        boolean0 = null;
                                    }
                                label_34:
                                    if(boolean0 == null) {
                                        ref$ObjectRef4 = ref$ObjectRef0;
                                        ref$ObjectRef3 = ref$ObjectRef2;
                                    }
                                    else {
                                        this.L$0 = ref$ObjectRef0;
                                        this.L$1 = ref$ObjectRef1;
                                        this.L$2 = ref$ObjectRef2;
                                        this.label = 1;
                                        if(RemoteSettings.this.e.updateSettingsEnabled(boolean0, this) == object1) {
                                            return object1;
                                        }
                                        ref$ObjectRef3 = ref$ObjectRef2;
                                        ref$ObjectRef4 = ref$ObjectRef0;
                                    }
                                    goto label_53;
                                }
                                case 1: {
                                    ref$ObjectRef3 = (Ref.ObjectRef)this.L$2;
                                    Ref.ObjectRef ref$ObjectRef5 = (Ref.ObjectRef)this.L$1;
                                    Ref.ObjectRef ref$ObjectRef6 = (Ref.ObjectRef)this.L$0;
                                    r.throwOnFailure(object0);
                                    ref$ObjectRef1 = ref$ObjectRef5;
                                    ref$ObjectRef4 = ref$ObjectRef6;
                                label_53:
                                    if(((Integer)ref$ObjectRef1.element) != null) {
                                        this.L$0 = ref$ObjectRef4;
                                        this.L$1 = ref$ObjectRef3;
                                        this.L$2 = null;
                                        this.label = 2;
                                        if(RemoteSettings.this.e.updateSessionRestartTimeout(((Integer)ref$ObjectRef1.element), this) == object1) {
                                            return object1;
                                        }
                                    }
                                    goto label_63;
                                }
                                case 2: {
                                    ref$ObjectRef3 = (Ref.ObjectRef)this.L$1;
                                    ref$ObjectRef4 = (Ref.ObjectRef)this.L$0;
                                    r.throwOnFailure(object0);
                                label_63:
                                    if(((Double)ref$ObjectRef4.element) != null) {
                                        this.L$0 = ref$ObjectRef3;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 3;
                                        if(RemoteSettings.this.e.updateSamplingRate(((Double)ref$ObjectRef4.element), this) == object1) {
                                            return object1;
                                        }
                                    }
                                    goto label_72;
                                }
                                case 3: {
                                    ref$ObjectRef3 = (Ref.ObjectRef)this.L$0;
                                    r.throwOnFailure(object0);
                                label_72:
                                    if(((Integer)ref$ObjectRef3.element) == null) {
                                        l0 = null;
                                    }
                                    else {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 4;
                                        if(RemoteSettings.this.e.updateSessionCacheDuration(((Integer)ref$ObjectRef3.element), this) == object1) {
                                            return object1;
                                        }
                                        l0 = L.INSTANCE;
                                    }
                                    goto label_85;
                                }
                                case 4: {
                                    r.throwOnFailure(object0);
                                    l0 = L.INSTANCE;
                                label_85:
                                    if(l0 == null) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if(RemoteSettings.this.e.updateSessionCacheDuration(O7.a.boxInt(86400), this) == object1) {
                                            return object1;
                                        }
                                    }
                                    break;
                                }
                                case 5: {
                                    r.throwOnFailure(object0);
                                    break;
                                }
                                case 6: {
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                            return RemoteSettings.this.e.updateSessionCacheUpdatedTime(O7.a.boxLong(System.currentTimeMillis()), this) == object1 ? object1 : L.INSTANCE;
                        }
                    };
                    com.google.firebase.sessions.settings.RemoteSettings.updateSettings.2.2 remoteSettings$updateSettings$2$20 = new p() {
                        Object L$0;
                        int label;

                        {
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new com.google.firebase.sessions.settings.RemoteSettings.updateSettings.2.2(d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(String s, kotlin.coroutines.d d0) {
                            return ((com.google.firebase.sessions.settings.RemoteSettings.updateSettings.2.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            Log.e("SessionConfigFetcher", "Error failing to fetch the remote configs: " + ((String)this.L$0));
                            return L.INSTANCE;
                        }
                    };
                    remoteSettings$updateSettings$10.L$0 = b1;
                    remoteSettings$updateSettings$10.L$1 = null;
                    remoteSettings$updateSettings$10.label = 3;
                    if(((RemoteSettingsFetcher)remoteSettings0.d).doConfigFetch(map0, remoteSettings$updateSettings$2$10, remoteSettings$updateSettings$2$20, remoteSettings$updateSettings$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    b2 = b1;
                    b2.unlock(null);
                    throw throwable0;
                }
                b2 = b1;
                break;
            }
            case 3: {
                b2 = (kotlinx.coroutines.sync.b)remoteSettings$updateSettings$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                b2.unlock(null);
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        return L.INSTANCE;
    }
}

