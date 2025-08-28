package E6;

import android.view.animation.Interpolator;

public final class d implements Interpolator {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return f - 1.0f + 1.0f;
    }
}

