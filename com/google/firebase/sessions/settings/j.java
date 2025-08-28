package com.google.firebase.sessions.settings;

import kotlin.coroutines.d;
import kotlin.time.g;

public interface j {
    Double getSamplingRate();

    Boolean getSessionEnabled();

    g getSessionRestartTimeout-FghU774();

    boolean isSettingsStale();

    Object updateSettings(d arg1);
}

