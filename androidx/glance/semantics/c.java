package androidx.glance.semantics;

public final class c {
    public static final int $stable;
    public static final c INSTANCE;
    public static final SemanticsPropertyKey a;
    public static final SemanticsPropertyKey b;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.a = new SemanticsPropertyKey("ContentDescription", SemanticsProperties.ContentDescription.1.INSTANCE);
        c.b = new SemanticsPropertyKey("TestTag", SemanticsProperties.TestTag.1.INSTANCE);
    }

    public final SemanticsPropertyKey getContentDescription() {
        return c.a;
    }

    public final SemanticsPropertyKey getTestTag() {
        return c.b;
    }
}

