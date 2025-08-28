package androidx.core.os;

import android.os.ext.SdkExtensions;

public final class a {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int getExtensionVersion(int v) {
        return SdkExtensions.getExtensionVersion(v);
    }
}

