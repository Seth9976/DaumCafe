package h6;

public final class b implements a {
    public static b a;

    @Override  // h6.a
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    public static b getInstance() {
        if(b.a == null) {
            b.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        return b.a;
    }
}

