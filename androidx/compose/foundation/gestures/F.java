package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.l0;

public final class f {
    public static final f a;
    public static final l0 b;
    public static final e c;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.b = androidx.compose.animation.core.f.spring$default(0.0f, 0.0f, null, 7, null);
        f.c = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final float defaultCalculateScrollDistance$foundation_release(float f, float f1, float f2) {
        float f3 = f1 + f;
        if((f < 0.0f || f3 > f2) && (f >= 0.0f || f3 <= f2)) {
            float f4 = f3 - f2;
            return Math.abs(f) < Math.abs(f4) ? f : f4;
        }
        return 0.0f;
    }

    public final g getDefaultBringIntoViewSpec$foundation_release() {
        return f.c;
    }

    public final androidx.compose.animation.core.e getDefaultScrollAnimationSpec() {
        return f.b;
    }
}

