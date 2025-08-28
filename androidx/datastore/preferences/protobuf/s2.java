package androidx.datastore.preferences.protobuf;

public final class s2 implements e1 {
    public static final s2 a;

    static {
        s2.a = new s2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return Syntax.forNumber(v) != null;
    }
}

