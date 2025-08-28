package kotlinx.coroutines;

public final class f1 implements l0, x {
    public static final f1 INSTANCE;

    static {
        f1.INSTANCE = new f1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlinx.coroutines.x
    public boolean childCancelled(Throwable throwable0) {
        return false;
    }

    @Override  // kotlinx.coroutines.l0, kotlinx.coroutines.x
    public void dispose() {
    }

    @Override  // kotlinx.coroutines.x
    public N0 getParent() {
        return null;
    }

    @Override
    public String toString() {
        return "NonDisposableHandle";
    }
}

