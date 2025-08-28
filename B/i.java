package B;

import androidx.compose.ui.platform.L0;
import kotlin.sequences.t;

public final class i implements b, L0 {
    public final float b;

    public i(float f) {
        super();
        this.b = f;
    }

    public final i copy(float f) {
        return new i(f);
    }

    public static i copy$default(i i0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = i0.b;
        }
        return i0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? Float.compare(this.b, ((i)object0).b) == 0 : false;
    }

    @Override  // androidx.compose.ui.platform.L0
    public t getInspectableElements() {
        return L0.super.getInspectableElements();
    }

    @Override  // androidx.compose.ui.platform.L0
    public String getNameFallback() {
        return L0.super.getNameFallback();
    }

    @Override  // androidx.compose.ui.platform.L0
    public Object getValueOverride() {
        return this.getValueOverride();
    }

    public String getValueOverride() {
        StringBuilder stringBuilder0 = new StringBuilder();
        return e.h(this.b, "px", stringBuilder0);
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b);
    }

    @Override  // B.b
    public float toPx-TmRCtEA(long v, g0.e e0) {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CornerSize(size = ");
        return e.h(this.b, ".px)", stringBuilder0);
    }
}

