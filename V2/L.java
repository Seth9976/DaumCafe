package v2;

import com.airbnb.lottie.parser.moshi.b;

public final class l implements N {
    public static final l INSTANCE;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public Float parse(b b0, float f) {
        return (float)(t.d(b0) * f);
    }

    @Override  // v2.N
    public Object parse(b b0, float f) {
        return this.parse(b0, f);
    }
}

