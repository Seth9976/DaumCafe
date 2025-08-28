package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.TreeMap;

public final class g implements l, r, Iterable {
    public final TreeMap b;
    public final TreeMap c;

    public g() {
        super();
        this.b = new TreeMap();
        this.c = new TreeMap();
    }

    public g(List list0) {
        this();
        if(list0 != null) {
            for(int v = 0; v < list0.size(); ++v) {
                this.zzb(v, ((r)list0.get(v)));
            }
        }
    }

    public g(r[] arr_r) {
        this(Arrays.asList(arr_r));
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(this.zzb() != ((g)object0).zzb()) {
            return false;
        }
        TreeMap treeMap0 = this.b;
        if(treeMap0.isEmpty()) {
            return ((g)object0).b.isEmpty();
        }
        for(int v = (int)(((Integer)treeMap0.firstKey())); v <= ((int)(((Integer)treeMap0.lastKey()))); ++v) {
            if(!this.zza(v).equals(((g)object0).zza(v))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        return this.b.hashCode() * 0x1F;
    }

    @Override
    public final Iterator iterator() {
        return new i(this);
    }

    @Override
    public final String toString() {
        return this.zzb(",");
    }

    public final int zza() {
        return this.b.size();
    }

    public final r zza(int v) {
        if(v >= this.zzb()) {
            throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
        }
        if(this.zzc(v)) {
            r r0 = (r)this.b.get(v);
            return r0 == null ? r.zzc : r0;
        }
        return r.zzc;
    }

    @Override  // com.google.android.gms.internal.measurement.l
    public final r zza(String s) {
        if("length".equals(s)) {
            return new j(((double)this.zzb()));
        }
        if(this.zzc(s)) {
            r r0 = (r)this.c.get(s);
            return r0 == null ? r.zzc : r0;
        }
        return r.zzc;
    }

    // 去混淆评级： 高(200)
    @Override  // com.google.android.gms.internal.measurement.r
    public final r zza(String s, V2 v20, List list0) {
        return "concat".equals(s) || "every".equals(s) || "filter".equals(s) || "forEach".equals(s) || "indexOf".equals(s) || "join".equals(s) || "lastIndexOf".equals(s) || "map".equals(s) || "pop".equals(s) || "push".equals(s) || "reduce".equals(s) || "reduceRight".equals(s) || "reverse".equals(s) || "shift".equals(s) || "slice".equals(s) || "some".equals(s) || "sort".equals(s) || "splice".equals(s) || "toString".equals(s) || "unshift".equals(s) ? G.zza(s, this, v20, list0) : o.zza(this, new t(s), v20, list0);
    }

    public final void zza(int v, r r0) {
        if(v < 0) {
            throw new IllegalArgumentException("Invalid value index: " + v);
        }
        if(v >= this.zzb()) {
            this.zzb(v, r0);
            return;
        }
        TreeMap treeMap0 = this.b;
        for(int v1 = (int)(((Integer)treeMap0.lastKey())); v1 >= v; --v1) {
            r r1 = (r)treeMap0.get(v1);
            if(r1 != null) {
                this.zzb(v1 + 1, r1);
                treeMap0.remove(v1);
            }
        }
        this.zzb(v, r0);
    }

    public final void zza(r r0) {
        this.zzb(this.zzb(), r0);
    }

    @Override  // com.google.android.gms.internal.measurement.l
    public final void zza(String s, r r0) {
        TreeMap treeMap0 = this.c;
        if(r0 == null) {
            treeMap0.remove(s);
            return;
        }
        treeMap0.put(s, r0);
    }

    // 去混淆评级： 低(20)
    public final int zzb() {
        return this.b.isEmpty() ? 0 : ((int)(((Integer)this.b.lastKey()))) + 1;
    }

    public final String zzb(String s) {
        if(s == null) {
            s = "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        if(!this.b.isEmpty()) {
            for(int v = 0; v < this.zzb(); ++v) {
                r r0 = this.zza(v);
                stringBuilder0.append(s);
                if(!(r0 instanceof y) && !(r0 instanceof p)) {
                    stringBuilder0.append(r0.zzf());
                }
            }
            stringBuilder0.delete(0, s.length());
        }
        return stringBuilder0.toString();
    }

    public final void zzb(int v) {
        TreeMap treeMap0 = this.b;
        int v1 = (int)(((Integer)treeMap0.lastKey()));
        if(v <= v1 && v >= 0) {
            treeMap0.remove(v);
            if(v == v1) {
                if(!treeMap0.containsKey(((int)(v - 1))) && v - 1 >= 0) {
                    treeMap0.put(((int)(v - 1)), r.zzc);
                }
                return;
            }
            while(true) {
                ++v;
                if(v > ((int)(((Integer)treeMap0.lastKey())))) {
                    break;
                }
                r r0 = (r)treeMap0.get(v);
                if(r0 != null) {
                    treeMap0.put(((int)(v - 1)), r0);
                    treeMap0.remove(v);
                }
            }
        }
    }

    public final void zzb(int v, r r0) {
        if(v > 0x7ED4) {
            throw new IllegalStateException("Array too large");
        }
        if(v < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + v);
        }
        TreeMap treeMap0 = this.b;
        if(r0 == null) {
            treeMap0.remove(v);
            return;
        }
        treeMap0.put(v, r0);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zzc() {
        r r0 = new g();
        for(Object object0: this.b.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = map$Entry0.getValue();
            TreeMap treeMap0 = r0.b;
            if(object1 instanceof l) {
                treeMap0.put(((Integer)map$Entry0.getKey()), ((r)map$Entry0.getValue()));
            }
            else {
                treeMap0.put(((Integer)map$Entry0.getKey()), ((r)map$Entry0.getValue()).zzc());
            }
        }
        return r0;
    }

    public final boolean zzc(int v) {
        if(v >= 0) {
            TreeMap treeMap0 = this.b;
            if(v <= ((int)(((Integer)treeMap0.lastKey())))) {
                return treeMap0.containsKey(v);
            }
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + v);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.android.gms.internal.measurement.l
    public final boolean zzc(String s) {
        return "length".equals(s) || this.c.containsKey(s);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        TreeMap treeMap0 = this.b;
        if(treeMap0.size() == 1) {
            return this.zza(0).zze();
        }
        return treeMap0.size() > 0 ? NaN : 0.0;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        return this.toString();
    }

    public final Iterator zzg() {
        return this.b.keySet().iterator();
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return new f(this.b.keySet().iterator(), this.c.keySet().iterator());
    }

    public final List zzi() {
        List list0 = new ArrayList(this.zzb());
        for(int v = 0; v < this.zzb(); ++v) {
            ((ArrayList)list0).add(this.zza(v));
        }
        return list0;
    }

    public final void zzj() {
        this.b.clear();
    }
}

