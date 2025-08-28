package androidx.compose.ui.platform;

import android.os.Build.VERSION;
import android.view.ViewConfiguration;

public final class m0 implements F1 {
    public static final int $stable = 8;
    public final ViewConfiguration a;

    public m0(ViewConfiguration viewConfiguration0) {
        super();
        this.a = viewConfiguration0;
    }

    @Override  // androidx.compose.ui.platform.F1
    public long getDoubleTapMinTimeMillis() {
        return 40L;
    }

    @Override  // androidx.compose.ui.platform.F1
    public long getDoubleTapTimeoutMillis() {
        return 300L;
    }

    @Override  // androidx.compose.ui.platform.F1
    public float getHandwritingGestureLineMargin() {
        return Build.VERSION.SDK_INT < 34 ? F1.super.getHandwritingGestureLineMargin() : n0.INSTANCE.getScaledHandwritingGestureLineMargin(this.a);
    }

    @Override  // androidx.compose.ui.platform.F1
    public float getHandwritingSlop() {
        return Build.VERSION.SDK_INT < 34 ? F1.super.getHandwritingSlop() : n0.INSTANCE.getScaledHandwritingSlop(this.a);
    }

    @Override  // androidx.compose.ui.platform.F1
    public long getLongPressTimeoutMillis() {
        return (long)ViewConfiguration.getLongPressTimeout();
    }

    @Override  // androidx.compose.ui.platform.F1
    public float getMaximumFlingVelocity() {
        return (float)this.a.getScaledMaximumFlingVelocity();
    }

    @Override  // androidx.compose.ui.platform.F1
    public long getMinimumTouchTargetSize-MYxV2XQ() {
        return F1.super.getMinimumTouchTargetSize-MYxV2XQ();
    }

    @Override  // androidx.compose.ui.platform.F1
    public float getTouchSlop() {
        return (float)this.a.getScaledTouchSlop();
    }
}

