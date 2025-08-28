package androidx.glance.layout;

import androidx.glance.y;
import f1.e;

public final class h implements g {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.layout.g
    public y defaultWeight(y y0) {
        return y0.then(new o(e.INSTANCE));
    }
}

