package com.google.android.gms.internal.measurement;

import java.util.List;

public final class x extends z {
    public x() {
        super();
        this.a.add(zzbv.zze);
        this.a.add(zzbv.zzf);
        this.a.add(zzbv.zzg);
        this.a.add(zzbv.zzh);
        this.a.add(zzbv.zzi);
        this.a.add(zzbv.zzj);
        this.a.add(zzbv.zzk);
    }

    @Override  // com.google.android.gms.internal.measurement.z
    public final r zza(String s, V2 v20, List list0) {
        switch(A.a[w2.zza(s).ordinal()]) {
            case 1: {
                w2.zza(zzbv.zze, 2, list0);
                return new j(((double)(w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())) & w2.zzb(((double)v20.zza(((r)list0.get(1))).zze())))));
            }
            case 2: {
                w2.zza(zzbv.zzf, 2, list0);
                return new j(((double)(w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())) << ((int)(w2.zzc(((double)v20.zza(((r)list0.get(1))).zze())) & 0x1FL)))));
            }
            case 3: {
                w2.zza(zzbv.zzg, 1, list0);
                return new j(((double)(~w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())))));
            }
            case 4: {
                w2.zza(zzbv.zzh, 2, list0);
                return new j(((double)(w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())) | w2.zzb(((double)v20.zza(((r)list0.get(1))).zze())))));
            }
            case 5: {
                w2.zza(zzbv.zzi, 2, list0);
                return new j(((double)(w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())) >> ((int)(w2.zzc(((double)v20.zza(((r)list0.get(1))).zze())) & 0x1FL)))));
            }
            case 6: {
                w2.zza(zzbv.zzj, 2, list0);
                return new j(((double)(w2.zzc(((double)v20.zza(((r)list0.get(0))).zze())) >>> ((int)(w2.zzc(((double)v20.zza(((r)list0.get(1))).zze())) & 0x1FL)))));
            }
            case 7: {
                w2.zza(zzbv.zzk, 2, list0);
                return new j(((double)(w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())) ^ w2.zzb(((double)v20.zza(((r)list0.get(1))).zze())))));
            }
            default: {
                this.a(s);
                throw null;
            }
        }
    }
}

