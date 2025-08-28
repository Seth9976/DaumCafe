package net.daum.mf.login.util;

import android.net.Uri;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

public final class o implements u {
    public static final o INSTANCE;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof o;
    }

    @Override
    public int hashCode() {
        return 0x5C98C567;
    }

    public final o parse(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        String s = uri0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return N.startsWith(s, "daumloginglue://login?action=withdrawmember", true) ? o.INSTANCE : null;
    }

    public final o parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }

    @Override
    public String toString() {
        return "WithDraw";
    }
}

