package com.google.android.gms.internal.measurement;

import B4.b;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

public interface s0 extends IInterface {
    void beginAdUnitExposure(String arg1, long arg2);

    void clearConditionalUserProperty(String arg1, String arg2, Bundle arg3);

    void clearMeasurementEnabled(long arg1);

    void endAdUnitExposure(String arg1, long arg2);

    void generateEventId(t0 arg1);

    void getAppInstanceId(t0 arg1);

    void getCachedAppInstanceId(t0 arg1);

    void getConditionalUserProperties(String arg1, String arg2, t0 arg3);

    void getCurrentScreenClass(t0 arg1);

    void getCurrentScreenName(t0 arg1);

    void getGmpAppId(t0 arg1);

    void getMaxUserProperties(String arg1, t0 arg2);

    void getSessionId(t0 arg1);

    void getTestFlag(t0 arg1, int arg2);

    void getUserProperties(String arg1, String arg2, boolean arg3, t0 arg4);

    void initForTests(Map arg1);

    void initialize(b arg1, zzdd arg2, long arg3);

    void isDataCollectionEnabled(t0 arg1);

    void logEvent(String arg1, String arg2, Bundle arg3, boolean arg4, boolean arg5, long arg6);

    void logEventAndBundle(String arg1, String arg2, Bundle arg3, t0 arg4, long arg5);

    void logHealthData(int arg1, String arg2, b arg3, b arg4, b arg5);

    void onActivityCreated(b arg1, Bundle arg2, long arg3);

    void onActivityDestroyed(b arg1, long arg2);

    void onActivityPaused(b arg1, long arg2);

    void onActivityResumed(b arg1, long arg2);

    void onActivitySaveInstanceState(b arg1, t0 arg2, long arg3);

    void onActivityStarted(b arg1, long arg2);

    void onActivityStopped(b arg1, long arg2);

    void performAction(Bundle arg1, t0 arg2, long arg3);

    void registerOnMeasurementEventListener(z0 arg1);

    void resetAnalyticsData(long arg1);

    void setConditionalUserProperty(Bundle arg1, long arg2);

    void setConsent(Bundle arg1, long arg2);

    void setConsentThirdParty(Bundle arg1, long arg2);

    void setCurrentScreen(b arg1, String arg2, String arg3, long arg4);

    void setDataCollectionEnabled(boolean arg1);

    void setDefaultEventParameters(Bundle arg1);

    void setEventInterceptor(z0 arg1);

    void setInstanceIdProvider(A0 arg1);

    void setMeasurementEnabled(boolean arg1, long arg2);

    void setMinimumSessionDuration(long arg1);

    void setSessionTimeoutDuration(long arg1);

    void setUserId(String arg1, long arg2);

    void setUserProperty(String arg1, String arg2, b arg3, boolean arg4, long arg5);

    void unregisterOnMeasurementEventListener(z0 arg1);
}

