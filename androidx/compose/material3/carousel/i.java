package androidx.compose.material3.carousel;

import O.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;

public final class i implements h {
    public static final int $stable;
    public final z0 a;
    public final z0 b;
    public final z0 c;
    public final D0 d;

    public i() {
        super();
        this.a = U0.mutableFloatStateOf(0.0f);
        this.b = U0.mutableFloatStateOf(0.0f);
        this.c = U0.mutableFloatStateOf(0.0f);
        this.d = S1.mutableStateOf$default(l.Companion.getZero(), null, 2, null);
    }

    @Override  // androidx.compose.material3.carousel.h
    public l getMaskRect() {
        return this.getMaskRectState();
    }

    public final l getMaskRectState() {
        return (l)this.d.getValue();
    }

    @Override  // androidx.compose.material3.carousel.h
    public float getMaxSize() {
        return this.getMaxSizeState();
    }

    public final float getMaxSizeState() {
        return this.c.getFloatValue();
    }

    @Override  // androidx.compose.material3.carousel.h
    public float getMinSize() {
        return this.getMinSizeState();
    }

    public final float getMinSizeState() {
        return this.b.getFloatValue();
    }

    @Override  // androidx.compose.material3.carousel.h
    public float getSize() {
        return this.getSizeState();
    }

    public final float getSizeState() {
        return this.a.getFloatValue();
    }

    public final void setMaskRectState(l l0) {
        this.d.setValue(l0);
    }

    public final void setMaxSizeState(float f) {
        this.c.setFloatValue(f);
    }

    public final void setMinSizeState(float f) {
        this.b.setFloatValue(f);
    }

    public final void setSizeState(float f) {
        this.a.setFloatValue(f);
    }
}

