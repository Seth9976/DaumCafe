package com.google.android.gms.internal.measurement;

import B4.a;
import B4.b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;

public abstract class r0 extends Z implements s0 {
    public r0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override  // com.google.android.gms.internal.measurement.Z
    public final boolean a(int v, Parcel parcel0, Parcel parcel1) {
        t0 t01;
        t0 t00 = null;
        switch(v) {
            case 1: {
                b b0 = a.asInterface(parcel0.readStrongBinder());
                zzdd zzdd0 = (zzdd)Y.zza(parcel0, zzdd.CREATOR);
                long v1 = parcel0.readLong();
                Y.zzb(parcel0);
                this.initialize(b0, zzdd0, v1);
                break;
            }
            case 2: {
                String s = parcel0.readString();
                String s1 = parcel0.readString();
                Bundle bundle0 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                boolean z = Y.zzc(parcel0);
                boolean z1 = Y.zzc(parcel0);
                long v2 = parcel0.readLong();
                Y.zzb(parcel0);
                this.logEvent(s, s1, bundle0, z, z1, v2);
                break;
            }
            case 3: {
                String s2 = parcel0.readString();
                String s3 = parcel0.readString();
                Bundle bundle1 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                IBinder iBinder0 = parcel0.readStrongBinder();
                if(iBinder0 == null) {
                    t01 = null;
                }
                else {
                    IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t0 t02 = iInterface0 instanceof t0 ? ((t0)iInterface0) : new v0(iBinder0);
                    t01 = t02;
                }
                long v3 = parcel0.readLong();
                Y.zzb(parcel0);
                this.logEventAndBundle(s2, s3, bundle1, t01, v3);
                break;
            }
            case 4: {
                String s4 = parcel0.readString();
                String s5 = parcel0.readString();
                b b1 = a.asInterface(parcel0.readStrongBinder());
                boolean z2 = Y.zzc(parcel0);
                long v4 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setUserProperty(s4, s5, b1, z2, v4);
                break;
            }
            case 5: {
                String s6 = parcel0.readString();
                String s7 = parcel0.readString();
                boolean z3 = Y.zzc(parcel0);
                IBinder iBinder1 = parcel0.readStrongBinder();
                if(iBinder1 != null) {
                    IInterface iInterface1 = iBinder1.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface1 instanceof t0 ? ((t0)iInterface1) : new v0(iBinder1);
                }
                Y.zzb(parcel0);
                this.getUserProperties(s6, s7, z3, t00);
                break;
            }
            case 6: {
                String s8 = parcel0.readString();
                IBinder iBinder2 = parcel0.readStrongBinder();
                if(iBinder2 != null) {
                    IInterface iInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface2 instanceof t0 ? ((t0)iInterface2) : new v0(iBinder2);
                }
                Y.zzb(parcel0);
                this.getMaxUserProperties(s8, t00);
                break;
            }
            case 7: {
                String s9 = parcel0.readString();
                long v5 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setUserId(s9, v5);
                break;
            }
            case 8: {
                Bundle bundle2 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                long v6 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setConditionalUserProperty(bundle2, v6);
                break;
            }
            case 9: {
                String s10 = parcel0.readString();
                String s11 = parcel0.readString();
                Bundle bundle3 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                Y.zzb(parcel0);
                this.clearConditionalUserProperty(s10, s11, bundle3);
                break;
            }
            case 10: {
                String s12 = parcel0.readString();
                String s13 = parcel0.readString();
                IBinder iBinder3 = parcel0.readStrongBinder();
                if(iBinder3 != null) {
                    IInterface iInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface3 instanceof t0 ? ((t0)iInterface3) : new v0(iBinder3);
                }
                Y.zzb(parcel0);
                this.getConditionalUserProperties(s12, s13, t00);
                break;
            }
            case 11: {
                boolean z4 = Y.zzc(parcel0);
                long v7 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setMeasurementEnabled(z4, v7);
                break;
            }
            case 12: {
                long v8 = parcel0.readLong();
                Y.zzb(parcel0);
                this.resetAnalyticsData(v8);
                break;
            }
            case 13: {
                long v9 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setMinimumSessionDuration(v9);
                break;
            }
            case 14: {
                long v10 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setSessionTimeoutDuration(v10);
                break;
            }
            case 15: {
                b b2 = a.asInterface(parcel0.readStrongBinder());
                String s14 = parcel0.readString();
                String s15 = parcel0.readString();
                long v11 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setCurrentScreen(b2, s14, s15, v11);
                break;
            }
            case 16: {
                IBinder iBinder4 = parcel0.readStrongBinder();
                if(iBinder4 != null) {
                    IInterface iInterface4 = iBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface4 instanceof t0 ? ((t0)iInterface4) : new v0(iBinder4);
                }
                Y.zzb(parcel0);
                this.getCurrentScreenName(t00);
                break;
            }
            case 17: {
                IBinder iBinder5 = parcel0.readStrongBinder();
                if(iBinder5 != null) {
                    IInterface iInterface5 = iBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface5 instanceof t0 ? ((t0)iInterface5) : new v0(iBinder5);
                }
                Y.zzb(parcel0);
                this.getCurrentScreenClass(t00);
                break;
            }
            case 18: {
                IBinder iBinder6 = parcel0.readStrongBinder();
                if(iBinder6 != null) {
                    IInterface iInterface6 = iBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    t00 = iInterface6 instanceof A0 ? ((A0)iInterface6) : new C0(iBinder6, "com.google.android.gms.measurement.api.internal.IStringProvider");  // 初始化器: Lcom/google/android/gms/internal/measurement/X;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
                }
                Y.zzb(parcel0);
                this.setInstanceIdProvider(((A0)t00));
                break;
            }
            case 19: {
                IBinder iBinder7 = parcel0.readStrongBinder();
                if(iBinder7 != null) {
                    IInterface iInterface7 = iBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface7 instanceof t0 ? ((t0)iInterface7) : new v0(iBinder7);
                }
                Y.zzb(parcel0);
                this.getCachedAppInstanceId(t00);
                break;
            }
            case 20: {
                IBinder iBinder8 = parcel0.readStrongBinder();
                if(iBinder8 != null) {
                    IInterface iInterface8 = iBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface8 instanceof t0 ? ((t0)iInterface8) : new v0(iBinder8);
                }
                Y.zzb(parcel0);
                this.getAppInstanceId(t00);
                break;
            }
            case 21: {
                IBinder iBinder9 = parcel0.readStrongBinder();
                if(iBinder9 != null) {
                    IInterface iInterface9 = iBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface9 instanceof t0 ? ((t0)iInterface9) : new v0(iBinder9);
                }
                Y.zzb(parcel0);
                this.getGmpAppId(t00);
                break;
            }
            case 22: {
                IBinder iBinder10 = parcel0.readStrongBinder();
                if(iBinder10 != null) {
                    IInterface iInterface10 = iBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface10 instanceof t0 ? ((t0)iInterface10) : new v0(iBinder10);
                }
                Y.zzb(parcel0);
                this.generateEventId(t00);
                break;
            }
            case 23: {
                String s16 = parcel0.readString();
                long v12 = parcel0.readLong();
                Y.zzb(parcel0);
                this.beginAdUnitExposure(s16, v12);
                break;
            }
            case 24: {
                String s17 = parcel0.readString();
                long v13 = parcel0.readLong();
                Y.zzb(parcel0);
                this.endAdUnitExposure(s17, v13);
                break;
            }
            case 25: {
                b b3 = a.asInterface(parcel0.readStrongBinder());
                long v14 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivityStarted(b3, v14);
                break;
            }
            case 26: {
                b b4 = a.asInterface(parcel0.readStrongBinder());
                long v15 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivityStopped(b4, v15);
                break;
            }
            case 27: {
                b b5 = a.asInterface(parcel0.readStrongBinder());
                Bundle bundle4 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                long v16 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivityCreated(b5, bundle4, v16);
                break;
            }
            case 28: {
                b b6 = a.asInterface(parcel0.readStrongBinder());
                long v17 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivityDestroyed(b6, v17);
                break;
            }
            case 29: {
                b b7 = a.asInterface(parcel0.readStrongBinder());
                long v18 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivityPaused(b7, v18);
                break;
            }
            case 30: {
                b b8 = a.asInterface(parcel0.readStrongBinder());
                long v19 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivityResumed(b8, v19);
                break;
            }
            case 0x1F: {
                b b9 = a.asInterface(parcel0.readStrongBinder());
                IBinder iBinder11 = parcel0.readStrongBinder();
                if(iBinder11 != null) {
                    IInterface iInterface11 = iBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface11 instanceof t0 ? ((t0)iInterface11) : new v0(iBinder11);
                }
                long v20 = parcel0.readLong();
                Y.zzb(parcel0);
                this.onActivitySaveInstanceState(b9, t00, v20);
                break;
            }
            case 0x20: {
                Bundle bundle5 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                IBinder iBinder12 = parcel0.readStrongBinder();
                if(iBinder12 != null) {
                    IInterface iInterface12 = iBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface12 instanceof t0 ? ((t0)iInterface12) : new v0(iBinder12);
                }
                long v21 = parcel0.readLong();
                Y.zzb(parcel0);
                this.performAction(bundle5, t00, v21);
                break;
            }
            case 33: {
                int v22 = parcel0.readInt();
                String s18 = parcel0.readString();
                b b10 = a.asInterface(parcel0.readStrongBinder());
                b b11 = a.asInterface(parcel0.readStrongBinder());
                b b12 = a.asInterface(parcel0.readStrongBinder());
                Y.zzb(parcel0);
                this.logHealthData(v22, s18, b10, b11, b12);
                break;
            }
            case 34: {
                IBinder iBinder13 = parcel0.readStrongBinder();
                if(iBinder13 != null) {
                    IInterface iInterface13 = iBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    t00 = iInterface13 instanceof z0 ? ((z0)iInterface13) : new B0(iBinder13);
                }
                Y.zzb(parcel0);
                this.setEventInterceptor(((z0)t00));
                break;
            }
            case 35: {
                IBinder iBinder14 = parcel0.readStrongBinder();
                if(iBinder14 != null) {
                    IInterface iInterface14 = iBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    t00 = iInterface14 instanceof z0 ? ((z0)iInterface14) : new B0(iBinder14);
                }
                Y.zzb(parcel0);
                this.registerOnMeasurementEventListener(((z0)t00));
                break;
            }
            case 36: {
                IBinder iBinder15 = parcel0.readStrongBinder();
                if(iBinder15 != null) {
                    IInterface iInterface15 = iBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    t00 = iInterface15 instanceof z0 ? ((z0)iInterface15) : new B0(iBinder15);
                }
                Y.zzb(parcel0);
                this.unregisterOnMeasurementEventListener(((z0)t00));
                break;
            }
            case 37: {
                HashMap hashMap0 = Y.zza(parcel0);
                Y.zzb(parcel0);
                this.initForTests(hashMap0);
                break;
            }
            case 38: {
                IBinder iBinder16 = parcel0.readStrongBinder();
                if(iBinder16 != null) {
                    IInterface iInterface16 = iBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface16 instanceof t0 ? ((t0)iInterface16) : new v0(iBinder16);
                }
                int v23 = parcel0.readInt();
                Y.zzb(parcel0);
                this.getTestFlag(t00, v23);
                break;
            }
            case 39: {
                boolean z5 = Y.zzc(parcel0);
                Y.zzb(parcel0);
                this.setDataCollectionEnabled(z5);
                break;
            }
            case 40: {
                IBinder iBinder17 = parcel0.readStrongBinder();
                if(iBinder17 != null) {
                    IInterface iInterface17 = iBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface17 instanceof t0 ? ((t0)iInterface17) : new v0(iBinder17);
                }
                Y.zzb(parcel0);
                this.isDataCollectionEnabled(t00);
                break;
            }
            case 42: {
                Bundle bundle6 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                Y.zzb(parcel0);
                this.setDefaultEventParameters(bundle6);
                break;
            }
            case 43: {
                long v24 = parcel0.readLong();
                Y.zzb(parcel0);
                this.clearMeasurementEnabled(v24);
                break;
            }
            case 44: {
                Bundle bundle7 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                long v25 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setConsent(bundle7, v25);
                break;
            }
            case 45: {
                Bundle bundle8 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
                long v26 = parcel0.readLong();
                Y.zzb(parcel0);
                this.setConsentThirdParty(bundle8, v26);
                break;
            }
            case 46: {
                IBinder iBinder18 = parcel0.readStrongBinder();
                if(iBinder18 != null) {
                    IInterface iInterface18 = iBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    t00 = iInterface18 instanceof t0 ? ((t0)iInterface18) : new v0(iBinder18);
                }
                Y.zzb(parcel0);
                this.getSessionId(t00);
                break;
            }
            default: {
                return false;
            }
        }
        parcel1.writeNoException();
        return true;
    }

    public static s0 asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterface0 instanceof s0 ? ((s0)iInterface0) : new u0(iBinder0, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");  // 初始化器: Lcom/google/android/gms/internal/measurement/X;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
    }

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void beginAdUnitExposure(String arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void clearConditionalUserProperty(String arg1, String arg2, Bundle arg3);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void clearMeasurementEnabled(long arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void endAdUnitExposure(String arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void generateEventId(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getAppInstanceId(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getCachedAppInstanceId(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getConditionalUserProperties(String arg1, String arg2, t0 arg3);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getCurrentScreenClass(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getCurrentScreenName(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getGmpAppId(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getMaxUserProperties(String arg1, t0 arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getSessionId(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getTestFlag(t0 arg1, int arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void getUserProperties(String arg1, String arg2, boolean arg3, t0 arg4);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void initForTests(Map arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void initialize(b arg1, zzdd arg2, long arg3);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void isDataCollectionEnabled(t0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void logEvent(String arg1, String arg2, Bundle arg3, boolean arg4, boolean arg5, long arg6);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void logEventAndBundle(String arg1, String arg2, Bundle arg3, t0 arg4, long arg5);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void logHealthData(int arg1, String arg2, b arg3, b arg4, b arg5);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivityCreated(b arg1, Bundle arg2, long arg3);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivityDestroyed(b arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivityPaused(b arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivityResumed(b arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivitySaveInstanceState(b arg1, t0 arg2, long arg3);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivityStarted(b arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void onActivityStopped(b arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void performAction(Bundle arg1, t0 arg2, long arg3);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void registerOnMeasurementEventListener(z0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void resetAnalyticsData(long arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setConditionalUserProperty(Bundle arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setConsent(Bundle arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setConsentThirdParty(Bundle arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setCurrentScreen(b arg1, String arg2, String arg3, long arg4);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setDataCollectionEnabled(boolean arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setDefaultEventParameters(Bundle arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setEventInterceptor(z0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setInstanceIdProvider(A0 arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setMeasurementEnabled(boolean arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setMinimumSessionDuration(long arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setSessionTimeoutDuration(long arg1);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setUserId(String arg1, long arg2);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void setUserProperty(String arg1, String arg2, b arg3, boolean arg4, long arg5);

    @Override  // com.google.android.gms.internal.measurement.s0
    public abstract void unregisterOnMeasurementEventListener(z0 arg1);
}

