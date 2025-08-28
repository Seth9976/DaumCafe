package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.collection.f;

public final class x extends B1 {
    public final f b;
    public final f c;
    public long d;

    public x(D2 d20) {
        super(d20);
        this.c = new f();
        this.b = new f();
    }

    public final void a(long v, k4 k40) {
        if(k40 == null) {
            this.zzj().zzp().zza("Not logging ad exposure. No active activity");
            return;
        }
        if(v < 1000L) {
            this.zzj().zzp().zza("Not logging ad exposure. Less than 1000 ms. exposure", v);
            return;
        }
        Bundle bundle0 = new Bundle();
        bundle0.putLong("_xt", v);
        H5.zza(k40, bundle0, true);
        this.zzm().o("am", "_xa", bundle0);
    }

    public final void b(String s, long v, k4 k40) {
        if(k40 == null) {
            this.zzj().zzp().zza("Not logging ad unit exposure. No active activity");
            return;
        }
        if(v < 1000L) {
            this.zzj().zzp().zza("Not logging ad unit exposure. Less than 1000 ms. exposure", v);
            return;
        }
        Bundle bundle0 = new Bundle();
        bundle0.putString("_ai", s);
        bundle0.putLong("_xt", v);
        H5.zza(k40, bundle0, true);
        this.zzm().o("am", "_xu", bundle0);
    }

    public final void c(long v) {
        f f0 = this.b;
        for(Object object0: f0.keySet()) {
            f0.put(((String)object0), v);
        }
        if(!f0.isEmpty()) {
            this.d = v;
        }
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final void zza(long v) {
        k4 k40 = this.zzn().zza(false);
        f f0 = this.b;
        for(Object object0: f0.keySet()) {
            this.b(((String)object0), v - ((long)(((Long)f0.get(((String)object0))))), k40);
        }
        if(!f0.isEmpty()) {
            this.a(v - this.d, k40);
        }
        this.c(v);
    }

    public final void zza(String s, long v) {
        if(s != null && s.length() != 0) {
            this.zzl().zzb(new c(this, s, v));
            return;
        }
        this.zzj().zzg().zza("Ad unit id must be a non-empty string");
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final y4.f zzb() {
        return super.zzb();
    }

    public final void zzb(String s, long v) {
        if(s != null && s.length() != 0) {
            this.zzl().zzb(new z0(this, s, v));
            return;
        }
        this.zzj().zzg().zza("Ad unit id must be a non-empty string");
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final x zzc() {
        return super.zzc();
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
}

