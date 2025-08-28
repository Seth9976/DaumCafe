package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import u4.s;

public final class e2 {
    public final String a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public final b2 e;

    public e2(b2 b20, String s, boolean z) {
        this.e = b20;
        super();
        s.checkNotEmpty(s);
        this.a = s;
        this.b = z;
    }

    public final void zza(boolean z) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.e.f().edit();
        sharedPreferences$Editor0.putBoolean(this.a, z);
        sharedPreferences$Editor0.apply();
        this.d = z;
    }

    public final boolean zza() {
        if(!this.c) {
            this.c = true;
            this.d = this.e.f().getBoolean(this.a, this.b);
        }
        return this.d;
    }
}

