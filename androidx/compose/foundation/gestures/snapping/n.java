package androidx.compose.foundation.gestures.snapping;

public final class n implements p {
    public static final int $stable;
    public static final n INSTANCE;

    static {
        n.INSTANCE = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.gestures.snapping.p
    public int position(int v, int v1, int v2, int v3, int v4, int v5) {
        return (v - v2 - v3) / 2 - v1 / 2;
    }

    @Override
    public String toString() {
        return "Center";
    }
}

