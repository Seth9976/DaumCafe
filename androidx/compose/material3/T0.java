package androidx.compose.material3;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;

public final class t0 {
    public static final int $stable;
    public final D0 a;
    public final z0 b;
    public final z0 c;

    public t0() {
        super();
        this.a = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.b = U0.mutableFloatStateOf(0.0f);
        this.c = U0.mutableFloatStateOf(0.0f);
    }

    public final void clear() {
        this.setSwipeEdgeMatchesDrawer(true);
        this.setScaleXDistance(0.0f);
        this.setScaleYDistance(0.0f);
    }

    public final float getScaleXDistance() {
        return this.b.getFloatValue();
    }

    public final float getScaleYDistance() {
        return this.c.getFloatValue();
    }

    public final boolean getSwipeEdgeMatchesDrawer() {
        return ((Boolean)this.a.getValue()).booleanValue();
    }

    public final void setScaleXDistance(float f) {
        this.b.setFloatValue(f);
    }

    public final void setScaleYDistance(float f) {
        this.c.setFloatValue(f);
    }

    public final void setSwipeEdgeMatchesDrawer(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }

    public final void update(float f, boolean z, boolean z1, float f1, float f2, float f3) {
        this.setSwipeEdgeMatchesDrawer(z != z1);
        if(!this.getSwipeEdgeMatchesDrawer()) {
            f1 = f2;
        }
        this.setScaleXDistance(f * f1 + (1.0f - f) * 0.0f);
        this.setScaleYDistance(f * f3 + (1.0f - f) * 0.0f);
    }
}

