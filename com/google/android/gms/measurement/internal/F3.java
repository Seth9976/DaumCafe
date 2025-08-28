package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Map.Entry;

public final class f3 {
    public final EnumMap a;
    public final int b;
    public static final f3 zza;

    static {
        f3.zza = new f3(null, null, 100);
    }

    public f3(Boolean boolean0, Boolean boolean1, int v) {
        super();
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        this.a = enumMap0;
        enumMap0.put(zzif.zza.zza, boolean0);
        enumMap0.put(zzif.zza.zzb, boolean1);
        this.b = v;
    }

    public f3(EnumMap enumMap0, int v) {
        super();
        EnumMap enumMap1 = new EnumMap(zzif.zza.class);
        this.a = enumMap1;
        enumMap1.putAll(enumMap0);
        this.b = v;
    }

    public static String a(int v) {
        if(v != -20) {
            switch(v) {
                case -10: {
                    return "MANIFEST";
                }
                case 0: {
                    return "1P_API";
                }
                case 30: {
                    return "1P_INIT";
                }
                case 90: {
                    return "REMOTE_CONFIG";
                }
                case 100: {
                    return "UNKNOWN";
                }
                default: {
                    return "OTHER";
                }
            }
        }
        return "API";
    }

    public static Boolean b(String s) {
        if(s == null) {
            return null;
        }
        if(s.equals("granted")) {
            return true;
        }
        return s.equals("denied") ? false : null;
    }

    @Override
    public final boolean equals(Object object0) {
        int v2;
        if(!(object0 instanceof f3)) {
            return false;
        }
        zzif.zza[] arr_zzif$zza = zzie.zza(zzie.zza);
        for(int v = 0; true; ++v) {
            int v1 = 1;
            if(v >= arr_zzif$zza.length) {
                break;
            }
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            Boolean boolean0 = (Boolean)this.a.get(zzif$zza0);
            if(boolean0 == null) {
                v2 = 0;
            }
            else {
                v2 = boolean0.booleanValue() ? 1 : 2;
            }
            Boolean boolean1 = (Boolean)((f3)object0).a.get(zzif$zza0);
            if(boolean1 == null) {
                v1 = 0;
            }
            else if(!boolean1.booleanValue()) {
                v1 = 2;
            }
            if(v2 != v1) {
                return false;
            }
        }
        return this.b == ((f3)object0).b;
    }

    @Override
    public final int hashCode() {
        int v1;
        int v = this.b * 17;
        for(Object object0: this.a.values()) {
            Boolean boolean0 = (Boolean)object0;
            if(boolean0 == null) {
                v1 = 0;
            }
            else {
                v1 = boolean0.booleanValue() ? 1 : 2;
            }
            v = v * 0x1F + v1;
        }
        return v;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("source=");
        stringBuilder0.append(f3.a(this.b));
        zzif.zza[] arr_zzif$zza = zzie.zza(zzie.zza);
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            stringBuilder0.append(",");
            stringBuilder0.append(zzif$zza0.zze);
            stringBuilder0.append("=");
            Boolean boolean0 = (Boolean)this.a.get(zzif$zza0);
            if(boolean0 == null) {
                stringBuilder0.append("uninitialized");
            }
            else {
                stringBuilder0.append((boolean0.booleanValue() ? "granted" : "denied"));
            }
        }
        return stringBuilder0.toString();
    }

    public static f3 zza(Bundle bundle0, int v) {
        if(bundle0 == null) {
            return new f3(null, null, v);
        }
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        zzif.zza[] arr_zzif$zza = zzie.zza(zzie.zza);
        for(int v1 = 0; v1 < arr_zzif$zza.length; ++v1) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v1];
            enumMap0.put(zzif$zza0, f3.b(bundle0.getString(zzif$zza0.zze)));
        }
        return new f3(enumMap0, v);
    }

    public static f3 zza(String s) {
        return f3.zza(s, 100);
    }

    public static f3 zza(String s, int v) {
        Boolean boolean0;
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        if(s != null) {
            zzif.zza[] arr_zzif$zza = zzie.zza.zza();
            for(int v1 = 0; v1 < arr_zzif$zza.length; ++v1) {
                zzif.zza zzif$zza0 = arr_zzif$zza[v1];
                if(v1 + 2 < s.length()) {
                    switch(s.charAt(v1 + 2)) {
                        case 0x30: {
                            boolean0 = Boolean.FALSE;
                            break;
                        }
                        case 49: {
                            boolean0 = Boolean.TRUE;
                            break;
                        }
                        default: {
                            boolean0 = null;
                        }
                    }
                    enumMap0.put(zzif$zza0, boolean0);
                }
            }
        }
        return new f3(enumMap0, v);
    }

    public static String zza(Bundle bundle0) {
        zzif.zza[] arr_zzif$zza = zzie.zza(zzie.zza);
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            if(bundle0.containsKey(zzif$zza0.zze)) {
                String s = bundle0.getString(zzif$zza0.zze);
                if(s != null && f3.b(s) == null) {
                    return s;
                }
            }
        }
        return null;
    }

    public static boolean zza(int v, int v1) {
        return v <= v1;
    }

    public final int zza() {
        return this.b;
    }

    public final f3 zza(f3 f30) {
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        zzif.zza[] arr_zzif$zza = zzie.zza(zzie.zza);
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            Boolean boolean0 = (Boolean)this.a.get(zzif$zza0);
            Boolean boolean1 = (Boolean)f30.a.get(zzif$zza0);
            if(boolean0 == null) {
                boolean0 = boolean1;
            }
            else if(boolean1 != null) {
                boolean0 = Boolean.valueOf(boolean0.booleanValue() && boolean1.booleanValue());
            }
            enumMap0.put(zzif$zza0, boolean0);
        }
        return new f3(enumMap0, 100);
    }

    public final boolean zza(f3 f30, zzif.zza[] arr_zzif$zza) {
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            if(!f30.zza(zzif$zza0) && this.zza(zzif$zza0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean zza(zzif.zza zzif$zza0) {
        Boolean boolean0 = (Boolean)this.a.get(zzif$zza0);
        return boolean0 == null || boolean0.booleanValue();
    }

    public final Bundle zzb() {
        Bundle bundle0 = new Bundle();
        for(Object object0: this.a.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Boolean boolean0 = (Boolean)map$Entry0.getValue();
            if(boolean0 != null) {
                bundle0.putString(((zzif.zza)map$Entry0.getKey()).zze, (boolean0.booleanValue() ? "granted" : "denied"));
            }
        }
        return bundle0;
    }

    public final f3 zzb(f3 f30) {
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        zzif.zza[] arr_zzif$zza = zzie.zza(zzie.zza);
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            Boolean boolean0 = (Boolean)this.a.get(zzif$zza0);
            if(boolean0 == null) {
                boolean0 = (Boolean)f30.a.get(zzif$zza0);
            }
            enumMap0.put(zzif$zza0, boolean0);
        }
        return new f3(enumMap0, this.b);
    }

    public final boolean zzb(f3 f30, zzif.zza[] arr_zzif$zza) {
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            Boolean boolean0 = (Boolean)this.a.get(zzif$zza0);
            Boolean boolean1 = (Boolean)f30.a.get(zzif$zza0);
            if(boolean0 == Boolean.FALSE && boolean1 != Boolean.FALSE) {
                return true;
            }
        }
        return false;
    }

    public final Boolean zzc() {
        return (Boolean)this.a.get(zzif.zza.zza);
    }

    public final boolean zzc(f3 f30) {
        return this.zzb(f30, ((zzif.zza[])this.a.keySet().toArray(new zzif.zza[0])));
    }

    public final Boolean zzd() {
        return (Boolean)this.a.get(zzif.zza.zzb);
    }

    public final String zze() {
        int v1;
        StringBuilder stringBuilder0 = new StringBuilder("G1");
        zzif.zza[] arr_zzif$zza = zzie.zza.zza();
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            Boolean boolean0 = (Boolean)this.a.get(arr_zzif$zza[v]);
            if(boolean0 == null) {
                v1 = 45;
            }
            else {
                v1 = boolean0.booleanValue() ? 49 : 0x30;
            }
            stringBuilder0.append(((char)v1));
        }
        return stringBuilder0.toString();
    }

    public final String zzf() {
        int v1;
        StringBuilder stringBuilder0 = new StringBuilder("G2");
        zzif.zza[] arr_zzif$zza = zzie.zza.zza();
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            Boolean boolean0 = (Boolean)this.a.get(arr_zzif$zza[v]);
            if(boolean0 == null) {
                v1 = 103;
            }
            else {
                v1 = boolean0.booleanValue() ? 71 : 68;
            }
            stringBuilder0.append(((char)v1));
        }
        return stringBuilder0.toString();
    }

    public final boolean zzg() {
        return this.zza(zzif.zza.zza);
    }

    public final boolean zzh() {
        return this.zza(zzif.zza.zzb);
    }

    public final boolean zzi() {
        for(Object object0: this.a.values()) {
            if(((Boolean)object0) != null) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }
}

