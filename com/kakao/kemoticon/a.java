package com.kakao.kemoticon;

import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import android.content.SharedPreferences;

public final class a implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final EmoticonHistory a;

    public a(EmoticonHistory emoticonHistory0) {
        super();
        this.a = emoticonHistory0;
    }

    @Override  // android.content.SharedPreferences$OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences0, String s) {
        EmoticonHistory._init_$lambda$0(this.a, sharedPreferences0, s);
    }
}

