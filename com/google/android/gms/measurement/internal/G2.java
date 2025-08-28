package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import u4.s;

public final class g2 {
    public final String a;
    public final long b;
    public boolean c;
    public long d;
    public final b2 e;

    public g2(b2 b20, String s, long v) {
        this.e = b20;
        super();
        s.checkNotEmpty(s);
        this.a = s;
        this.b = v;
    }

    public final long zza() {
        if(!this.c) {
            this.c = true;
            this.d = this.e.f().getLong(this.a, this.b);
        }
        return this.d;
    }

    public final void zza(long v) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.e.f().edit();
        sharedPreferences$Editor0.putLong(this.a, v);
        sharedPreferences$Editor0.apply();
        this.d = v;
    }
}

