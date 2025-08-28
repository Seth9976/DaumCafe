package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import u4.s;
import y4.f;
import y4.i;

public final class j4 extends a1 {
    public volatile k4 c;
    public volatile k4 d;
    public k4 e;
    public final ConcurrentHashMap f;
    public Activity g;
    public volatile boolean h;
    public volatile k4 i;
    public k4 j;
    public boolean k;
    public final Object l;

    public j4(D2 d20) {
        super(d20);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    public final String b(Class class0) {
        String s = class0.getCanonicalName();
        if(s == null) {
            return "Activity";
        }
        String[] arr_s = s.split("\\.");
        String s1 = arr_s.length <= 0 ? "" : arr_s[arr_s.length - 1];
        return s1.length() <= this.zze().a(null, false) ? s1 : s1.substring(0, this.zze().a(null, false));
    }

    public final void c(Activity activity0, k4 k40, boolean z) {
        k4 k42;
        k4 k41 = this.c == null ? this.d : this.c;
        if(k40.zzb == null) {
            String s = activity0 == null ? null : this.b(activity0.getClass());
            k42 = new k4(k40.zza, s, k40.zzc, k40.zze, k40.zzf);
        }
        else {
            k42 = k40;
        }
        this.d = this.c;
        this.c = k42;
        long v = ((i)this.zzb()).elapsedRealtime();
        this.zzl().zzb(new l4(this, k42, k41, v, z));
    }

    public final void d(k4 k40, k4 k41, long v, boolean z, Bundle bundle0) {
        long v3;
        this.zzt();
        boolean z1 = false;
        boolean z2 = k41 == null || k41.zzc != k40.zzc || !Objects.equals(k41.zzb, k40.zzb) || !Objects.equals(k41.zza, k40.zza);
        if(z && this.e != null) {
            z1 = true;
        }
        if(z2) {
            Bundle bundle1 = bundle0 == null ? new Bundle() : new Bundle(bundle0);
            H5.zza(k40, bundle1, true);
            if(k41 != null) {
                String s = k41.zza;
                if(s != null) {
                    bundle1.putString("_pn", s);
                }
                String s1 = k41.zzb;
                if(s1 != null) {
                    bundle1.putString("_pc", s1);
                }
                bundle1.putLong("_pi", k41.zzc);
            }
            if(z1) {
                b5 b50 = this.zzp();
                long v1 = v - b50.f.b;
                b50.f.b = v;
                if(v1 > 0L) {
                    this.zzq().zza(bundle1, v1);
                }
            }
            if(!this.zze().zzv()) {
                bundle1.putLong("_mst", 1L);
            }
            String s2 = k40.zze ? "app" : "auto";
            long v2 = ((i)this.zzb()).currentTimeMillis();
            if(k40.zze) {
                v3 = k40.zzf;
                if(v3 == 0L) {
                    v3 = v2;
                }
            }
            else {
                v3 = v2;
            }
            this.zzm().k(s2, "_vs", bundle1, v3);
        }
        if(z1) {
            this.e(this.e, true, v);
        }
        this.e = k40;
        if(k40.zze) {
            this.j = k40;
        }
        s4 s40 = this.zzo();
        s40.zzt();
        s40.zzu();
        s40.e(new D4(s40, k40));
    }

    public final void e(k4 k40, boolean z, long v) {
        this.zzc().zza(((i)this.zzb()).elapsedRealtime());
        boolean z1 = k40 != null && k40.a;
        if(this.zzp().zza(z1, z, v) && k40 != null) {
            k40.a = false;
        }
    }

    public final k4 f(Activity activity0) {
        s.checkNotNull(activity0);
        k4 k40 = (k4)this.f.get(activity0);
        if(k40 == null) {
            k4 k41 = new k4(null, this.b(activity0.getClass()), this.zzq().zzm());
            this.f.put(activity0, k41);
            k40 = k41;
        }
        return this.i == null ? k40 : this.i;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final k4 zza(boolean z) {
        this.zzu();
        this.zzt();
        if(!z) {
            return this.e;
        }
        return this.e == null ? this.j : this.e;
    }

    public final void zza(Activity activity0) {
        Object object0 = this.l;
        __monitor_enter(object0);
        if(activity0 == this.g) {
            this.g = null;
        }
        __monitor_exit(object0);
        if(!this.zze().zzv()) {
            return;
        }
        this.f.remove(activity0);
    }

    public final void zza(Activity activity0, Bundle bundle0) {
        if(!this.zze().zzv()) {
            return;
        }
        if(bundle0 == null) {
            return;
        }
        Bundle bundle1 = bundle0.getBundle("com.google.app_measurement.screen_service");
        if(bundle1 == null) {
            return;
        }
        k4 k40 = new k4(bundle1.getString("name"), bundle1.getString("referrer_name"), bundle1.getLong("id"));
        this.f.put(activity0, k40);
    }

    @Deprecated
    public final void zza(Activity activity0, String s, String s1) {
        if(!this.zze().zzv()) {
            this.zzj().zzv().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        k4 k40 = this.c;
        if(k40 == null) {
            this.zzj().zzv().zza("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if(this.f.get(activity0) == null) {
            this.zzj().zzv().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if(s1 == null) {
            s1 = this.b(activity0.getClass());
        }
        if(Objects.equals(k40.zzb, s1) && Objects.equals(k40.zza, s)) {
            this.zzj().zzv().zza("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if(s != null && (s.length() <= 0 || s.length() > this.zze().a(null, false))) {
            this.zzj().zzv().zza("Invalid screen name length in setCurrentScreen. Length", s.length());
            return;
        }
        if(s1 != null && (s1.length() <= 0 || s1.length() > this.zze().a(null, false))) {
            this.zzj().zzv().zza("Invalid class name length in setCurrentScreen. Length", s1.length());
            return;
        }
        this.zzj().zzp().zza("Setting current screen to name, class", (s == null ? "null" : s), s1);
        k4 k41 = new k4(s, s1, this.zzq().zzm());
        this.f.put(activity0, k41);
        this.c(activity0, k41, true);
    }

    public final void zza(Bundle bundle0, long v) {
        String s3;
        String s2;
        String s1;
        String s = null;
        Object object0 = this.l;
        __monitor_enter(object0);
        try {
            if(this.k) {
                if(bundle0 == null) {
                    s1 = null;
                    goto label_13;
                }
                s2 = bundle0.getString("screen_name");
                if(s2 == null || s2.length() > 0 && s2.length() <= this.zze().a(null, false)) {
                    s3 = bundle0.getString("screen_class");
                    if(s3 == null || s3.length() > 0 && s3.length() <= this.zze().a(null, false)) {
                        s1 = s2;
                        s = s3;
                    label_13:
                        if(s == null) {
                            s = this.g == null ? "Activity" : this.b(this.g.getClass());
                        }
                        k4 k40 = this.c;
                        if(this.h && k40 != null) {
                            this.h = false;
                            if(Objects.equals(k40.zzb, s) && Objects.equals(k40.zza, s1)) {
                                this.zzj().zzv().zza("Ignoring call to log screen view event with duplicate parameters.");
                                goto label_20;
                            }
                        }
                        goto label_22;
                    }
                    goto label_32;
                }
                goto label_35;
            }
            goto label_38;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_20:
        __monitor_exit(object0);
        return;
    label_22:
        __monitor_exit(object0);
        this.zzj().zzp().zza("Logging screen view with name, class", (s1 == null ? "null" : s1), (s == null ? "null" : s));
        k4 k41 = this.c == null ? this.d : this.c;
        k4 k42 = new k4(s1, s, this.zzq().zzm(), true, v);
        this.c = k42;
        this.d = k41;
        this.i = k42;
        long v1 = ((i)this.zzb()).elapsedRealtime();
        this.zzl().zzb(new m4(this, bundle0, k42, k41, v1));
        return;
        try {
        label_32:
            this.zzj().zzv().zza("Invalid screen class length for screen view. Length", s3.length());
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return;
        try {
        label_35:
            this.zzj().zzv().zza("Invalid screen name length for screen view. Length", s2.length());
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return;
        try {
        label_38:
            this.zzj().zzv().zza("Cannot log screen view event when the app is in the background.");
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final k4 zzaa() {
        return this.c;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    public final void zzb(Activity activity0) {
        __monitor_enter(this.l);
        this.k = false;
        this.h = true;
        __monitor_exit(this.l);
        long v = ((i)this.zzb()).elapsedRealtime();
        if(!this.zze().zzv()) {
            this.c = null;
            this.zzl().zzb(new n4(this, v));
            return;
        }
        k4 k40 = this.f(activity0);
        this.d = this.c;
        this.c = null;
        this.zzl().zzb(new q4(this, k40, v));
    }

    public final void zzb(Activity activity0, Bundle bundle0) {
        if(!this.zze().zzv()) {
            return;
        }
        if(bundle0 == null) {
            return;
        }
        k4 k40 = (k4)this.f.get(activity0);
        if(k40 == null) {
            return;
        }
        Bundle bundle1 = new Bundle();
        bundle1.putLong("id", k40.zzc);
        bundle1.putString("name", k40.zza);
        bundle1.putString("referrer_name", k40.zzb);
        bundle0.putBundle("com.google.app_measurement.screen_service", bundle1);
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final x zzc() {
        return super.zzc();
    }

    public final void zzc(Activity activity0) {
        Object object0 = this.l;
        __monitor_enter(object0);
        try {
            this.k = true;
            if(activity0 != this.g) {
                __monitor_enter(this.l);
                this.g = activity0;
                this.h = false;
                __monitor_exit(this.l);
                if(this.zze().zzv()) {
                    this.i = null;
                    this.zzl().zzb(new p4(this));
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(!this.zze().zzv()) {
            this.c = this.i;
            this.zzl().zzb(new o4(this));
            return;
        }
        this.c(activity0, this.f(activity0), false);
        x x0 = this.zzc();
        long v = ((i)x0.zzb()).elapsedRealtime();
        x0.zzl().zzb(new Y(x0, v));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final J1 zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final M1 zzh() {
        return super.zzh();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final o3 zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final j4 zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final s4 zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final b5 zzp() {
        return super.zzp();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzt() {
        super.zzt();
    }

    @Override  // com.google.android.gms.measurement.internal.a1
    public final boolean zzz() {
        return false;
    }
}

