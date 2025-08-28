package com.google.firebase.sessions.settings;

import U7.p;
import android.util.Log;
import androidx.datastore.core.i;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.e;
import androidx.datastore.preferences.core.g;
import java.io.IOException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public final class SettingsCache {
    @Deprecated
    public static final String TAG = "SettingsCache";
    public final i a;
    public f b;
    public static final c c;
    public static final c d;
    public static final c e;
    public static final c f;
    public static final c g;

    static {
        new h(null);
        SettingsCache.c = g.booleanKey("firebase_sessions_enabled");
        SettingsCache.d = g.doubleKey("firebase_sessions_sampling_rate");
        SettingsCache.e = g.intKey("firebase_sessions_restart_timeout");
        SettingsCache.f = g.intKey("firebase_sessions_cache_duration");
        SettingsCache.g = g.longKey("firebase_sessions_cache_updated_time");
    }

    public SettingsCache(i i0) {
        A.checkNotNullParameter(i0, "dataStore");
        super();
        this.a = i0;
        j.runBlocking$default(null, new p(null) {
            Object L$0;
            int label;

            {
                SettingsCache.this = settingsCache0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.google.firebase.sessions.settings.SettingsCache.1(SettingsCache.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.google.firebase.sessions.settings.SettingsCache.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                SettingsCache settingsCache1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        SettingsCache settingsCache0 = SettingsCache.this;
                        kotlinx.coroutines.flow.h h0 = SettingsCache.access$getDataStore$p(settingsCache0).getData();
                        this.L$0 = settingsCache0;
                        this.label = 1;
                        Object object2 = kotlinx.coroutines.flow.j.first(h0, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        settingsCache1 = settingsCache0;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        settingsCache1 = (SettingsCache)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                SettingsCache.access$updateSessionConfigs(settingsCache1, ((e)object0).toPreferences());
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final Object a(c c0, Object object0, d d0) {
        SettingsCache.updateConfigValue.1 settingsCache$updateConfigValue$10;
        if(d0 instanceof SettingsCache.updateConfigValue.1) {
            settingsCache$updateConfigValue$10 = (SettingsCache.updateConfigValue.1)d0;
            int v = settingsCache$updateConfigValue$10.label;
            if((v & 0x80000000) == 0) {
                settingsCache$updateConfigValue$10 = new SettingsCache.updateConfigValue.1(this, d0);
            }
            else {
                settingsCache$updateConfigValue$10.label = v ^ 0x80000000;
            }
        }
        else {
            settingsCache$updateConfigValue$10 = new SettingsCache.updateConfigValue.1(this, d0);
        }
        Object object1 = settingsCache$updateConfigValue$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(settingsCache$updateConfigValue$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                try {
                    SettingsCache.updateConfigValue.2 settingsCache$updateConfigValue$20 = new SettingsCache.updateConfigValue.2(object0, c0, this, null);
                    settingsCache$updateConfigValue$10.label = 1;
                    if(PreferencesKt.edit(this.a, settingsCache$updateConfigValue$20, settingsCache$updateConfigValue$10) == object2) {
                        return object2;
                    }
                }
                catch(IOException iOException0) {
                    Log.w("SettingsCache", "Failed to update cache config value: " + iOException0);
                }
                return L.INSTANCE;
            }
            case 1: {
                try {
                    r.throwOnFailure(object1);
                }
                catch(IOException iOException0) {
                    Log.w("SettingsCache", "Failed to update cache config value: " + iOException0);
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final i access$getDataStore$p(SettingsCache settingsCache0) {
        return settingsCache0.a;
    }

    public static final Object access$updateConfigValue(SettingsCache settingsCache0, c c0, Object object0, d d0) {
        return settingsCache0.a(c0, object0, d0);
    }

    public static final void access$updateSessionConfigs(SettingsCache settingsCache0, e e0) {
        settingsCache0.getClass();
        settingsCache0.b = new f(((Boolean)e0.get(SettingsCache.c)), ((Double)e0.get(SettingsCache.d)), ((Integer)e0.get(SettingsCache.e)), ((Integer)e0.get(SettingsCache.f)), ((Long)e0.get(SettingsCache.g)));
    }

    public final boolean hasCacheExpired$com_google_firebase_firebase_sessions() {
        f f0 = this.b;
        f f1 = null;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("sessionConfigs");
            f0 = null;
        }
        Long long0 = f0.getCacheUpdatedTime();
        f f2 = this.b;
        if(f2 == null) {
            A.throwUninitializedPropertyAccessException("sessionConfigs");
        }
        else {
            f1 = f2;
        }
        Integer integer0 = f1.getCacheDuration();
        return long0 == null || integer0 == null || (System.currentTimeMillis() - ((long)long0)) / 1000L >= ((long)(((int)integer0)));
    }

    public final Object removeConfigs$com_google_firebase_firebase_sessions(d d0) {
        com.google.firebase.sessions.settings.SettingsCache.removeConfigs.2 settingsCache$removeConfigs$20 = new p(null) {
            Object L$0;
            int label;

            {
                SettingsCache.this = settingsCache0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new com.google.firebase.sessions.settings.SettingsCache.removeConfigs.2(SettingsCache.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((com.google.firebase.sessions.settings.SettingsCache.removeConfigs.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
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
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                mutablePreferences0.clear();
                SettingsCache.access$updateSessionConfigs(SettingsCache.this, mutablePreferences0);
                return L.INSTANCE;
            }
        };
        Object object0 = PreferencesKt.edit(this.a, settingsCache$removeConfigs$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Integer sessionRestartTimeout() {
        f f0 = this.b;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("sessionConfigs");
            f0 = null;
        }
        return f0.getSessionRestartTimeout();
    }

    public final Double sessionSamplingRate() {
        f f0 = this.b;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("sessionConfigs");
            f0 = null;
        }
        return f0.getSessionSamplingRate();
    }

    public final Boolean sessionsEnabled() {
        f f0 = this.b;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("sessionConfigs");
            f0 = null;
        }
        return f0.getSessionEnabled();
    }

    public final Object updateSamplingRate(Double double0, d d0) {
        Object object0 = this.a(SettingsCache.d, double0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateSessionCacheDuration(Integer integer0, d d0) {
        Object object0 = this.a(SettingsCache.f, integer0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateSessionCacheUpdatedTime(Long long0, d d0) {
        Object object0 = this.a(SettingsCache.g, long0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateSessionRestartTimeout(Integer integer0, d d0) {
        Object object0 = this.a(SettingsCache.e, integer0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateSettingsEnabled(Boolean boolean0, d d0) {
        Object object0 = this.a(SettingsCache.c, boolean0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

