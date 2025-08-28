package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import u4.s;

public final class b2 extends b3 {
    public SharedPreferences c;
    public final Object d;
    public SharedPreferences e;
    public String f;
    public boolean g;
    public long h;
    public static final Pair i;
    public f2 zzb;
    public final g2 zzc;
    public final g2 zzd;
    public final h2 zze;
    public final g2 zzf;
    public final e2 zzg;
    public final h2 zzh;
    public final d2 zzi;
    public final e2 zzj;
    public final g2 zzk;
    public final g2 zzl;
    public boolean zzm;
    public e2 zzn;
    public e2 zzo;
    public g2 zzp;
    public final h2 zzq;
    public final h2 zzr;
    public final g2 zzs;
    public final d2 zzt;

    static {
        b2.i = new Pair("", 0L);
    }

    public b2(D2 d20) {
        super(d20);
        this.d = new Object();
        this.zzf = new g2(this, "session_timeout", 1800000L);
        this.zzg = new e2(this, "start_new_session", true);
        this.zzk = new g2(this, "last_pause_time", 0L);
        this.zzl = new g2(this, "session_id", 0L);
        this.zzh = new h2(this, "non_personalized_ads", null);
        this.zzi = new d2(this, "last_received_uri_timestamps_by_source", null);
        this.zzj = new e2(this, "allow_remote_dynamite", false);
        this.zzc = new g2(this, "first_open_time", 0L);
        this.zzd = new g2(this, "app_install_time", 0L);
        this.zze = new h2(this, "app_instance_id", null);
        this.zzn = new e2(this, "app_backgrounded", false);
        this.zzo = new e2(this, "deep_link_retrieval_complete", false);
        this.zzp = new g2(this, "deep_link_retrieval_attempts", 0L);
        this.zzq = new h2(this, "firebase_feature_rollouts", null);
        this.zzr = new h2(this, "deferred_attribution_cache", null);
        this.zzs = new g2(this, "deferred_attribution_cache_timestamp", 0L);
        this.zzt = new d2(this, "default_event_parameters", null);
    }

    @Override  // com.google.android.gms.measurement.internal.b3
    public final boolean b() {
        return true;
    }

    public final boolean c(long v) {
        return v - this.zzf.zza() > this.zzk.zza();
    }

    public final void d(boolean z) {
        this.zzt();
        this.zzj().zzp().zza("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor sharedPreferences$Editor0 = this.f().edit();
        sharedPreferences$Editor0.putBoolean("deferred_analytics_collection", z);
        sharedPreferences$Editor0.apply();
    }

    public final SharedPreferences e() {
        this.zzt();
        this.a();
        if(this.e == null) {
            Object object0 = this.d;
            __monitor_enter(object0);
            try {
                if(this.e == null) {
                    String s = this.zza().getPackageName();
                    this.e = this.zza().getSharedPreferences(s + "_preferences", 0);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.e;
    }

    public final SharedPreferences f() {
        this.zzt();
        this.a();
        s.checkNotNull(this.c);
        return this.c;
    }

    public final SparseArray g() {
        Bundle bundle0 = this.zzi.zza();
        if(bundle0 == null) {
            return new SparseArray();
        }
        int[] arr_v = bundle0.getIntArray("uriSources");
        long[] arr_v1 = bundle0.getLongArray("uriTimestamps");
        if(arr_v != null && arr_v1 != null) {
            if(arr_v.length != arr_v1.length) {
                this.zzj().zzg().zza("Trigger URI source and timestamp array lengths do not match");
                return new SparseArray();
            }
            SparseArray sparseArray0 = new SparseArray();
            for(int v = 0; v < arr_v.length; ++v) {
                sparseArray0.put(arr_v[v], ((long)arr_v1[v]));
            }
            return sparseArray0;
        }
        return new SparseArray();
    }

    public final f3 h() {
        this.zzt();
        return f3.zza(this.f().getString("consent_settings", "G1"), this.f().getInt("consent_source", 100));
    }

    @Override  // com.google.android.gms.measurement.internal.b3
    public final void zzaa() {
        SharedPreferences sharedPreferences0 = this.zza().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences0;
        boolean z = sharedPreferences0.getBoolean("has_been_opened", false);
        this.zzm = z;
        if(!z) {
            SharedPreferences.Editor sharedPreferences$Editor0 = this.c.edit();
            sharedPreferences$Editor0.putBoolean("has_been_opened", true);
            sharedPreferences$Editor0.apply();
        }
        this.zzb = new f2(this, Math.max(0L, ((long)(((Long)D.zzc.zza(null))))));
    }
}

