package retrofit2;

import kotlin.L;
import okhttp3.H0;

public final class e implements s {
    public static final e a;

    static {
        e.a = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((H0)object0));
    }

    public L convert(H0 h00) {
        h00.close();
        return L.INSTANCE;
    }
}

