package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

public interface r {
    public static final r zzc;
    public static final r zzd;
    public static final r zze;
    public static final r zzf;
    public static final r zzg;
    public static final r zzh;
    public static final r zzi;
    public static final r zzj;

    static {
        r.zzc = new y();
        r.zzd = new p();
        r.zze = new k("continue");
        r.zzf = new k("break");
        r.zzg = new k("return");
        r.zzh = new h(Boolean.TRUE);
        r.zzi = new h(Boolean.FALSE);
        r.zzj = new t("");
    }

    r zza(String arg1, V2 arg2, List arg3);

    r zzc();

    Boolean zzd();

    Double zze();

    String zzf();

    Iterator zzh();
}

