package com.google.android.gms.internal.measurement;

import B4.b;
import android.os.Bundle;
import android.os.Parcel;
import java.util.Map;

public final class u0 extends X implements s0 {
    @Override  // com.google.android.gms.internal.measurement.s0
    public final void beginAdUnitExposure(String s, long v) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeLong(v);
        this.c(parcel0, 23);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeString(s1);
        Y.zza(parcel0, bundle0);
        this.c(parcel0, 9);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void clearMeasurementEnabled(long v) {
        Parcel parcel0 = this.a();
        parcel0.writeLong(v);
        this.c(parcel0, 43);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void endAdUnitExposure(String s, long v) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeLong(v);
        this.c(parcel0, 24);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void generateEventId(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 22);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getAppInstanceId(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 20);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getCachedAppInstanceId(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 19);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getConditionalUserProperties(String s, String s1, t0 t00) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeString(s1);
        Y.zza(parcel0, t00);
        this.c(parcel0, 10);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getCurrentScreenClass(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 17);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getCurrentScreenName(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 16);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getGmpAppId(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 21);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getMaxUserProperties(String s, t0 t00) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        Y.zza(parcel0, t00);
        this.c(parcel0, 6);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getSessionId(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 46);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getTestFlag(t0 t00, int v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        parcel0.writeInt(v);
        this.c(parcel0, 38);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void getUserProperties(String s, String s1, boolean z, t0 t00) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeString(s1);
        Y.zza(parcel0, z);
        Y.zza(parcel0, t00);
        this.c(parcel0, 5);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void initForTests(Map map0) {
        Parcel parcel0 = this.a();
        parcel0.writeMap(map0);
        this.c(parcel0, 37);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void initialize(b b0, zzdd zzdd0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        Y.zza(parcel0, zzdd0);
        parcel0.writeLong(v);
        this.c(parcel0, 1);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void isDataCollectionEnabled(t0 t00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, t00);
        this.c(parcel0, 40);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void logEvent(String s, String s1, Bundle bundle0, boolean z, boolean z1, long v) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeString(s1);
        Y.zza(parcel0, bundle0);
        Y.zza(parcel0, z);
        Y.zza(parcel0, z1);
        parcel0.writeLong(v);
        this.c(parcel0, 2);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void logEventAndBundle(String s, String s1, Bundle bundle0, t0 t00, long v) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeString(s1);
        Y.zza(parcel0, bundle0);
        Y.zza(parcel0, t00);
        parcel0.writeLong(v);
        this.c(parcel0, 3);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void logHealthData(int v, String s, b b0, b b1, b b2) {
        Parcel parcel0 = this.a();
        parcel0.writeInt(v);
        parcel0.writeString(s);
        Y.zza(parcel0, b0);
        Y.zza(parcel0, b1);
        Y.zza(parcel0, b2);
        this.c(parcel0, 33);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivityCreated(b b0, Bundle bundle0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        Y.zza(parcel0, bundle0);
        parcel0.writeLong(v);
        this.c(parcel0, 27);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivityDestroyed(b b0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        parcel0.writeLong(v);
        this.c(parcel0, 28);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivityPaused(b b0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        parcel0.writeLong(v);
        this.c(parcel0, 29);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivityResumed(b b0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        parcel0.writeLong(v);
        this.c(parcel0, 30);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivitySaveInstanceState(b b0, t0 t00, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        Y.zza(parcel0, t00);
        parcel0.writeLong(v);
        this.c(parcel0, 0x1F);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivityStarted(b b0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        parcel0.writeLong(v);
        this.c(parcel0, 25);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void onActivityStopped(b b0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        parcel0.writeLong(v);
        this.c(parcel0, 26);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void performAction(Bundle bundle0, t0 t00, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        Y.zza(parcel0, t00);
        parcel0.writeLong(v);
        this.c(parcel0, 0x20);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void registerOnMeasurementEventListener(z0 z00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, z00);
        this.c(parcel0, 35);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void resetAnalyticsData(long v) {
        Parcel parcel0 = this.a();
        parcel0.writeLong(v);
        this.c(parcel0, 12);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setConditionalUserProperty(Bundle bundle0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        parcel0.writeLong(v);
        this.c(parcel0, 8);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setConsent(Bundle bundle0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        parcel0.writeLong(v);
        this.c(parcel0, 44);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setConsentThirdParty(Bundle bundle0, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        parcel0.writeLong(v);
        this.c(parcel0, 45);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setCurrentScreen(b b0, String s, String s1, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, b0);
        parcel0.writeString(s);
        parcel0.writeString(s1);
        parcel0.writeLong(v);
        this.c(parcel0, 15);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, z);
        this.c(parcel0, 39);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setDefaultEventParameters(Bundle bundle0) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        this.c(parcel0, 42);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setEventInterceptor(z0 z00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, z00);
        this.c(parcel0, 34);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setInstanceIdProvider(A0 a00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, a00);
        this.c(parcel0, 18);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setMeasurementEnabled(boolean z, long v) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, z);
        parcel0.writeLong(v);
        this.c(parcel0, 11);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setMinimumSessionDuration(long v) {
        Parcel parcel0 = this.a();
        parcel0.writeLong(v);
        this.c(parcel0, 13);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setSessionTimeoutDuration(long v) {
        Parcel parcel0 = this.a();
        parcel0.writeLong(v);
        this.c(parcel0, 14);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setUserId(String s, long v) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeLong(v);
        this.c(parcel0, 7);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void setUserProperty(String s, String s1, b b0, boolean z, long v) {
        Parcel parcel0 = this.a();
        parcel0.writeString(s);
        parcel0.writeString(s1);
        Y.zza(parcel0, b0);
        Y.zza(parcel0, z);
        parcel0.writeLong(v);
        this.c(parcel0, 4);
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public final void unregisterOnMeasurementEventListener(z0 z00) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, z00);
        this.c(parcel0, 36);
    }
}

