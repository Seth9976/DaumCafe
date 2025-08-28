package com.kakao.emoticon.controller;

import android.app.Application;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.util.j;

public final class c {
    public final Object a;
    public String b;
    public final SharedPreferences c;
    public static volatile c d;

    public c(Application application0) {
        super();
        this.a = new Object();
        this.c = application0.getSharedPreferences("pref_emoticon", 0);
    }

    public final String a() {
        if(this.b == null) {
            Object object0 = this.a;
            __monitor_enter(object0);
            try {
                this.b = this.c.getString("tab_index", j.EMPTY);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            return this.b;
        }
        return this.b;
    }

    public static c getInstance() {
        if(c.d == null) {
            Class class0 = c.class;
            __monitor_enter(class0);
            try {
                if(c.d == null) {
                    c.d = new c(KakaoEmoticon.getApplication());
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return c.d;
    }

    public long getLastUpdatedAt() {
        return this.c.getLong("last_updated_at", 0L);
    }

    public String getUID() {
        return this.c.getString("uid", null);
    }

    public boolean isNeedResetCacheDir() {
        return this.c.getBoolean("pref_need_reset_cache_dir", true);
    }

    public boolean isStoreGuideNeverAskAgain() {
        return this.c.getBoolean("store_guide_never_ask_again", false);
    }

    public void resetTabIndex() {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.c.edit();
        sharedPreferences$Editor0.remove("tab_index");
        sharedPreferences$Editor0.apply();
    }

    public void setLastUpdatedAt(long v) {
        this.c.edit().putLong("last_updated_at", v).apply();
    }

    public void setNeedResetCacheDir(boolean z) {
        this.c.edit().putBoolean("pref_need_reset_cache_dir", z).apply();
    }

    public void setStoreGuideNeverAskAgain(boolean z) {
        this.c.edit().putBoolean("store_guide_never_ask_again", z).apply();
    }

    public void setUID(String s) {
        this.c.edit().putString("uid", s).apply();
    }
}

