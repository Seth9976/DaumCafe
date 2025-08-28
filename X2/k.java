package X2;

public abstract class k {
    public static k newInstance() {
        return new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public abstract void setRecycled(boolean arg1);

    public abstract void throwIfRecycled();
}

