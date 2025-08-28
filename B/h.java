package B;

import O.r;
import androidx.compose.ui.platform.L0;
import kotlin.sequences.t;

public final class h implements b, L0 {
    public final float b;

    public h(float f) {
        super();
        this.b = f;
        if(f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    public final h copy(float f) {
        return new h(f);
    }

    public static h copy$default(h h0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = h0.b;
        }
        return h0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? Float.compare(this.b, ((h)object0).b) == 0 : false;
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
        return e.q(new StringBuilder(), this.b, '%');
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b);
    }

    @Override  // B.b
    public float toPx-TmRCtEA(long v, g0.e e0) {
        float f = r.getMinDimension-impl(v);
        return this.b / 100.0f * f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CornerSize(size = ");
        return e.h(this.b, "%)", stringBuilder0);
    }
}

