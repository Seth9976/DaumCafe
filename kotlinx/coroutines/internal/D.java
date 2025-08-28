package kotlinx.coroutines.internal;

public final class d extends l {
    public static final d INSTANCE;
    public static final c a;

    static {
        d.INSTANCE = new d();  // 初始化器: Lkotlinx/coroutines/internal/l;-><init>()V
        d.a = new c();
    }

    @Override  // kotlinx.coroutines.internal.l
    public U7.l get(Class class0) {
        return (U7.l)d.a.get(class0);
    }
}

