package B;

import androidx.compose.ui.platform.L0;
import g0.e;
import g0.j;
import kotlin.jvm.internal.s;
import kotlin.sequences.t;

public final class f implements b, L0 {
    public final float b;

    public f(float f, s s0) {
        super();
        this.b = f;
    }

    public final f copy-0680j_4(float f) {
        return new f(f, null);
    }

    public static f copy-0680j_4$default(f f0, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f1 = f0.b;
        }
        return f0.copy-0680j_4(f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? j.equals-impl0(this.b, ((f)object0).b) : false;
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
        return j.box-impl(this.getValueOverride-D9Ej5fM());
    }

    public float getValueOverride-D9Ej5fM() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.b);
    }

    @Override  // B.b
    public float toPx-TmRCtEA(long v, e e0) {
        return e0.toPx-0680j_4(this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CornerSize(size = ");
        return B.e.h(this.b, ".dp)", stringBuilder0);
    }
}

