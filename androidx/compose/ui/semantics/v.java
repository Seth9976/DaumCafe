package androidx.compose.ui.semantics;

public final class v {
    public static final int $stable;
    public static final v INSTANCE;
    public static final SemanticsPropertyKey a;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.a = new SemanticsPropertyKey("TestTagsAsResourceId", false, SemanticsPropertiesAndroid.TestTagsAsResourceId.1.INSTANCE);
        v.$stable = 8;
    }

    public final SemanticsPropertyKey getTestTagsAsResourceId() {
        return v.a;
    }

    public static void getTestTagsAsResourceId$annotations() {
    }
}

