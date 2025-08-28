package com.google.firebase.analytics;

import B5.b;
import B5.c;
import B5.d;
import B5.e;
import N4.j;
import N4.m;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.H0;
import com.google.android.gms.measurement.internal.a4;
import com.google.firebase.installations.a;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u4.s;

public final class FirebaseAnalytics {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class ConsentStatus extends Enum {
        public static final enum ConsentStatus DENIED;
        public static final enum ConsentStatus GRANTED;
        private static final ConsentStatus[] zza;

        static {
            ConsentStatus.GRANTED = new ConsentStatus("GRANTED", 0);
            ConsentStatus.DENIED = new ConsentStatus("DENIED", 1);
            ConsentStatus.zza = new ConsentStatus[]{ConsentStatus.GRANTED, ConsentStatus.DENIED};
        }

        private ConsentStatus(String s, int v) {
            super(s, v);
        }

        public static ConsentStatus valueOf(String s) {
            return (ConsentStatus)Enum.valueOf(ConsentStatus.class, s);
        }

        public static ConsentStatus[] values() {
            return (ConsentStatus[])ConsentStatus.zza.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class ConsentType extends Enum {
        public static final enum ConsentType AD_PERSONALIZATION;
        public static final enum ConsentType AD_STORAGE;
        public static final enum ConsentType AD_USER_DATA;
        public static final enum ConsentType ANALYTICS_STORAGE;
        private static final ConsentType[] zza;

        static {
            ConsentType.AD_STORAGE = new ConsentType("AD_STORAGE", 0);
            ConsentType.ANALYTICS_STORAGE = new ConsentType("ANALYTICS_STORAGE", 1);
            ConsentType.AD_USER_DATA = new ConsentType("AD_USER_DATA", 2);
            ConsentType.AD_PERSONALIZATION = new ConsentType("AD_PERSONALIZATION", 3);
            ConsentType.zza = new ConsentType[]{ConsentType.AD_STORAGE, ConsentType.ANALYTICS_STORAGE, ConsentType.AD_USER_DATA, ConsentType.AD_PERSONALIZATION};
        }

        private ConsentType(String s, int v) {
            super(s, v);
        }

        public static ConsentType valueOf(String s) {
            return (ConsentType)Enum.valueOf(ConsentType.class, s);
        }

        public static ConsentType[] values() {
            return (ConsentType[])ConsentType.zza.clone();
        }
    }

    public final H0 a;
    public c b;
    public static volatile FirebaseAnalytics c;

    public FirebaseAnalytics(H0 h00) {
        super();
        s.checkNotNull(h00);
        this.a = h00;
    }

    public final ExecutorService a() {
        Class class0 = FirebaseAnalytics.class;
        __monitor_enter(class0);
        try {
            if(this.b == null) {
                this.b = new c(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));  // 初始化器: Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return this.b;
    }

    public final j getAppInstanceId() {
        try {
            return m.call(this.a(), new b(this));
        }
        catch(RuntimeException runtimeException0) {
            this.a.zza(5, "Failed to schedule task for getAppInstanceId", null, null, null);
            return m.forException(runtimeException0);
        }
    }

    @Keep
    public final String getFirebaseInstanceId() {
        try {
            return (String)m.await(a.getInstance().getId(), 30000L, TimeUnit.MILLISECONDS);
        }
        catch(ExecutionException executionException0) {
            throw new IllegalStateException(executionException0.getCause());
        }
        catch(TimeoutException unused_ex) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
        catch(InterruptedException interruptedException0) {
            throw new IllegalStateException(interruptedException0);
        }
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context0) {
        if(FirebaseAnalytics.c == null) {
            Class class0 = FirebaseAnalytics.class;
            __monitor_enter(class0);
            try {
                if(FirebaseAnalytics.c == null) {
                    FirebaseAnalytics.c = new FirebaseAnalytics(H0.zza(context0));
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return FirebaseAnalytics.c;
    }

    @Keep
    public static a4 getScionFrontendApiImplementation(Context context0, Bundle bundle0) {
        H0 h00 = H0.zza(context0, null, null, null, bundle0);
        return h00 == null ? null : new d(h00);
    }

    public final j getSessionId() {
        try {
            return m.call(this.a(), new e(this));
        }
        catch(RuntimeException runtimeException0) {
            this.a.zza(5, "Failed to schedule task for getSessionId", null, null, null);
            return m.forException(runtimeException0);
        }
    }

    public final void logEvent(String s, Bundle bundle0) {
        this.a.zza(s, bundle0);
    }

    public final void resetAnalyticsData() {
        this.a.zzj();
    }

    public final void setAnalyticsCollectionEnabled(boolean z) {
        this.a.zza(Boolean.valueOf(z));
    }

    public final void setConsent(Map map0) {
        Bundle bundle0 = new Bundle();
        ConsentStatus firebaseAnalytics$ConsentStatus0 = (ConsentStatus)map0.get(ConsentType.AD_STORAGE);
        if(firebaseAnalytics$ConsentStatus0 != null) {
            switch(firebaseAnalytics$ConsentStatus0.ordinal()) {
                case 0: {
                    bundle0.putString("ad_storage", "granted");
                    break;
                }
                case 1: {
                    bundle0.putString("ad_storage", "denied");
                }
            }
        }
        ConsentStatus firebaseAnalytics$ConsentStatus1 = (ConsentStatus)map0.get(ConsentType.ANALYTICS_STORAGE);
        if(firebaseAnalytics$ConsentStatus1 != null) {
            switch(firebaseAnalytics$ConsentStatus1.ordinal()) {
                case 0: {
                    bundle0.putString("analytics_storage", "granted");
                    break;
                }
                case 1: {
                    bundle0.putString("analytics_storage", "denied");
                }
            }
        }
        ConsentStatus firebaseAnalytics$ConsentStatus2 = (ConsentStatus)map0.get(ConsentType.AD_USER_DATA);
        if(firebaseAnalytics$ConsentStatus2 != null) {
            switch(firebaseAnalytics$ConsentStatus2.ordinal()) {
                case 0: {
                    bundle0.putString("ad_user_data", "granted");
                    break;
                }
                case 1: {
                    bundle0.putString("ad_user_data", "denied");
                }
            }
        }
        ConsentStatus firebaseAnalytics$ConsentStatus3 = (ConsentStatus)map0.get(ConsentType.AD_PERSONALIZATION);
        if(firebaseAnalytics$ConsentStatus3 != null) {
            switch(firebaseAnalytics$ConsentStatus3.ordinal()) {
                case 0: {
                    bundle0.putString("ad_personalization", "granted");
                    break;
                }
                case 1: {
                    bundle0.putString("ad_personalization", "denied");
                }
            }
        }
        this.a.zzc(bundle0);
    }

    @Keep
    @Deprecated
    public final void setCurrentScreen(Activity activity0, String s, String s1) {
        this.a.zza(activity0, s, s1);
    }

    public final void setDefaultEventParameters(Bundle bundle0) {
        this.a.zzd(bundle0);
    }

    public final void setSessionTimeoutDuration(long v) {
        this.a.zza(v);
    }

    public final void setUserId(String s) {
        this.a.zzd(s);
    }

    public final void setUserProperty(String s, String s1) {
        this.a.zzb(s, s1);
    }
}

