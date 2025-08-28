package androidx.compose.animation.core;

import androidx.compose.runtime.S1;
import kotlin.jvm.internal.A;

public final class b0 extends D0 {
    public static final int $stable;
    public final androidx.compose.runtime.D0 b;
    public final androidx.compose.runtime.D0 c;

    public b0(Object object0) {
        super(null);
        this.b = S1.mutableStateOf$default(object0, null, 2, null);
        this.c = S1.mutableStateOf$default(object0, null, 2, null);
    }

    @Override  // androidx.compose.animation.core.D0
    public Object getCurrentState() {
        return this.b.getValue();
    }

    @Override  // androidx.compose.animation.core.D0
    public Object getTargetState() {
        return this.c.getValue();
    }

    // 去混淆评级： 低(20)
    public final boolean isIdle() {
        return A.areEqual(this.getCurrentState(), this.getTargetState()) && !this.isRunning$animation_core_release();
    }

    @Override  // androidx.compose.animation.core.D0
    public void setCurrentState$animation_core_release(Object object0) {
        this.b.setValue(object0);
    }

    public void setTargetState(Object object0) {
        this.c.setValue(object0);
    }

    @Override  // androidx.compose.animation.core.D0
    public void setTargetState$animation_core_release(Object object0) {
        this.setTargetState(object0);
    }

    @Override  // androidx.compose.animation.core.D0
    public void transitionConfigured$animation_core_release(Transition transition0) {
    }

    @Override  // androidx.compose.animation.core.D0
    public void transitionRemoved$animation_core_release() {
    }
}

