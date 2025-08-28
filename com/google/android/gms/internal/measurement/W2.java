package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class w2 {
    public static double zza(double f) {
        if(Double.isNaN(f)) {
            return 0.0;
        }
        if(!Double.isInfinite(f)) {
            int v = Double.compare(f, 0.0);
            if(v != 0 && f != -0.0) {
                return v <= 0 ? Math.floor(Math.abs(f)) * -1.0 : Math.floor(Math.abs(f)) * 1.0;
            }
        }
        return f;
    }

    public static int zza(V2 v20) {
        int v = w2.zzb(((double)v20.zza("runtime.counter").zze()) + 1.0);
        if(v > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        v20.zzc("runtime.counter", new j(((double)v)));
        return v;
    }

    public static zzbv zza(String s) {
        zzbv zzbv0 = s == null || s.isEmpty() ? null : zzbv.zza(Integer.parseInt(s));
        if(zzbv0 == null) {
            throw new IllegalArgumentException("Unsupported commandId " + s);
        }
        return zzbv0;
    }

    public static Object zza(r r0) {
        if(r.zzd.equals(r0)) {
            return null;
        }
        if(r.zzc.equals(r0)) {
            return "";
        }
        if(r0 instanceof q) {
            return w2.zza(((q)r0));
        }
        if(r0 instanceof g) {
            Object object0 = new ArrayList();
            for(Object object1: ((g)r0)) {
                Object object2 = w2.zza(((r)object1));
                if(object2 != null) {
                    ((ArrayList)object0).add(object2);
                }
            }
            return object0;
        }
        return !r0.zze().isNaN() ? r0.zze() : r0.zzf();
    }

    public static Map zza(q q0) {
        Map map0 = new HashMap();
        for(Object object0: q0.zza()) {
            String s = (String)object0;
            Object object1 = w2.zza(q0.zza(s));
            if(object1 != null) {
                ((HashMap)map0).put(s, object1);
            }
        }
        return map0;
    }

    public static void zza(zzbv zzbv0, int v, List list0) {
        w2.zza(zzbv0.name(), v, list0);
    }

    public static void zza(String s, int v, List list0) {
        if(list0.size() != v) {
            throw new IllegalArgumentException(s + " operation requires " + v + " parameters found " + list0.size());
        }
    }

    public static boolean zza(r r0, r r1) {
        if(!r0.getClass().equals(r1.getClass())) {
            return false;
        }
        if(!(r0 instanceof y) && !(r0 instanceof p)) {
            if(r0 instanceof j) {
                return Double.isNaN(((double)r0.zze())) || Double.isNaN(((double)r1.zze())) ? false : r0.zze().equals(r1.zze());
            }
            if(r0 instanceof t) {
                return r0.zzf().equals(r1.zzf());
            }
            return r0 instanceof h ? r0.zzd().equals(r1.zzd()) : r0 == r1;
        }
        return true;
    }

    public static int zzb(double f) {
        if(!Double.isNaN(f) && !Double.isInfinite(f)) {
            int v = Double.compare(f, 0.0);
            if(v != 0) {
                return v <= 0 ? ((int)(((long)(Math.floor(Math.abs(f)) * -1.0 % 4294967296.0)))) : ((int)(((long)(Math.floor(Math.abs(f)) * 1.0 % 4294967296.0))));
            }
        }
        return 0;
    }

    public static void zzb(zzbv zzbv0, int v, List list0) {
        w2.zzb(zzbv0.name(), v, list0);
    }

    public static void zzb(String s, int v, List list0) {
        if(list0.size() < v) {
            throw new IllegalArgumentException(s + " operation requires at least " + v + " parameters found " + list0.size());
        }
    }

    public static boolean zzb(r r0) {
        if(r0 == null) {
            return false;
        }
        Double double0 = r0.zze();
        return !double0.isNaN() && ((double)double0) >= 0.0 && double0.equals(Math.floor(((double)double0)));
    }

    public static long zzc(double f) {
        return ((long)w2.zzb(f)) & 0xFFFFFFFFL;
    }

    public static void zzc(String s, int v, List list0) {
        if(list0.size() > v) {
            throw new IllegalArgumentException(s + " operation requires at most " + v + " parameters found " + list0.size());
        }
    }
}

