package androidx.recyclerview.widget;

public final class I1 implements M1 {
    public final H1 a;

    public I1() {
        super();
        this.a = new H1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.recyclerview.widget.M1
    public L1 createStableIdLookup() {
        return this.a;
    }
}

