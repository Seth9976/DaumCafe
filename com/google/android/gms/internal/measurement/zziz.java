package com.google.android.gms.internal.measurement;

import java.lang.reflect.Type;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zziz extends Enum {
    public static final enum zziz zza;
    private static final enum zziz zzaa;
    private static final enum zziz zzab;
    private static final enum zziz zzac;
    private static final enum zziz zzad;
    private static final enum zziz zzae;
    private static final enum zziz zzaf;
    private static final enum zziz zzag;
    private static final enum zziz zzah;
    private static final enum zziz zzai;
    private static final enum zziz zzaj;
    private static final enum zziz zzak;
    private static final enum zziz zzal;
    private static final enum zziz zzam;
    private static final enum zziz zzan;
    private static final enum zziz zzao;
    private static final enum zziz zzap;
    private static final enum zziz zzaq;
    private static final enum zziz zzar;
    private static final enum zziz zzas;
    private static final enum zziz zzat;
    private static final enum zziz zzau;
    private static final enum zziz zzav;
    private static final enum zziz zzaw;
    private static final enum zziz zzax;
    private static final enum zziz zzay;
    private static final zziz[] zzaz;
    public static final enum zziz zzb;
    private static final Type[] zzba;
    private static final zziz[] zzbb;
    private final zzjs zzbc;
    private final int zzbd;
    private final zzjb zzbe;
    private final Class zzbf;
    private final boolean zzbg;
    private static final enum zziz zzc;
    private static final enum zziz zzd;
    private static final enum zziz zze;
    private static final enum zziz zzf;
    private static final enum zziz zzg;
    private static final enum zziz zzh;
    private static final enum zziz zzi;
    private static final enum zziz zzj;
    private static final enum zziz zzk;
    private static final enum zziz zzl;
    private static final enum zziz zzm;
    private static final enum zziz zzn;
    private static final enum zziz zzo;
    private static final enum zziz zzp;
    private static final enum zziz zzq;
    private static final enum zziz zzr;
    private static final enum zziz zzs;
    private static final enum zziz zzt;
    private static final enum zziz zzu;
    private static final enum zziz zzv;
    private static final enum zziz zzw;
    private static final enum zziz zzx;
    private static final enum zziz zzy;
    private static final enum zziz zzz;

    static {
        zziz.zzc = new zziz("DOUBLE", 0, 0, zzjb.zza, zzjs.zze);
        zziz.zzd = new zziz("FLOAT", 1, 1, zzjb.zza, zzjs.zzd);
        zziz.zze = new zziz("INT64", 2, 2, zzjb.zza, zzjs.zzc);
        zziz.zzf = new zziz("UINT64", 3, 3, zzjb.zza, zzjs.zzc);
        zziz.zzg = new zziz("INT32", 4, 4, zzjb.zza, zzjs.zzb);
        zziz.zzh = new zziz("FIXED64", 5, 5, zzjb.zza, zzjs.zzc);
        zziz.zzi = new zziz("FIXED32", 6, 6, zzjb.zza, zzjs.zzb);
        zziz.zzj = new zziz("BOOL", 7, 7, zzjb.zza, zzjs.zzf);
        zziz.zzk = new zziz("STRING", 8, 8, zzjb.zza, zzjs.zzg);
        zziz.zzl = new zziz("MESSAGE", 9, 9, zzjb.zza, zzjs.zzj);
        zziz.zzm = new zziz("BYTES", 10, 10, zzjb.zza, zzjs.zzh);
        zziz.zzn = new zziz("UINT32", 11, 11, zzjb.zza, zzjs.zzb);
        zziz.zzo = new zziz("ENUM", 12, 12, zzjb.zza, zzjs.zzi);
        zziz.zzp = new zziz("SFIXED32", 13, 13, zzjb.zza, zzjs.zzb);
        zziz.zzq = new zziz("SFIXED64", 14, 14, zzjb.zza, zzjs.zzc);
        zziz.zzr = new zziz("SINT32", 15, 15, zzjb.zza, zzjs.zzb);
        zziz.zzs = new zziz("SINT64", 16, 16, zzjb.zza, zzjs.zzc);
        zziz.zzt = new zziz("GROUP", 17, 17, zzjb.zza, zzjs.zzj);
        zziz.zzu = new zziz("DOUBLE_LIST", 18, 18, zzjb.zzb, zzjs.zze);
        zziz.zzv = new zziz("FLOAT_LIST", 19, 19, zzjb.zzb, zzjs.zzd);
        zziz.zzw = new zziz("INT64_LIST", 20, 20, zzjb.zzb, zzjs.zzc);
        zziz.zzx = new zziz("UINT64_LIST", 21, 21, zzjb.zzb, zzjs.zzc);
        zziz.zzy = new zziz("INT32_LIST", 22, 22, zzjb.zzb, zzjs.zzb);
        zziz.zzz = new zziz("FIXED64_LIST", 23, 23, zzjb.zzb, zzjs.zzc);
        zziz.zzaa = new zziz("FIXED32_LIST", 24, 24, zzjb.zzb, zzjs.zzb);
        zziz.zzab = new zziz("BOOL_LIST", 25, 25, zzjb.zzb, zzjs.zzf);
        zziz.zzac = new zziz("STRING_LIST", 26, 26, zzjb.zzb, zzjs.zzg);
        zziz.zzad = new zziz("MESSAGE_LIST", 27, 27, zzjb.zzb, zzjs.zzj);
        zziz.zzae = new zziz("BYTES_LIST", 28, 28, zzjb.zzb, zzjs.zzh);
        zziz.zzaf = new zziz("UINT32_LIST", 29, 29, zzjb.zzb, zzjs.zzb);
        zziz.zzag = new zziz("ENUM_LIST", 30, 30, zzjb.zzb, zzjs.zzi);
        zziz.zzah = new zziz("SFIXED32_LIST", 0x1F, 0x1F, zzjb.zzb, zzjs.zzb);
        zziz.zzai = new zziz("SFIXED64_LIST", 0x20, 0x20, zzjb.zzb, zzjs.zzc);
        zziz.zzaj = new zziz("SINT32_LIST", 33, 33, zzjb.zzb, zzjs.zzb);
        zziz.zzak = new zziz("SINT64_LIST", 34, 34, zzjb.zzb, zzjs.zzc);
        zziz.zza = new zziz("DOUBLE_LIST_PACKED", 35, 35, zzjb.zzc, zzjs.zze);
        zziz.zzal = new zziz("FLOAT_LIST_PACKED", 36, 36, zzjb.zzc, zzjs.zzd);
        zziz.zzam = new zziz("INT64_LIST_PACKED", 37, 37, zzjb.zzc, zzjs.zzc);
        zziz.zzan = new zziz("UINT64_LIST_PACKED", 38, 38, zzjb.zzc, zzjs.zzc);
        zziz.zzao = new zziz("INT32_LIST_PACKED", 39, 39, zzjb.zzc, zzjs.zzb);
        zziz.zzap = new zziz("FIXED64_LIST_PACKED", 40, 40, zzjb.zzc, zzjs.zzc);
        zziz.zzaq = new zziz("FIXED32_LIST_PACKED", 41, 41, zzjb.zzc, zzjs.zzb);
        zziz.zzar = new zziz("BOOL_LIST_PACKED", 42, 42, zzjb.zzc, zzjs.zzf);
        zziz.zzas = new zziz("UINT32_LIST_PACKED", 43, 43, zzjb.zzc, zzjs.zzb);
        zziz.zzat = new zziz("ENUM_LIST_PACKED", 44, 44, zzjb.zzc, zzjs.zzi);
        zziz.zzau = new zziz("SFIXED32_LIST_PACKED", 45, 45, zzjb.zzc, zzjs.zzb);
        zziz.zzav = new zziz("SFIXED64_LIST_PACKED", 46, 46, zzjb.zzc, zzjs.zzc);
        zziz.zzaw = new zziz("SINT32_LIST_PACKED", 0x2F, 0x2F, zzjb.zzc, zzjs.zzb);
        zziz.zzb = new zziz("SINT64_LIST_PACKED", 0x30, 0x30, zzjb.zzc, zzjs.zzc);
        zziz.zzax = new zziz("GROUP_LIST", 49, 49, zzjb.zzb, zzjs.zzj);
        zziz.zzay = new zziz("MAP", 50, 50, zzjb.zzd, zzjs.zza);
        zziz.zzbb = new zziz[]{zziz.zzc, zziz.zzd, zziz.zze, zziz.zzf, zziz.zzg, zziz.zzh, zziz.zzi, zziz.zzj, zziz.zzk, zziz.zzl, zziz.zzm, zziz.zzn, zziz.zzo, zziz.zzp, zziz.zzq, zziz.zzr, zziz.zzs, zziz.zzt, zziz.zzu, zziz.zzv, zziz.zzw, zziz.zzx, zziz.zzy, zziz.zzz, zziz.zzaa, zziz.zzab, zziz.zzac, zziz.zzad, zziz.zzae, zziz.zzaf, zziz.zzag, zziz.zzah, zziz.zzai, zziz.zzaj, zziz.zzak, zziz.zza, zziz.zzal, zziz.zzam, zziz.zzan, zziz.zzao, zziz.zzap, zziz.zzaq, zziz.zzar, zziz.zzas, zziz.zzat, zziz.zzau, zziz.zzav, zziz.zzaw, zziz.zzb, zziz.zzax, zziz.zzay};
        zziz.zzba = new Type[0];
        zziz[] arr_zziz = (zziz[])zziz.zzbb.clone();
        zziz.zzaz = new zziz[arr_zziz.length];
        for(int v = 0; v < arr_zziz.length; ++v) {
            zziz zziz0 = arr_zziz[v];
            zziz.zzaz[zziz0.zzbd] = zziz0;
        }
    }

    private zziz(String s, int v, int v1, zzjb zzjb0, zzjs zzjs0) {
        super(s, v);
        this.zzbd = v1;
        this.zzbe = zzjb0;
        this.zzbc = zzjs0;
        boolean z = true;
        switch(zzjb0.ordinal()) {
            case 1: {
                this.zzbf = zzjs0.zza();
                break;
            }
            case 3: {
                this.zzbf = zzjs0.zza();
                break;
            }
            default: {
                this.zzbf = null;
            }
        }
        if(zzjb0 == zzjb.zza) {
            switch(I3.a[zzjs0.ordinal()]) {
                case 1: 
                case 2: 
                case 3: {
                    z = false;
                }
            }
        }
        else {
            z = false;
        }
        this.zzbg = z;
    }

    public static zziz[] values() [...] // Inlined contents

    public final int zza() {
        return this.zzbd;
    }
}

