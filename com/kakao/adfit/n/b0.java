package com.kakao.adfit.n;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.security.NetworkSecurityPolicy;
import com.kakao.adfit.f.f;
import java.util.List;
import java.util.UUID;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.T;

public final class b0 {
    public static final b0 a;
    private static Boolean b;
    private static Boolean c;
    private static boolean d;

    static {
        b0.a = new b0();
    }

    private b0() {
        super();
    }

    public static final SharedPreferences a(Context context0) {
        A.checkNotNullParameter(context0, "context");
        SharedPreferences sharedPreferences0 = context0.getSharedPreferences("com.kakao.adfit.preference", 0);
        if(!b0.d) {
            b0 b00 = b0.a;
            A.checkNotNullExpressionValue(sharedPreferences0, "pref");
            if(!b00.a(sharedPreferences0)) {
                SharedPreferences sharedPreferences1 = PreferenceManager.getDefaultSharedPreferences(context0);
                A.checkNotNullExpressionValue(sharedPreferences1, "src");
                if(b00.a(sharedPreferences1)) {
                    SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit().putString("adfit_adid", sharedPreferences1.getString("adfit_adid", "")).putBoolean("adfit_limited", sharedPreferences1.getBoolean("adfit_limited", true)).putLong("adfit_cached_time", sharedPreferences1.getLong("adfit_cached_time", 0L));
                    if(sharedPreferences1.contains("adfit-sdkid")) {
                        sharedPreferences$Editor0.putString("adfit-sdkid", sharedPreferences1.getString("adfit-sdkid", ""));
                    }
                    if(sharedPreferences1.contains("adfit-rwbdt")) {
                        sharedPreferences$Editor0.putLong("adfit-rwbdt", sharedPreferences1.getLong("adfit-rwbdt", 0L));
                    }
                    sharedPreferences$Editor0.apply();
                }
            }
            b0.d = true;
        }
        A.checkNotNullExpressionValue(sharedPreferences0, "pref");
        return sharedPreferences0;
    }

    private final boolean a(int v, String s) {
        if(v == -1 && s != null) {
            return A.areEqual(s, "ERR_CLEARTEXT_NOT_PERMITTED") ? true : new Regex("cleartext.not.permitted", RegexOption.IGNORE_CASE).containsMatchIn(s);
        }
        return false;
    }

    // 去混淆评级： 低(20)
    private final boolean a(SharedPreferences sharedPreferences0) {
        return sharedPreferences0.contains("adfit_adid") && sharedPreferences0.contains("adfit_limited");
    }

    private final boolean a(Uri uri0) {
        NetworkSecurityPolicy networkSecurityPolicy0 = NetworkSecurityPolicy.getInstance();
        String s = uri0.getHost();
        return s == null ? true : networkSecurityPolicy0.isCleartextTrafficPermitted(s);
    }

    public final String a() {
        String s = c.a.a("https://display.ad.daum.net/");
        return s == null ? "" : s;
    }

    public final void a(Boolean boolean0) {
        b0.b = boolean0;
    }

    public final boolean a(int v, String s, Uri uri0) {
        A.checkNotNullParameter(uri0, "failingUrl");
        String s1 = uri0.getScheme();
        if(s1 != null) {
            String s2 = s1.toLowerCase();
            A.checkNotNullExpressionValue(s2, "this as java.lang.String).toLowerCase()");
            return A.areEqual(s2, "http") && (this.a(v, s) || !this.a(uri0));
        }
        return A.areEqual(null, "http") && (this.a(v, s) || !this.a(uri0));
    }

    public final boolean a(Context context0, int v, String s, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "url");
        return this.a(v, s, uri0) ? this.c(context0, uri0) : false;
    }

    public final boolean a(Context context0, int v, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s1, "url");
        Uri uri0 = this.b(s1);
        return uri0 == null ? false : this.a(context0, v, s, uri0);
    }

    public final boolean a(Context context0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "url");
        String s = uri0.getScheme();
        if(s != null) {
            String s1 = s.toLowerCase();
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).toLowerCase()");
            return A.areEqual(s1, "http") && context0.getApplicationInfo().targetSdkVersion >= 26 && !this.a(uri0);
        }
        return A.areEqual(null, "http") && context0.getApplicationInfo().targetSdkVersion >= 26 && !this.a(uri0);
    }

    public final boolean a(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        try {
            if(System.currentTimeMillis() - this.b(context0) < 86400000L) {
                return false;
            }
            Uri uri0 = Uri.parse(s);
            if(A.areEqual(uri0.getQueryParameter("rwb"), "1")) {
                b0.a(context0).edit().putLong("adfit-rwbdt", System.currentTimeMillis()).apply();
                A.checkNotNullExpressionValue(uri0, "uri");
                if(this.b(context0, uri0)) {
                    return true;
                }
            }
        }
        catch(Throwable throwable0) {
            f.a.a(throwable0);
        }
        return false;
    }

    public final boolean a(String s) {
        A.checkNotNullParameter(s, "url");
        Uri uri0 = this.b(s);
        if(uri0 != null) {
            String s1 = uri0.getScheme();
            if(s1 != null) {
                String s2 = new Regex("\\s+").replace(s1, "");
                return s2 == null || s2.length() <= 0 || T.contains(s2, "javascript", true) || T.contains(s2, "data", true) || T.contains(s2, "file", true);
            }
        }
        throw new NullPointerException();
    }

    private final Uri b(String s) {
        try {
            return Uri.parse(s);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    private final boolean b(Context context0, Uri uri0) {
        Intent intent0 = new Intent("android.intent.action.VIEW").setData(uri0);
        A.checkNotNullExpressionValue(intent0, "Intent(Intent.ACTION_VIEW).setData(url)");
        try {
            List list0 = context0.getPackageManager().queryIntentActivities(intent0, 0x10000);
            A.checkNotNullExpressionValue(list0, "pm.queryIntentActivities…nager.MATCH_DEFAULT_ONLY)");
            if(list0.size() == 1) {
                String s = ((ResolveInfo)s0.first(list0)).activityInfo.packageName;
                intent0.setPackage(s);
                intent0.addFlags(0x14000000);
                com.kakao.adfit.n.f.a(("Start Default Browser: " + s));
                context0.startActivity(intent0);
                return true;
            }
        }
        catch(Throwable unused_ex) {
        }
        return false;
    }

    public final long b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return b0.a(context0).getLong("adfit-rwbdt", 0L);
    }

    public final Boolean b() {
        return b0.c;
    }

    public final void b(Boolean boolean0) {
        b0.c = boolean0;
    }

    public final boolean b(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        Uri uri0 = this.b(s);
        return uri0 == null ? false : this.c(context0, uri0);
    }

    private final boolean c(Context context0, Uri uri0) {
        Intent intent0 = new Intent("android.intent.action.VIEW").setData(uri0);
        A.checkNotNullExpressionValue(intent0, "Intent(Intent.ACTION_VIEW).setData(url)");
        try {
            List list0 = context0.getPackageManager().queryIntentActivities(intent0, 0x10000);
            A.checkNotNullExpressionValue(list0, "pm.queryIntentActivities…nager.MATCH_DEFAULT_ONLY)");
            if(!list0.isEmpty() == 1) {
                intent0.addFlags(0x14000000);
                com.kakao.adfit.n.f.a("Start External Browser");
                context0.startActivity(intent0);
                return true;
            }
        }
        catch(Throwable unused_ex) {
        }
        return false;
    }

    public final Boolean c() {
        return b0.b;
    }

    public final String c(Context context0) {
        A.checkNotNullParameter(context0, "context");
        SharedPreferences sharedPreferences0 = b0.a(context0);
        String s = sharedPreferences0.getString("adfit-sdkid", null);
        if(s == null || T.isBlank(s)) {
            s = UUID.randomUUID().toString();
            sharedPreferences0.edit().putString("adfit-sdkid", s).apply();
        }
        return s;
    }

    public final boolean c(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        Uri uri0 = this.b(s);
        return uri0 == null ? false : this.d(context0, uri0);
    }

    public final boolean d(Context context0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "url");
        return this.a(context0, uri0) ? this.c(context0, uri0) : false;
    }
}

