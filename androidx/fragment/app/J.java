package androidx.fragment.app;

import android.animation.AnimatorSet;
import kotlin.jvm.internal.A;

public final class j {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void reverse(AnimatorSet animatorSet0) {
        A.checkNotNullParameter(animatorSet0, "animatorSet");
        animatorSet0.reverse();
    }

    public final void setCurrentPlayTime(AnimatorSet animatorSet0, long v) {
        A.checkNotNullParameter(animatorSet0, "animatorSet");
        animatorSet0.setCurrentPlayTime(v);
    }
}

