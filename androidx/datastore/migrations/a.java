package androidx.datastore.migrations;

import android.content.Context;
import kotlin.jvm.internal.A;

public final class a {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final boolean deleteSharedPreferences(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "name");
        return context0.deleteSharedPreferences(s);
    }
}

