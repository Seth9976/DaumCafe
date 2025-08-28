package net.daum.android.cafe.startup;

import android.content.Context;
import kotlin.jvm.internal.A;

public final class a {
    public static final a a;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final b resolve(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Context context1 = context0.getApplicationContext();
        if(context1 == null) {
            throw new IllegalStateException();
        }
        return (b)j7.b.fromApplication(context1, b.class);
    }
}

