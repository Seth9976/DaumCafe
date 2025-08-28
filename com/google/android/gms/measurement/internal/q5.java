package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.O1;
import com.google.android.gms.internal.measurement.X1;
import java.util.ArrayList;
import u4.s;

public final class q5 implements o {
    public X1 a;
    public ArrayList b;
    public ArrayList c;
    public long d;
    public final s5 e;

    public q5(s5 s50) {
        super();
        this.e = s50;
    }

    @Override  // com.google.android.gms.measurement.internal.o
    public final void zza(X1 x10) {
        s.checkNotNull(x10);
        this.a = x10;
    }

    @Override  // com.google.android.gms.measurement.internal.o
    public final boolean zza(long v, O1 o10) {
        s.checkNotNull(o10);
        if(this.c == null) {
            this.c = new ArrayList();
        }
        if(this.b == null) {
            this.b = new ArrayList();
        }
        if(!this.c.isEmpty() && ((O1)this.c.get(0)).zzd() / 1000L / 60L / 60L != o10.zzd() / 1000L / 60L / 60L) {
            return false;
        }
        long v1 = this.d + ((long)o10.zzbw());
        s5 s50 = this.e;
        s50.zze();
        if(v1 >= ((long)Math.max(0, ((int)(((Integer)D.zzi.zza(null))))))) {
            return false;
        }
        this.d = v1;
        this.c.add(o10);
        this.b.add(v);
        int v2 = this.c.size();
        s50.zze();
        return v2 < Math.max(1, ((int)(((Integer)D.zzj.zza(null)))));
    }
}

