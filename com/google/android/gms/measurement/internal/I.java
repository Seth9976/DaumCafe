package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

public final class i {
    public final EnumMap a;

    public i() {
        super();
        this.a = new EnumMap(zzif.zza.class);
    }

    public i(EnumMap enumMap0) {
        super();
        EnumMap enumMap1 = new EnumMap(zzif.zza.class);
        this.a = enumMap1;
        enumMap1.putAll(enumMap0);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("1");
        zzif.zza[] arr_zzif$zza = zzif.zza.values();
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzak zzak0 = (zzak)this.a.get(arr_zzif$zza[v]);
            if(zzak0 == null) {
                zzak0 = zzak.zza;
            }
            stringBuilder0.append(zzak.zza(zzak0));
        }
        return stringBuilder0.toString();
    }

    public static i zza(String s) {
        int v = 0;
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        if(s.length() >= zzif.zza.values().length && s.charAt(0) == 49) {
            zzif.zza[] arr_zzif$zza = zzif.zza.values();
            for(int v1 = 1; v < arr_zzif$zza.length; ++v1) {
                enumMap0.put(arr_zzif$zza[v], zzak.zza(s.charAt(v1)));
                ++v;
            }
            return new i(enumMap0);
        }
        return new i();
    }

    public final zzak zza(zzif.zza zzif$zza0) {
        zzak zzak0 = (zzak)this.a.get(zzif$zza0);
        return zzak0 == null ? zzak.zza : zzak0;
    }

    public final void zza(zzif.zza zzif$zza0, int v) {
        zzak zzak0 = zzak.zza;
        switch(v) {
            case -30: {
                zzak0 = zzak.zzh;
                break;
            }
            case -10: {
                zzak0 = zzak.zzd;
                break;
            }
            case -20: 
            case 0: {
                zzak0 = zzak.zzf;
                break;
            }
            default: {
                if(v == 30) {
                    zzak0 = zzak.zze;
                }
            }
        }
        this.a.put(zzif$zza0, zzak0);
    }

    public final void zza(zzif.zza zzif$zza0, zzak zzak0) {
        this.a.put(zzif$zza0, zzak0);
    }
}

