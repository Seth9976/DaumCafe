package net.daum.mf.login.util;

import android.net.Uri;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;

public final class h implements u {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof h;
    }

    @Override
    public int hashCode() {
        return 2059131418;
    }

    public final h parse(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        Regex regex0 = new Regex("^(?:(?:(?:alpha|sandbox|cbt)-)?m\\.|www\\.)?daum.net$");
        String s = uri0.getHost();
        if(s == null) {
            s = "";
        }
        return regex0.matches(s) ? h.INSTANCE : null;
    }

    public final h parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }

    @Override
    public String toString() {
        return "Exit";
    }
}

