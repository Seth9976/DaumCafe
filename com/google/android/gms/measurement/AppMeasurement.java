package com.google.android.gms.measurement;

import I4.a;
import I4.b;
import I4.c;
import I4.d;
import I4.e;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.D2;
import com.google.android.gms.measurement.internal.a4;
import com.google.android.gms.measurement.internal.d3;
import com.google.android.gms.measurement.internal.h4;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import u4.s;

@Deprecated
public class AppMeasurement {
    public static class ConditionalUserProperty {
        @Keep
        public boolean mActive;
        @Keep
        public String mAppId;
        @Keep
        public long mCreationTimestamp;
        @Keep
        public String mExpiredEventName;
        @Keep
        public Bundle mExpiredEventParams;
        @Keep
        public String mName;
        @Keep
        public String mOrigin;
        @Keep
        public long mTimeToLive;
        @Keep
        public String mTimedOutEventName;
        @Keep
        public Bundle mTimedOutEventParams;
        @Keep
        public String mTriggerEventName;
        @Keep
        public long mTriggerTimeout;
        @Keep
        public String mTriggeredEventName;
        @Keep
        public Bundle mTriggeredEventParams;
        @Keep
        public long mTriggeredTimestamp;
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
            super();
        }

        public ConditionalUserProperty(ConditionalUserProperty appMeasurement$ConditionalUserProperty0) {
            super();
            s.checkNotNull(appMeasurement$ConditionalUserProperty0);
            this.mAppId = appMeasurement$ConditionalUserProperty0.mAppId;
            this.mOrigin = appMeasurement$ConditionalUserProperty0.mOrigin;
            this.mCreationTimestamp = appMeasurement$ConditionalUserProperty0.mCreationTimestamp;
            this.mName = appMeasurement$ConditionalUserProperty0.mName;
            Object object0 = appMeasurement$ConditionalUserProperty0.mValue;
            if(object0 != null) {
                Object object1 = h4.zza(object0);
                this.mValue = object1;
                if(object1 == null) {
                    this.mValue = appMeasurement$ConditionalUserProperty0.mValue;
                }
            }
            this.mActive = appMeasurement$ConditionalUserProperty0.mActive;
            this.mTriggerEventName = appMeasurement$ConditionalUserProperty0.mTriggerEventName;
            this.mTriggerTimeout = appMeasurement$ConditionalUserProperty0.mTriggerTimeout;
            this.mTimedOutEventName = appMeasurement$ConditionalUserProperty0.mTimedOutEventName;
            if(appMeasurement$ConditionalUserProperty0.mTimedOutEventParams != null) {
                this.mTimedOutEventParams = new Bundle(appMeasurement$ConditionalUserProperty0.mTimedOutEventParams);
            }
            this.mTriggeredEventName = appMeasurement$ConditionalUserProperty0.mTriggeredEventName;
            if(appMeasurement$ConditionalUserProperty0.mTriggeredEventParams != null) {
                this.mTriggeredEventParams = new Bundle(appMeasurement$ConditionalUserProperty0.mTriggeredEventParams);
            }
            this.mTriggeredTimestamp = appMeasurement$ConditionalUserProperty0.mTriggeredTimestamp;
            this.mTimeToLive = appMeasurement$ConditionalUserProperty0.mTimeToLive;
            this.mExpiredEventName = appMeasurement$ConditionalUserProperty0.mExpiredEventName;
            if(appMeasurement$ConditionalUserProperty0.mExpiredEventParams != null) {
                this.mExpiredEventParams = new Bundle(appMeasurement$ConditionalUserProperty0.mExpiredEventParams);
            }
        }
    }

    public static final String CRASH_ORIGIN = "crash";
    public static final String FCM_ORIGIN = "fcm";
    public static final String FIAM_ORIGIN = "fiam";
    public final c a;
    public static volatile AppMeasurement b;

    public AppMeasurement(D2 d20) {
        super();
        this.a = new d(d20);
    }

    public AppMeasurement(a4 a40) {
        super();
        this.a = new e(a40);
    }

    @Keep
    public void beginAdUnitExposure(String s) {
        this.a.zzb(s);
    }

    @Keep
    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
        this.a.zza(s, s1, bundle0);
    }

    @Keep
    public void endAdUnitExposure(String s) {
        this.a.zzc(s);
    }

    @Keep
    public long generateEventId() {
        return this.a.zza();
    }

    @Keep
    public String getAppInstanceId() {
        return this.a.zzf();
    }

    public Boolean getBoolean() {
        return this.a.zzb();
    }

    @Keep
    public List getConditionalUserProperties(String s, String s1) {
        List list0 = this.a.zza(s, s1);
        List list1 = new ArrayList((list0 == null ? 0 : list0.size()));
        for(Object object0: list0) {
            ConditionalUserProperty appMeasurement$ConditionalUserProperty0 = new ConditionalUserProperty();  // 初始化器: Ljava/lang/Object;-><init>()V
            s.checkNotNull(((Bundle)object0));
            appMeasurement$ConditionalUserProperty0.mAppId = (String)d3.zza(((Bundle)object0), "app_id", String.class, null);
            appMeasurement$ConditionalUserProperty0.mOrigin = (String)d3.zza(((Bundle)object0), "origin", String.class, null);
            appMeasurement$ConditionalUserProperty0.mName = (String)d3.zza(((Bundle)object0), "name", String.class, null);
            appMeasurement$ConditionalUserProperty0.mValue = d3.zza(((Bundle)object0), "value", Object.class, null);
            appMeasurement$ConditionalUserProperty0.mTriggerEventName = (String)d3.zza(((Bundle)object0), "trigger_event_name", String.class, null);
            appMeasurement$ConditionalUserProperty0.mTriggerTimeout = (long)(((Long)d3.zza(((Bundle)object0), "trigger_timeout", Long.class, 0L)));
            appMeasurement$ConditionalUserProperty0.mTimedOutEventName = (String)d3.zza(((Bundle)object0), "timed_out_event_name", String.class, null);
            appMeasurement$ConditionalUserProperty0.mTimedOutEventParams = (Bundle)d3.zza(((Bundle)object0), "timed_out_event_params", Bundle.class, null);
            appMeasurement$ConditionalUserProperty0.mTriggeredEventName = (String)d3.zza(((Bundle)object0), "triggered_event_name", String.class, null);
            appMeasurement$ConditionalUserProperty0.mTriggeredEventParams = (Bundle)d3.zza(((Bundle)object0), "triggered_event_params", Bundle.class, null);
            appMeasurement$ConditionalUserProperty0.mTimeToLive = (long)(((Long)d3.zza(((Bundle)object0), "time_to_live", Long.class, 0L)));
            appMeasurement$ConditionalUserProperty0.mExpiredEventName = (String)d3.zza(((Bundle)object0), "expired_event_name", String.class, null);
            appMeasurement$ConditionalUserProperty0.mExpiredEventParams = (Bundle)d3.zza(((Bundle)object0), "expired_event_params", Bundle.class, null);
            appMeasurement$ConditionalUserProperty0.mActive = ((Boolean)d3.zza(((Bundle)object0), "active", Boolean.class, Boolean.FALSE)).booleanValue();
            appMeasurement$ConditionalUserProperty0.mCreationTimestamp = (long)(((Long)d3.zza(((Bundle)object0), "creation_timestamp", Long.class, 0L)));
            appMeasurement$ConditionalUserProperty0.mTriggeredTimestamp = (long)(((Long)d3.zza(((Bundle)object0), "triggered_timestamp", Long.class, 0L)));
            ((ArrayList)list1).add(appMeasurement$ConditionalUserProperty0);
        }
        return list1;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.a.zzg();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.a.zzh();
    }

    public Double getDouble() {
        return this.a.zzc();
    }

    @Keep
    public String getGmpAppId() {
        return this.a.zzi();
    }

    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context0) {
        a4 a40;
        if(AppMeasurement.b == null) {
            Class class0 = AppMeasurement.class;
            __monitor_enter(class0);
            try {
                if(AppMeasurement.b == null) {
                    try {
                        a40 = null;
                        a40 = (a4)FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context0, 0);
                    }
                    catch(Exception unused_ex) {
                    }
                    AppMeasurement.b = a40 == null ? new AppMeasurement(D2.zza(context0, new zzdd(0L, 0L, true, null, null, null, null, null), null)) : new AppMeasurement(a40);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return AppMeasurement.b;
    }

    public Integer getInteger() {
        return this.a.zzd();
    }

    public Long getLong() {
        return this.a.zze();
    }

    @Keep
    public int getMaxUserProperties(String s) {
        return this.a.zza(s);
    }

    public String getString() {
        return this.a.zzj();
    }

    @Keep
    public Map getUserProperties(String s, String s1, boolean z) {
        return this.a.zza(s, s1, z);
    }

    public Map getUserProperties(boolean z) {
        return this.a.zza(z);
    }

    @Keep
    public void logEventInternal(String s, String s1, Bundle bundle0) {
        this.a.zzb(s, s1, bundle0);
    }

    public void logEventInternalNoInterceptor(String s, String s1, Bundle bundle0, long v) {
        this.a.zza(s, s1, bundle0, v);
    }

    public void registerOnMeasurementEventListener(b b0) {
        this.a.zza(b0);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty appMeasurement$ConditionalUserProperty0) {
        s.checkNotNull(appMeasurement$ConditionalUserProperty0);
        Bundle bundle0 = new Bundle();
        String s = appMeasurement$ConditionalUserProperty0.mAppId;
        if(s != null) {
            bundle0.putString("app_id", s);
        }
        String s1 = appMeasurement$ConditionalUserProperty0.mOrigin;
        if(s1 != null) {
            bundle0.putString("origin", s1);
        }
        String s2 = appMeasurement$ConditionalUserProperty0.mName;
        if(s2 != null) {
            bundle0.putString("name", s2);
        }
        Object object0 = appMeasurement$ConditionalUserProperty0.mValue;
        if(object0 != null) {
            d3.zza(bundle0, object0);
        }
        String s3 = appMeasurement$ConditionalUserProperty0.mTriggerEventName;
        if(s3 != null) {
            bundle0.putString("trigger_event_name", s3);
        }
        bundle0.putLong("trigger_timeout", appMeasurement$ConditionalUserProperty0.mTriggerTimeout);
        String s4 = appMeasurement$ConditionalUserProperty0.mTimedOutEventName;
        if(s4 != null) {
            bundle0.putString("timed_out_event_name", s4);
        }
        Bundle bundle1 = appMeasurement$ConditionalUserProperty0.mTimedOutEventParams;
        if(bundle1 != null) {
            bundle0.putBundle("timed_out_event_params", bundle1);
        }
        String s5 = appMeasurement$ConditionalUserProperty0.mTriggeredEventName;
        if(s5 != null) {
            bundle0.putString("triggered_event_name", s5);
        }
        Bundle bundle2 = appMeasurement$ConditionalUserProperty0.mTriggeredEventParams;
        if(bundle2 != null) {
            bundle0.putBundle("triggered_event_params", bundle2);
        }
        bundle0.putLong("time_to_live", appMeasurement$ConditionalUserProperty0.mTimeToLive);
        String s6 = appMeasurement$ConditionalUserProperty0.mExpiredEventName;
        if(s6 != null) {
            bundle0.putString("expired_event_name", s6);
        }
        Bundle bundle3 = appMeasurement$ConditionalUserProperty0.mExpiredEventParams;
        if(bundle3 != null) {
            bundle0.putBundle("expired_event_params", bundle3);
        }
        bundle0.putLong("creation_timestamp", appMeasurement$ConditionalUserProperty0.mCreationTimestamp);
        bundle0.putBoolean("active", appMeasurement$ConditionalUserProperty0.mActive);
        bundle0.putLong("triggered_timestamp", appMeasurement$ConditionalUserProperty0.mTriggeredTimestamp);
        this.a.zza(bundle0);
    }

    public void setEventInterceptor(a a0) {
        this.a.zza(a0);
    }

    public void unregisterOnMeasurementEventListener(b b0) {
        this.a.zzb(b0);
    }
}

