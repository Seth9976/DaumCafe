package com.google.android.gms.measurement.internal;

import B4.b;
import B4.c;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.collection.f;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.A0;
import com.google.android.gms.internal.measurement.r0;
import com.google.android.gms.internal.measurement.t0;
import com.google.android.gms.internal.measurement.z0;
import com.google.android.gms.internal.measurement.zzdd;
import java.util.Map;
import u4.s;

@DynamiteApi
public class AppMeasurementDynamiteService extends r0 {
    public D2 a;
    public final f b;

    public AppMeasurementDynamiteService() {
        super();
        this.a = null;
        this.b = new f();
    }

    public final void b() {
        if(this.a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void beginAdUnitExposure(String s, long v) {
        this.b();
        this.a.zze().zza(s, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
        this.b();
        this.a.zzp().zza(s, s1, bundle0);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void clearMeasurementEnabled(long v) {
        this.b();
        this.a.zzp().zza(null);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void endAdUnitExposure(String s, long v) {
        this.b();
        this.a.zze().zzb(s, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void generateEventId(t0 t00) {
        this.b();
        long v = this.a.zzt().zzm();
        this.b();
        this.a.zzt().zza(t00, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getAppInstanceId(t0 t00) {
        this.b();
        this.a.zzl().zzb(new a3(this, t00));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getCachedAppInstanceId(t0 t00) {
        this.b();
        String s = this.a.zzp().zzae();
        this.b();
        this.a.zzt().zza(t00, s);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getConditionalUserProperties(String s, String s1, t0 t00) {
        this.b();
        this.a.zzl().zzb(new c5(this, t00, s, s1));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getCurrentScreenClass(t0 t00) {
        this.b();
        String s = this.a.zzp().zzaf();
        this.b();
        this.a.zzt().zza(t00, s);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getCurrentScreenName(t0 t00) {
        this.b();
        String s = this.a.zzp().zzag();
        this.b();
        this.a.zzt().zza(t00, s);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getGmpAppId(t0 t00) {
        this.b();
        String s = this.a.zzp().zzah();
        this.b();
        this.a.zzt().zza(t00, s);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getMaxUserProperties(String s, t0 t00) {
        this.b();
        this.a.zzp();
        s.checkNotEmpty(s);
        this.b();
        this.a.zzt().zza(t00, 25);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getSessionId(t0 t00) {
        this.b();
        o3 o30 = this.a.zzp();
        o30.zzl().zzb(new R3(o30, t00));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getTestFlag(t0 t00, int v) {
        this.b();
        switch(v) {
            case 0: {
                this.a.zzt().zza(t00, this.a.zzp().zzai());
                return;
            }
            case 1: {
                this.a.zzt().zza(t00, ((long)this.a.zzp().zzad()));
                return;
            }
            case 2: {
                H5 h50 = this.a.zzt();
                double f = (double)this.a.zzp().zzab();
                Bundle bundle0 = new Bundle();
                bundle0.putDouble("r", f);
                try {
                    t00.zza(bundle0);
                }
                catch(RemoteException remoteException0) {
                    h50.a.zzj().zzu().zza("Error returning double value to wrapper", remoteException0);
                }
                return;
            }
            case 3: {
                this.a.zzt().zza(t00, ((int)this.a.zzp().zzac()));
                return;
            }
            case 4: {
                this.a.zzt().zza(t00, this.a.zzp().zzaa().booleanValue());
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void getUserProperties(String s, String s1, boolean z, t0 t00) {
        this.b();
        this.a.zzl().zzb(new b4(this, t00, s, s1, z));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void initForTests(Map map0) {
        this.b();
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void initialize(b b0, zzdd zzdd0, long v) {
        D2 d20 = this.a;
        if(d20 == null) {
            this.a = D2.zza(((Context)s.checkNotNull(((Context)c.unwrap(b0)))), zzdd0, v);
            return;
        }
        d20.zzj().zzu().zza("Attempting to initialize multiple times");
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void isDataCollectionEnabled(t0 t00) {
        this.b();
        this.a.zzl().zzb(new C4(this, t00));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void logEvent(String s, String s1, Bundle bundle0, boolean z, boolean z1, long v) {
        this.b();
        this.a.zzp().zza(s, s1, bundle0, z, z1, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void logEventAndBundle(String s, String s1, Bundle bundle0, t0 t00, long v) {
        this.b();
        s.checkNotEmpty(s1);
        (bundle0 == null ? new Bundle() : new Bundle(bundle0)).putString("_o", "app");
        zzbe zzbe0 = new zzbe(s1, new zzaz(bundle0), "app", v);
        this.a.zzl().zzb(new z2(this, t00, zzbe0, s));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void logHealthData(int v, String s, b b0, b b1, b b2) {
        this.b();
        Object object0 = null;
        Object object1 = b0 == null ? null : c.unwrap(b0);
        Object object2 = b1 == null ? null : c.unwrap(b1);
        if(b2 != null) {
            object0 = c.unwrap(b2);
        }
        this.a.zzj().f(v, true, false, s, object1, object2, object0);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivityCreated(b b0, Bundle bundle0, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivityCreated(((Activity)c.unwrap(b0)), bundle0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivityDestroyed(b b0, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivityDestroyed(((Activity)c.unwrap(b0)));
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivityPaused(b b0, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivityPaused(((Activity)c.unwrap(b0)));
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivityResumed(b b0, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivityResumed(((Activity)c.unwrap(b0)));
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivitySaveInstanceState(b b0, t0 t00, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        Bundle bundle0 = new Bundle();
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivitySaveInstanceState(((Activity)c.unwrap(b0)), bundle0);
        }
        try {
            t00.zza(bundle0);
        }
        catch(RemoteException remoteException0) {
            this.a.zzj().zzu().zza("Error returning bundle value to wrapper", remoteException0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivityStarted(b b0, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivityStarted(((Activity)c.unwrap(b0)));
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void onActivityStopped(b b0, long v) {
        this.b();
        Y3 y30 = this.a.zzp().c;
        if(y30 != null) {
            this.a.zzp().zzak();
            y30.onActivityStopped(((Activity)c.unwrap(b0)));
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void performAction(Bundle bundle0, t0 t00, long v) {
        this.b();
        t00.zza(null);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void registerOnMeasurementEventListener(z0 z00) {
        j3 j30;
        this.b();
        f f0 = this.b;
        __monitor_enter(f0);
        try {
            Integer integer0 = z00.zza();
            j30 = (j3)this.b.get(integer0);
            if(j30 == null) {
                j30 = new a(this, z00);
                Integer integer1 = z00.zza();
                this.b.put(integer1, j30);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(f0);
            throw throwable0;
        }
        __monitor_exit(f0);
        this.a.zzp().zza(j30);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void resetAnalyticsData(long v) {
        this.b();
        o3 o30 = this.a.zzp();
        o30.i(null);
        o30.zzl().zzb(new K3(o30, v));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setConditionalUserProperty(Bundle bundle0, long v) {
        this.b();
        if(bundle0 == null) {
            this.a.zzj().zzg().zza("Conditional user property must not be null");
            return;
        }
        this.a.zzp().zza(bundle0, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setConsent(Bundle bundle0, long v) {
        this.b();
        o3 o30 = this.a.zzp();
        o30.zzl().zzc(new u3(o30, bundle0, v));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setConsentThirdParty(Bundle bundle0, long v) {
        this.b();
        this.a.zzp().d(bundle0, -20, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setCurrentScreen(b b0, String s, String s1, long v) {
        this.b();
        this.a.zzq().zza(((Activity)c.unwrap(b0)), s, s1);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setDataCollectionEnabled(boolean z) {
        this.b();
        o3 o30 = this.a.zzp();
        o30.zzu();
        o30.zzl().zzb(new D3(o30, z));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setDefaultEventParameters(Bundle bundle0) {
        this.b();
        o3 o30 = this.a.zzp();
        Bundle bundle1 = bundle0 == null ? null : new Bundle(bundle0);
        o30.zzl().zzb(new r3(o30, bundle1));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setEventInterceptor(z0 z00) {
        this.b();
        com.google.android.gms.measurement.internal.b b0 = new com.google.android.gms.measurement.internal.b(this, z00);
        if(this.a.zzl().zzg()) {
            this.a.zzp().zza(b0);
            return;
        }
        this.a.zzl().zzb(new A3(this, b0));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setInstanceIdProvider(A0 a00) {
        this.b();
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setMeasurementEnabled(boolean z, long v) {
        this.b();
        this.a.zzp().zza(Boolean.valueOf(z));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setMinimumSessionDuration(long v) {
        this.b();
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setSessionTimeoutDuration(long v) {
        this.b();
        o3 o30 = this.a.zzp();
        o30.zzl().zzb(new F3(o30, v));
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setUserId(String s, long v) {
        this.b();
        o3 o30 = this.a.zzp();
        if(s != null && TextUtils.isEmpty(s)) {
            o30.a.zzj().zzu().zza("User ID must be non-empty or null");
            return;
        }
        o30.zzl().zzb(new v3(o30, s));
        o30.zza(null, "_id", s, true, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void setUserProperty(String s, String s1, b b0, boolean z, long v) {
        this.b();
        Object object0 = c.unwrap(b0);
        this.a.zzp().zza(s, s1, object0, z, v);
    }

    @Override  // com.google.android.gms.internal.measurement.r0
    public void unregisterOnMeasurementEventListener(z0 z00) {
        j3 j30;
        this.b();
        f f0 = this.b;
        __monitor_enter(f0);
        try {
            Integer integer0 = z00.zza();
            j30 = (j3)this.b.remove(integer0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(f0);
            throw throwable0;
        }
        __monitor_exit(f0);
        if(j30 == null) {
            j30 = new a(this, z00);
        }
        this.a.zzp().zzb(j30);
    }
}

