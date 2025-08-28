package net.daum.android.cafe.activity.notice;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.A;

public final class i0 {
    public static final int $stable;
    public static final i0 INSTANCE;

    static {
        i0.INSTANCE = new i0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void obtainTouchEvent(float f, float f1, int v, View view0) {
        A.checkNotNullParameter(view0, "view");
        MotionEvent motionEvent0 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), v, f, f1, 0);
        view0.dispatchTouchEvent(motionEvent0);
        motionEvent0.recycle();
    }
}

