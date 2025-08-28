package kotlin.uuid;

import java.security.SecureRandom;

public final class a {
    public static final a INSTANCE;
    public static final SecureRandom a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = new SecureRandom();
    }

    public final SecureRandom getInstance() {
        return a.a;
    }
}

