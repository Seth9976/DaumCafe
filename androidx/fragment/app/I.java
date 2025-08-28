package androidx.fragment.app;

import android.animation.AnimatorSet;
import kotlin.jvm.internal.A;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final long totalDuration(AnimatorSet animatorSet0) {
        A.checkNotNullParameter(animatorSet0, "animatorSet");
        return animatorSet0.getTotalDuration();
    }
}

