package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import android.content.SharedPreferences;

public final class w3 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final o3 a;

    public w3(o3 o30) {
        super();
        this.a = o30;
    }

    @Override  // android.content.SharedPreferences$OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences0, String s) {
        o3 o30 = this.a;
        o30.getClass();
        if("IABTCF_TCString".equals(s)) {
            ((s)u4.s.checkNotNull(o30.r)).zza(500L);
        }
    }
}

