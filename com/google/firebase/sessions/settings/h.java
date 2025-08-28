package com.google.firebase.sessions.settings;

import androidx.datastore.preferences.core.c;
import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public final c getCACHE_DURATION_SECONDS() {
        return SettingsCache.f;
    }

    public final c getCACHE_UPDATED_TIME() {
        return SettingsCache.g;
    }

    public final c getRESTART_TIMEOUT_SECONDS() {
        return SettingsCache.e;
    }

    public final c getSAMPLING_RATE() {
        return SettingsCache.d;
    }

    public final c getSESSIONS_ENABLED() {
        return SettingsCache.c;
    }
}

