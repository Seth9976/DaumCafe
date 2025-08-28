package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Map.Entry;
import java.util.Objects;

public final class t {
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;
    public static final t zza;

    static {
        t.zza = new t(null, 100, null, null);
    }

    public t(Boolean boolean0, int v, Boolean boolean1, String s) {
        super();
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        this.e = enumMap0;
        enumMap0.put(zzif.zza.zzc, boolean0);
        this.a = v;
        this.b = this.a();
        this.c = boolean1;
        this.d = s;
    }

    public t(EnumMap enumMap0, int v, Boolean boolean0, String s) {
        super();
        EnumMap enumMap1 = new EnumMap(zzif.zza.class);
        this.e = enumMap1;
        enumMap1.putAll(enumMap0);
        this.a = v;
        this.b = this.a();
        this.c = boolean0;
        this.d = s;
    }

    public final String a() {
        int v1;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.a);
        zzif.zza[] arr_zzif$zza = zzie.zzb.zza();
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            stringBuilder0.append(":");
            Boolean boolean0 = (Boolean)this.e.get(zzif$zza0);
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

    @Override
    public final boolean equals(Object object0) {
        if(!(object0 instanceof t)) {
            return false;
        }
        if(!this.b.equalsIgnoreCase(((t)object0).b)) {
            return false;
        }
        return Objects.equals(this.c, ((t)object0).c) ? Objects.equals(this.d, ((t)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        Boolean boolean0 = this.c;
        if(boolean0 == null) {
            return this.d == null ? this.b.hashCode() + 0x970 : this.d.hashCode() * 0x89 + (this.b.hashCode() + 87);
        }
        int v = boolean0 == Boolean.TRUE ? 7 : 13;
        return this.d == null ? 0x919 + (v * 29 + this.b.hashCode()) : this.d.hashCode() * 0x89 + (v * 29 + this.b.hashCode());
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("source=");
        stringBuilder0.append(f3.a(this.a));
        zzif.zza[] arr_zzif$zza = zzie.zzb.zza();
        for(int v = 0; v < arr_zzif$zza.length; ++v) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v];
            stringBuilder0.append(",");
            stringBuilder0.append(zzif$zza0.zze);
            stringBuilder0.append("=");
            Boolean boolean0 = (Boolean)this.e.get(zzif$zza0);
            if(boolean0 == null) {
                stringBuilder0.append("uninitialized");
            }
            else {
                stringBuilder0.append((boolean0.booleanValue() ? "granted" : "denied"));
            }
        }
        Boolean boolean1 = this.c;
        if(boolean1 != null) {
            stringBuilder0.append(",isDmaRegion=");
            stringBuilder0.append(boolean1);
        }
        String s = this.d;
        if(s != null) {
            stringBuilder0.append(",cpsDisplayStr=");
            stringBuilder0.append(s);
        }
        return stringBuilder0.toString();
    }

    public static t zza(Bundle bundle0, int v) {
        Boolean boolean0 = null;
        if(bundle0 == null) {
            return new t(null, v, null, null);
        }
        EnumMap enumMap0 = new EnumMap(zzif.zza.class);
        zzif.zza[] arr_zzif$zza = zzie.zzb.zza();
        for(int v1 = 0; v1 < arr_zzif$zza.length; ++v1) {
            zzif.zza zzif$zza0 = arr_zzif$zza[v1];
            enumMap0.put(zzif$zza0, f3.b(bundle0.getString(zzif$zza0.zze)));
        }
        if(bundle0.containsKey("is_dma_region")) {
            boolean0 = Boolean.valueOf(bundle0.getString("is_dma_region"));
        }
        return new t(enumMap0, v, boolean0, bundle0.getString("cps_display_str"));
    }

    public static t zza(String s) {
        if(s != null && s.length() > 0) {
            String[] arr_s = s.split(":");
            int v = Integer.parseInt(arr_s[0]);
            EnumMap enumMap0 = new EnumMap(zzif.zza.class);
            zzif.zza[] arr_zzif$zza = zzie.zzb.zza();
            int v2 = 0;
            for(int v1 = 1; true; ++v1) {
                Boolean boolean0 = null;
                if(v2 >= arr_zzif$zza.length) {
                    break;
                }
                zzif.zza zzif$zza0 = arr_zzif$zza[v2];
                switch(arr_s[v1].charAt(0)) {
                    case 0x30: {
                        boolean0 = Boolean.FALSE;
                        break;
                    }
                    case 49: {
                        boolean0 = Boolean.TRUE;
                    }
                }
                enumMap0.put(zzif$zza0, boolean0);
                ++v2;
            }
            return new t(enumMap0, v, null, null);
        }
        return t.zza;
    }

    public static Boolean zza(Bundle bundle0) {
        return bundle0 == null ? null : f3.b(bundle0.getString("ad_personalization"));
    }

    public final int zza() {
        return this.a;
    }

    public final Bundle zzb() {
        Bundle bundle0 = new Bundle();
        for(Object object0: this.e.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Boolean boolean0 = (Boolean)map$Entry0.getValue();
            if(boolean0 != null) {
                bundle0.putString(((zzif.zza)map$Entry0.getKey()).zze, (boolean0.booleanValue() ? "granted" : "denied"));
            }
        }
        Boolean boolean1 = this.c;
        if(boolean1 != null) {
            bundle0.putString("is_dma_region", boolean1.toString());
        }
        String s = this.d;
        if(s != null) {
            bundle0.putString("cps_display_str", s);
        }
        return bundle0;
    }

    public final Boolean zzc() {
        return (Boolean)this.e.get(zzif.zza.zzc);
    }

    public final Boolean zzd() {
        return this.c;
    }

    public final String zze() {
        return this.d;
    }

    public final String zzf() {
        return this.b;
    }

    public final boolean zzg() {
        for(Object object0: this.e.values()) {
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

