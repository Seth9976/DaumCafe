package net.daum.mf.login.data.account;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.text.T;

public final class a {
    public static final a INSTANCE;
    public static final l a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = n.lazy(DaumLoginAccountLegacyDataSource.preferences.2.INSTANCE);
    }

    public static SharedPreferences a() {
        return (SharedPreferences)a.a.getValue();
    }

    public final b migrate() {
        b b0 = null;
        String s = a.a().getString("net.daum.mf.ex.login.lastLoginDaumId", null);
        if(s != null && !T.isBlank(s)) {
            int v = a.a().getInt("net.daum.mf.ex.login.lastLoginType", 0);
            if(4 <= v && v < 6) {
                b0 = new b(s, a.a().getString("net.daum.mf.ex.login.lastLoginUserId", null), a.a().getString("net.daum.mf.ex.login.lastLoginAssociatedDaumId", null), a.a().getString("net.daum.mf.login.accountId", null), a.a().getString("net.daum.mf.login.lastLoginKakaoEmailId", null), a.a().getLong("net.daum.mf.login.termOfLoginValidity", 0L));
            }
            a.INSTANCE.getClass();
            SharedPreferences sharedPreferences0 = a.a();
            A.checkNotNullExpressionValue(sharedPreferences0, "<get-preferences>(...)");
            SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
            sharedPreferences$Editor0.clear();
            sharedPreferences$Editor0.apply();
        }
        return b0;
    }
}

