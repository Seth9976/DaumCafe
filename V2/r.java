package v2;

import com.airbnb.lottie.parser.moshi.b;

public final class r implements N {
    public static final r INSTANCE;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public Integer parse(b b0, float f) {
        return Math.round(t.d(b0) * f);
    }

    @Override  // v2.N
    public Object parse(b b0, float f) {
        return this.parse(b0, f);
    }
}

