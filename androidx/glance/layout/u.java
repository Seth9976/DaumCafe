package androidx.glance.layout;

import androidx.glance.y;
import f1.e;

public final class u implements t {
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.layout.t
    public y defaultWeight(y y0) {
        return y0.then(new w(e.INSTANCE));
    }
}

