package androidx.compose.material3;

import Z7.B;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;

public final class j implements i {
    public final z0 a;
    public final z0 b;
    public final z0 c;

    public j(float f, float f1, float f2) {
        super();
        this.a = U0.mutableFloatStateOf(f);
        this.b = U0.mutableFloatStateOf(f2);
        this.c = U0.mutableFloatStateOf(f1);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.material3.i
    public float getCollapsedFraction() {
        return this.getHeightOffsetLimit() == 0.0f ? 0.0f : this.getHeightOffset() / this.getHeightOffsetLimit();
    }

    @Override  // androidx.compose.material3.i
    public float getContentOffset() {
        return this.b.getFloatValue();
    }

    @Override  // androidx.compose.material3.i
    public float getHeightOffset() {
        return this.c.getFloatValue();
    }

    @Override  // androidx.compose.material3.i
    public float getHeightOffsetLimit() {
        return this.a.getFloatValue();
    }

    @Override  // androidx.compose.material3.i
    public void setContentOffset(float f) {
        this.b.setFloatValue(f);
    }

    @Override  // androidx.compose.material3.i
    public void setHeightOffset(float f) {
        float f1 = B.coerceIn(f, this.getHeightOffsetLimit(), 0.0f);
        this.c.setFloatValue(f1);
    }

    @Override  // androidx.compose.material3.i
    public void setHeightOffsetLimit(float f) {
        this.a.setFloatValue(f);
    }
}

