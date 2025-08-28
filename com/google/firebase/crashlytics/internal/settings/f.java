package com.google.firebase.crashlytics.internal.settings;

public final class f {
    public final int cacheDuration;
    public final long expiresAtMillis;
    public final d featureFlagData;
    public final double onDemandBackoffBase;
    public final int onDemandBackoffStepDurationSeconds;
    public final double onDemandUploadRatePerMinute;
    public final e sessionData;
    public final int settingsVersion;

    public f(long v, e e0, d d0, int v1, int v2, double f, double f1, int v3) {
        super();
        this.expiresAtMillis = v;
        this.sessionData = e0;
        this.featureFlagData = d0;
        this.settingsVersion = v1;
        this.cacheDuration = v2;
        this.onDemandUploadRatePerMinute = f;
        this.onDemandBackoffBase = f1;
        this.onDemandBackoffStepDurationSeconds = v3;
    }

    public boolean isExpired(long v) {
        return this.expiresAtMillis < v;
    }
}

