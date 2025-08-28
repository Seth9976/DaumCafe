package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.time.DurationUnit;
import kotlin.time.g;
import kotlin.time.i;

public final class c implements j {
    @Deprecated
    public static final String SAMPLING_RATE = "firebase_sessions_sampling_rate";
    @Deprecated
    public static final String SESSIONS_ENABLED = "firebase_sessions_enabled";
    @Deprecated
    public static final String SESSION_RESTART_TIMEOUT = "firebase_sessions_sessions_restart_timeout";
    public final Bundle a;

    static {
        new b(null);
    }

    public c(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        Bundle bundle0 = context0.getPackageManager().getApplicationInfo(context0.getPackageName(), 0x80).metaData;
        if(bundle0 == null) {
            bundle0 = Bundle.EMPTY;
        }
        this.a = bundle0;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.firebase.sessions.settings.j
    public Double getSamplingRate() {
        return this.a.containsKey("firebase_sessions_sampling_rate") ? this.a.getDouble("firebase_sessions_sampling_rate") : null;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.firebase.sessions.settings.j
    public Boolean getSessionEnabled() {
        return this.a.containsKey("firebase_sessions_enabled") ? Boolean.valueOf(this.a.getBoolean("firebase_sessions_enabled")) : null;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.firebase.sessions.settings.j
    public g getSessionRestartTimeout-FghU774() {
        return this.a.containsKey("firebase_sessions_sessions_restart_timeout") ? g.box-impl(i.toDuration(this.a.getInt("firebase_sessions_sessions_restart_timeout"), DurationUnit.SECONDS)) : null;
    }

    @Override  // com.google.firebase.sessions.settings.j
    public boolean isSettingsStale() {
        return false;
    }

    @Override  // com.google.firebase.sessions.settings.j
    public Object updateSettings(d d0) {
        return com.google.firebase.sessions.settings.i.updateSettings(this, d0);
    }
}

