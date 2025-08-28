package Pc;

import android.net.Uri;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;
    public static final List a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = h0.listOf(new String[]{"javascript", "file", "content", "tel", "url", "data"});
        a.$stable = 8;
    }

    public final boolean isValidScheme(String s) {
        A.checkNotNullParameter(s, "urlString");
        Uri uri0 = Uri.parse(s);
        if(uri0 == null) {
            return false;
        }
        String s1 = uri0.getScheme();
        return !s0.contains(a.a, s1);
    }
}

