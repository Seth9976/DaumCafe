package androidx.recyclerview.widget;

public final class K1 implements M1 {
    public final J1 a;

    public K1() {
        super();
        this.a = new J1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.recyclerview.widget.M1
    public L1 createStableIdLookup() {
        return this.a;
    }
}

