package net.daum.android.cafe.util.setting;

import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isBeta() {
        return A.areEqual("prod", "beta");
    }

    // 去混淆评级： 低(20)
    public final boolean isDevOrInhouse() {
        return A.areEqual("prod", "dev") || A.areEqual("prod", "inhouse");
    }
}

