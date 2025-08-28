package E6;

import android.view.animation.Interpolator;

public final class c implements Interpolator {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return f;
    }
}

