package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Map;

public final class e {
    public String a;
    public final long b;
    public final HashMap c;
    public static final ImmutableSet d;

    static {
        e.d = ImmutableSet.of("_syn", "_err", "_el");
    }

    public e(String s, long v, Map map0) {
        super();
        this.a = s;
        this.b = v;
        HashMap hashMap0 = new HashMap();
        this.c = hashMap0;
        if(map0 != null) {
            hashMap0.putAll(map0);
        }
    }

    @Override
    public final Object clone() {
        String s = this.a;
        HashMap hashMap0 = new HashMap(this.c);
        return new e(s, this.b, hashMap0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(this.b != ((e)object0).b) {
            return false;
        }
        return this.a.equals(((e)object0).a) ? this.c.equals(((e)object0).c) : false;
    }

    @Override
    public final int hashCode() {
        return this.c.hashCode() + (this.a.hashCode() * 0x1F + ((int)(this.b ^ this.b >>> 0x20))) * 0x1F;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = B.e.y("Event{name=\'", this.a, "\', timestamp=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", params=");
        stringBuilder0.append(String.valueOf(this.c));
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public static Object zza(String s, Object object0, Object object1) {
        if(e.d.contains(s) && object1 instanceof Double) {
            return Math.round(((double)(((Double)object1))));
        }
        if(s.startsWith("_")) {
            if(object0 instanceof String) {
                return object1;
            }
            return object0 == null ? object1 : object0;
        }
        if(object0 instanceof Double) {
            return object1;
        }
        if(object0 instanceof Long) {
            return Math.round(((double)(((Double)object1))));
        }
        return object0 instanceof String ? object1.toString() : object1;
    }

    public final long zza() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    public final Object zza(String s) {
        return this.c.containsKey(s) ? this.c.get(s) : null;
    }

    public final void zza(String s, Object object0) {
        HashMap hashMap0 = this.c;
        if(object0 == null) {
            hashMap0.remove(s);
            return;
        }
        hashMap0.put(s, e.zza(s, hashMap0.get(s), object0));
    }

    public final String zzb() {
        return this.a;
    }

    public final void zzb(String s) {
        this.a = s;
    }

    public final Map zzc() {
        return this.c;
    }
}

