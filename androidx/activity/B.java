package androidx.activity;

import android.window.BackEvent;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final BackEvent createOnBackEvent(float f, float f1, float f2, int v) {
        return new BackEvent(f, f1, f2, v);
    }

    public final float progress(BackEvent backEvent0) {
        A.checkNotNullParameter(backEvent0, "backEvent");
        return backEvent0.getProgress();
    }

    public final int swipeEdge(BackEvent backEvent0) {
        A.checkNotNullParameter(backEvent0, "backEvent");
        return backEvent0.getSwipeEdge();
    }

    public final float touchX(BackEvent backEvent0) {
        A.checkNotNullParameter(backEvent0, "backEvent");
        return backEvent0.getTouchX();
    }

    public final float touchY(BackEvent backEvent0) {
        A.checkNotNullParameter(backEvent0, "backEvent");
        return backEvent0.getTouchY();
    }
}

