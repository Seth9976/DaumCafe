package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdd;
import u4.s;

public final class m3 {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final long f;
    public final zzdd g;
    public final boolean h;
    public final Long i;
    public final String j;

    public m3(Context context0, zzdd zzdd0, Long long0) {
        super();
        this.h = true;
        s.checkNotNull(context0);
        Context context1 = context0.getApplicationContext();
        s.checkNotNull(context1);
        this.a = context1;
        this.i = long0;
        if(zzdd0 != null) {
            this.g = zzdd0;
            this.b = zzdd0.zzf;
            this.c = zzdd0.zze;
            this.d = zzdd0.zzd;
            this.h = zzdd0.zzc;
            this.f = zzdd0.zzb;
            this.j = zzdd0.zzh;
            Bundle bundle0 = zzdd0.zzg;
            if(bundle0 != null) {
                this.e = Boolean.valueOf(bundle0.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}

