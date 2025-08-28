package retrofit2;

import okhttp3.H0;

public final class f implements s {
    public static final f a;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((H0)object0));
    }

    public Void convert(H0 h00) {
        h00.close();
        return null;
    }
}

