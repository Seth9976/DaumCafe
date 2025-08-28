package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import u4.s;

public final class h2 {
    public final String a;
    public boolean b;
    public String c;
    public final b2 d;

    public h2(b2 b20, String s, String s1) {
        this.d = b20;
        super();
        s.checkNotEmpty(s);
        this.a = s;
    }

    public final String zza() {
        if(!this.b) {
            this.b = true;
            this.c = this.d.f().getString(this.a, null);
        }
        return this.c;
    }

    public final void zza(String s) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.d.f().edit();
        sharedPreferences$Editor0.putString(this.a, s);
        sharedPreferences$Editor0.apply();
        this.c = s;
    }
}

