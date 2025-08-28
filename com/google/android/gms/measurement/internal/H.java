package com.google.android.gms.measurement.internal;

import A4.c;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.c6;
import java.lang.reflect.InvocationTargetException;
import u4.s;
import y4.f;
import y4.n;

public final class h extends c3 {
    public Boolean b;
    public String c;
    public j d;
    public Boolean e;

    public final int a(String s, boolean z) {
        if(c6.zza() && this.zze().zzf(null, D.zzcu)) {
            return z ? this.zza(s, D.zzar, 100, 500) : 500;
        }
        return 100;
    }

    public final String b(String s) {
        try {
            String s1 = (String)Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, s, "");
            s.checkNotNull(s1);
            return s1;
        }
        catch(ClassNotFoundException classNotFoundException0) {
            this.zzj().zzg().zza("Could not find SystemProperties class", classNotFoundException0);
            return "";
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            this.zzj().zzg().zza("Could not find SystemProperties.get() method", noSuchMethodException0);
            return "";
        }
        catch(IllegalAccessException illegalAccessException0) {
            this.zzj().zzg().zza("Could not access SystemProperties.get()", illegalAccessException0);
            return "";
        }
        catch(InvocationTargetException invocationTargetException0) {
            this.zzj().zzg().zza("SystemProperties.get() threw an exception", invocationTargetException0);
            return "";
        }
    }

    public final Boolean c(String s) {
        s.checkNotEmpty(s);
        Bundle bundle0 = this.d();
        if(bundle0 == null) {
            this.zzj().zzg().zza("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        return bundle0.containsKey(s) ? Boolean.valueOf(bundle0.getBoolean(s)) : null;
    }

    public final Bundle d() {
        try {
            if(this.zza().getPackageManager() == null) {
                this.zzj().zzg().zza("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo0 = c.packageManager(this.zza()).getApplicationInfo(this.zza().getPackageName(), 0x80);
            if(applicationInfo0 == null) {
                this.zzj().zzg().zza("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return applicationInfo0.metaData;
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
        }
        this.zzj().zzg().zza("Failed to load metadata: Package name not found", packageManager$NameNotFoundException0);
        return null;
    }

    public final double zza(String s, G1 g10) {
        if(s == null) {
            return (double)(((Double)g10.zza(null)));
        }
        String s1 = this.d.zza(s, g10.zza());
        if(TextUtils.isEmpty(s1)) {
            return (double)(((Double)g10.zza(null)));
        }
        try {
            return (double)(((Double)g10.zza(Double.parseDouble(s1))));
        }
        catch(NumberFormatException unused_ex) {
            return (double)(((Double)g10.zza(null)));
        }
    }

    public final int zza(String s, G1 g10, int v, int v1) {
        return Math.max(Math.min(this.zzb(s, g10), v1), v);
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final boolean zza(G1 g10) {
        return this.zzf(null, g10);
    }

    public final int zzb(String s) {
        return this.zza(s, D.zzai, 25, 100);
    }

    public final int zzb(String s, G1 g10) {
        if(s == null) {
            return (int)(((Integer)g10.zza(null)));
        }
        String s1 = this.d.zza(s, g10.zza());
        if(TextUtils.isEmpty(s1)) {
            return (int)(((Integer)g10.zza(null)));
        }
        try {
            return (int)(((Integer)g10.zza(Integer.parseInt(s1))));
        }
        catch(NumberFormatException unused_ex) {
            return (int)(((Integer)g10.zza(null)));
        }
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    public final int zzc(String s) {
        return this.zzb(s, D.zzo);
    }

    public final long zzc(String s, G1 g10) {
        if(s == null) {
            return (long)(((Long)g10.zza(null)));
        }
        String s1 = this.d.zza(s, g10.zza());
        if(TextUtils.isEmpty(s1)) {
            return (long)(((Long)g10.zza(null)));
        }
        try {
            return (long)(((Long)g10.zza(Long.parseLong(s1))));
        }
        catch(NumberFormatException unused_ex) {
            return (long)(((Long)g10.zza(null)));
        }
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    public final String zzd(String s, G1 g10) {
        return s == null ? ((String)g10.zza(null)) : ((String)g10.zza(this.d.zza(s, g10.zza())));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    public final boolean zze(String s, G1 g10) {
        return this.zzf(s, g10);
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    public final boolean zzf(String s, G1 g10) {
        if(s == null) {
            return ((Boolean)g10.zza(null)).booleanValue();
        }
        String s1 = this.d.zza(s, g10.zza());
        return TextUtils.isEmpty(s1) ? ((Boolean)g10.zza(null)).booleanValue() : ((Boolean)g10.zza(Boolean.valueOf("1".equals(s1)))).booleanValue();
    }

    // 去混淆评级： 低(20)
    public final int zzg() {
        return this.zzq().zza(201500000, true) ? 100 : 25;
    }

    public static long zzh() {
        return (long)(((Long)D.zzd.zza(null)));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    public final boolean zzi(String s) {
        return "1".equals(this.d.zza(s, "gaia_collection_enabled"));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    public final boolean zzj(String s) {
        return "1".equals(this.d.zza(s, "measurement.event_sampling_enabled"));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    public static long zzm() {
        return (long)(((Long)D.zzad.zza(null)));
    }

    public final String zzn() {
        return this.b("debug.firebase.analytics.app");
    }

    public final String zzo() {
        return this.b("debug.deferred.deeplink");
    }

    public final String zzp() {
        return this.c;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzt() {
        super.zzt();
    }

    public final boolean zzu() {
        Boolean boolean0 = this.c("google_analytics_adid_collection_enabled");
        return boolean0 == null || boolean0.booleanValue();
    }

    public final boolean zzv() {
        Boolean boolean0 = this.c("google_analytics_automatic_screen_reporting_enabled");
        return boolean0 == null || boolean0.booleanValue();
    }

    public final boolean zzw() {
        Boolean boolean0 = this.c("firebase_analytics_collection_deactivated");
        return boolean0 != null && boolean0.booleanValue();
    }

    public final boolean zzx() {
        if(this.b == null) {
            Boolean boolean0 = this.c("app_measurement_lite");
            this.b = boolean0;
            if(boolean0 == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !this.a.zzag();
    }

    public final boolean zzy() {
        if(this.e == null) {
            __monitor_enter(this);
            try {
                if(this.e == null) {
                    ApplicationInfo applicationInfo0 = this.zza().getApplicationInfo();
                    String s = n.getMyProcessName();
                    if(applicationInfo0 != null) {
                        this.e = Boolean.valueOf(applicationInfo0.processName != null && applicationInfo0.processName.equals(s));
                    }
                    if(this.e == null) {
                        this.e = Boolean.TRUE;
                        this.zzj().zzg().zza("My process not in the list of running processes");
                    }
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return this.e.booleanValue();
    }
}

