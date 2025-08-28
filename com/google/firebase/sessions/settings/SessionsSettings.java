package com.google.firebase.sessions.settings;

import A5.i;
import S0.b;
import X7.f;
import android.content.Context;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import com.google.firebase.sessions.D;
import com.google.firebase.sessions.u;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.time.DurationUnit;

public final class SessionsSettings {
    public static final g Companion;
    public final j a;
    public final j b;
    public static final f c;

    static {
        SessionsSettings.Companion = new g(null);
        SessionsSettings.c = PreferenceDataStoreDelegateKt.preferencesDataStore$default(u.INSTANCE.getSETTINGS_CONFIG_NAME(), new b(SessionsSettings.Companion.dataStore.2.INSTANCE), null, null, 12, null);
    }

    public SessionsSettings(i i0, m m0, m m1, d6.f f0) {
        A.checkNotNullParameter(i0, "firebaseApp");
        A.checkNotNullParameter(m0, "blockingDispatcher");
        A.checkNotNullParameter(m1, "backgroundDispatcher");
        A.checkNotNullParameter(f0, "firebaseInstallationsApi");
        Context context0 = i0.getApplicationContext();
        A.checkNotNullExpressionValue(context0, "firebaseApp.applicationContext");
        com.google.firebase.sessions.b b0 = D.INSTANCE.getApplicationInfo(i0);
        this(new c(context0), new RemoteSettings(m1, f0, b0, new RemoteSettingsFetcher(b0, m0, null, 4, null), g.access$getDataStore(SessionsSettings.Companion, context0)));
    }

    public SessionsSettings(j j0, j j1) {
        A.checkNotNullParameter(j0, "localOverrideSettings");
        A.checkNotNullParameter(j1, "remoteSettings");
        super();
        this.a = j0;
        this.b = j1;
    }

    public final double getSamplingRate() {
        Double double0 = this.a.getSamplingRate();
        if(double0 != null) {
            double f = double0.doubleValue();
            if(0.0 <= f && f <= 1.0) {
                return f;
            }
        }
        Double double1 = this.b.getSamplingRate();
        if(double1 != null) {
            double f1 = double1.doubleValue();
            return 0.0 > f1 || f1 > 1.0 ? 1.0 : f1;
        }
        return 1.0;
    }

    public final long getSessionRestartTimeout-UwyO8pc() {
        kotlin.time.g g0 = this.a.getSessionRestartTimeout-FghU774();
        if(g0 != null) {
            long v = g0.unbox-impl();
            if(kotlin.time.g.isPositive-impl(v) && kotlin.time.g.isFinite-impl(v)) {
                return v;
            }
        }
        kotlin.time.g g1 = this.b.getSessionRestartTimeout-FghU774();
        if(g1 != null) {
            long v1 = g1.unbox-impl();
            return !kotlin.time.g.isPositive-impl(v1) || !kotlin.time.g.isFinite-impl(v1) ? kotlin.time.i.toDuration(30, DurationUnit.MINUTES) : v1;
        }
        return kotlin.time.i.toDuration(30, DurationUnit.MINUTES);
    }

    public final boolean getSessionsEnabled() {
        Boolean boolean0 = this.a.getSessionEnabled();
        if(boolean0 != null) {
            return boolean0.booleanValue();
        }
        Boolean boolean1 = this.b.getSessionEnabled();
        return boolean1 == null ? true : boolean1.booleanValue();
    }

    public final Object updateSettings(d d0) {
        SessionsSettings sessionsSettings0;
        com.google.firebase.sessions.settings.SessionsSettings.updateSettings.1 sessionsSettings$updateSettings$10;
        if(d0 instanceof com.google.firebase.sessions.settings.SessionsSettings.updateSettings.1) {
            sessionsSettings$updateSettings$10 = (com.google.firebase.sessions.settings.SessionsSettings.updateSettings.1)d0;
            int v = sessionsSettings$updateSettings$10.label;
            if((v & 0x80000000) == 0) {
                sessionsSettings$updateSettings$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        SessionsSettings.this = sessionsSettings0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SessionsSettings.this.updateSettings(this);
                    }
                };
            }
            else {
                sessionsSettings$updateSettings$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionsSettings$updateSettings$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    SessionsSettings.this = sessionsSettings0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SessionsSettings.this.updateSettings(this);
                }
            };
        }
        Object object0 = sessionsSettings$updateSettings$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(sessionsSettings$updateSettings$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                sessionsSettings$updateSettings$10.L$0 = this;
                sessionsSettings$updateSettings$10.label = 1;
                if(this.a.updateSettings(sessionsSettings$updateSettings$10) == object1) {
                    return object1;
                }
                sessionsSettings0 = this;
                break;
            }
            case 1: {
                sessionsSettings0 = (SessionsSettings)sessionsSettings$updateSettings$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        sessionsSettings$updateSettings$10.L$0 = null;
        sessionsSettings$updateSettings$10.label = 2;
        return sessionsSettings0.b.updateSettings(sessionsSettings$updateSettings$10) == object1 ? object1 : L.INSTANCE;
    }
}

