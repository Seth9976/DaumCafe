package com.google.android.gms.measurement.internal;

import D0.c;
import O2.a;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.measurement.o0;
import y4.f;

public final class b5 extends a1 {
    public o0 c;
    public boolean d;
    public final a e;
    public final h5 f;
    public final c g;

    public b5(D2 d20) {
        super(d20);
        this.d = true;
        this.e = new a(this);
        this.f = new h5(this);
        c c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.b = this;
        this.g = c0;
    }

    public final void b() {
        this.zzt();
        if(this.c == null) {
            this.c = new o0(Looper.getMainLooper());
        }
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final boolean zza(boolean z, boolean z1, long v) {
        return this.f.zza(z, z1, v);
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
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

    @Override  // com.google.android.gms.measurement.internal.a1
    public final boolean zzz() {
        return false;
    }
}

