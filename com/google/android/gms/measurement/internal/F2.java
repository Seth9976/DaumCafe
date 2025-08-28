package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.util.Pair;
import u4.s;
import y4.i;

public final class f2 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final b2 e;

    public f2(b2 b20, long v) {
        super();
        this.e = b20;
        s.checkNotEmpty("health_monitor");
        s.checkArgument(v > 0L);
        this.a = "health_monitor:start";
        this.b = "health_monitor:count";
        this.c = "health_monitor:value";
        this.d = v;
    }

    public final void a() {
        this.e.zzt();
        long v = ((i)this.e.zzb()).currentTimeMillis();
        SharedPreferences.Editor sharedPreferences$Editor0 = this.e.f().edit();
        sharedPreferences$Editor0.remove(this.b);
        sharedPreferences$Editor0.remove(this.c);
        sharedPreferences$Editor0.putLong(this.a, v);
        sharedPreferences$Editor0.apply();
    }

    public final Pair zza() {
        long v1;
        b2 b20 = this.e;
        b20.zzt();
        b20.zzt();
        long v = b20.f().getLong(this.a, 0L);
        if(v == 0L) {
            this.a();
            v1 = 0L;
        }
        else {
            v1 = Math.abs(v - ((i)b20.zzb()).currentTimeMillis());
        }
        long v2 = this.d;
        if(Long.compare(v1, v2) < 0) {
            return null;
        }
        if(v1 > v2 << 1) {
            this.a();
            return null;
        }
        String s = b20.f().getString(this.c, null);
        long v3 = b20.f().getLong(this.b, 0L);
        this.a();
        return s == null || v3 <= 0L ? b2.i : new Pair(s, v3);
    }

    public final void zza(String s, long v) {
        b2 b20 = this.e;
        b20.zzt();
        if(b20.f().getLong(this.a, 0L) == 0L) {
            this.a();
        }
        if(s == null) {
            s = "";
        }
        SharedPreferences sharedPreferences0 = b20.f();
        String s1 = this.b;
        long v1 = sharedPreferences0.getLong(s1, 0L);
        String s2 = this.c;
        if(Long.compare(v1, 0L) <= 0) {
            SharedPreferences.Editor sharedPreferences$Editor0 = b20.f().edit();
            sharedPreferences$Editor0.putString(s2, s);
            sharedPreferences$Editor0.putLong(s1, 1L);
            sharedPreferences$Editor0.apply();
            return;
        }
        boolean z = (b20.zzq().P().nextLong() & 0x7FFFFFFFFFFFFFFFL) < 0x7FFFFFFFFFFFFFFFL / (v1 + 1L);
        SharedPreferences.Editor sharedPreferences$Editor1 = b20.f().edit();
        if(z) {
            sharedPreferences$Editor1.putString(s2, s);
        }
        sharedPreferences$Editor1.putLong(s1, v1 + 1L);
        sharedPreferences$Editor1.apply();
    }
}

