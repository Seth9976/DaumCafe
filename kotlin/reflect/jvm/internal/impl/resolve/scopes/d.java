package kotlin.reflect.jvm.internal.impl.resolve.scopes;

public final class d extends f {
    public static final d INSTANCE;
    public static final int a;

    static {
        d.INSTANCE = new d();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/resolve/scopes/f;-><init>()V
        int v = i.Companion.getALL_KINDS_MASK();
        int v1 = i.Companion.getFUNCTIONS_MASK();
        d.a = ~(i.Companion.getVARIABLES_MASK() | v1) & v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.f
    public int getFullyExcludedDescriptorKinds() {
        return d.a;
    }
}

