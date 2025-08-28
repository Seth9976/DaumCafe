package androidx.window.core;

import android.util.Log;
import kotlin.jvm.internal.A;

public final class a implements f {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.window.core.f
    public void debug(String s, String s1) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "message");
        Log.d(s, s1);
    }
}

