package net.daum.android.cafe.util.setting;

public final class l {
    public static final int $stable;
    public static final l INSTANCE;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    public static final boolean isDev() {
        return a.INSTANCE.isDevOrInhouse() && SettingManager.INSTANCE.getDevMode().isDev();
    }
}

