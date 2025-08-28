package androidx.compose.ui.layout;

public final class z0 implements b1 {
    public static final z0 INSTANCE;

    static {
        z0.INSTANCE = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.layout.b1
    public boolean areCompatible(Object object0, Object object1) {
        return false;
    }

    @Override  // androidx.compose.ui.layout.b1
    public void getSlotsToRetain(a1 a10) {
        a10.clear();
    }
}

