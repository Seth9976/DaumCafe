package net.daum.android.cafe.util;

import A6.a;
import android.os.Build.VERSION;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.MainApplication;

public final class j0 {
    public static final int $stable;
    public static final j0 INSTANCE;

    static {
        j0.INSTANCE = new j0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static String a(String s) {
        try {
            String s1 = (Build.VERSION.SDK_INT < 33 ? MainApplication.Companion.getInstance().getPackageManager().getPackageInfo(s, 0) : MainApplication.Companion.getInstance().getPackageManager().getPackageInfo(s, a.e())).versionName;
            A.checkNotNull(s1);
            return s1;
        }
        catch(Exception unused_ex) {
            return "Not Installed";
        }
    }

    public final String getDaumAppVersion() {
        return j0.a("net.daum.android.daum");
    }

    public final String getKakaoMapAppVersion() {
        return j0.a("net.daum.android.map");
    }
}

