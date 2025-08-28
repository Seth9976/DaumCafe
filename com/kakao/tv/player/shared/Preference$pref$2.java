package com.kakao.tv.player.shared;

import U7.a;
import android.content.SharedPreferences;
import com.kakao.tv.player.KakaoTVSDK;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 4, 1})
final class Preference.pref.2 extends Lambda implements a {
    public static final Preference.pref.2 INSTANCE;

    static {
        Preference.pref.2.INSTANCE = new Preference.pref.2();
    }

    public Preference.pref.2() {
        super(0);
    }

    public final SharedPreferences invoke() {
        return KakaoTVSDK.getApplicationContext().getSharedPreferences("KAKAO_TV", 0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

