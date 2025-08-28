package com.google.android.gms.measurement.internal;

import android.accounts.AccountManager;
import android.content.Context;
import androidx.compose.animation.j0;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import y4.f;

public final class w extends b3 {
    public long c;
    public String d;
    public AccountManager e;
    public Boolean f;
    public long g;

    @Override  // com.google.android.gms.measurement.internal.b3
    public final boolean b() {
        Calendar calendar0 = Calendar.getInstance();
        TimeUnit timeUnit0 = TimeUnit.MINUTES;
        int v = calendar0.get(15);
        this.c = timeUnit0.convert(((long)(calendar0.get(16) + v)), TimeUnit.MILLISECONDS);
        Locale locale0 = Locale.getDefault();
        String s = locale0.getLanguage();
        Locale locale1 = Locale.ENGLISH;
        this.d = j0.p(s.toLowerCase(locale1), "-", locale0.getCountry().toLowerCase(locale1));
        return false;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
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

    public final long zzg() {
        this.a();
        return this.c;
    }

    public final String zzh() {
        this.a();
        return this.d;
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
}

