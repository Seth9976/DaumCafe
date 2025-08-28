package androidx.compose.material3.carousel;

import U7.p;
import W7.d;
import androidx.compose.foundation.pager.j;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import g0.e;

public final class m implements j {
    public static final int $stable;
    public final p a;
    public final float b;
    public final float c;
    public final D0 d;

    public m(p p0, float f, float f1) {
        super();
        this.a = p0;
        this.b = f;
        this.c = f1;
        this.d = S1.mutableStateOf$default(A.Companion.getEmpty(), null, 2, null);
    }

    @Override  // androidx.compose.foundation.pager.j
    public int calculateMainAxisPageSize(e e0, int v, int v1) {
        A a0 = new A(((r)this.a.invoke(((float)v), ((float)v1))), ((float)v), ((float)v1), this.b, this.c);
        this.d.setValue(a0);
        return this.getStrategy().isValid() ? d.roundToInt(this.getStrategy().getItemMainAxisSize()) : v;
    }

    public final A getStrategy() {
        return (A)this.d.getValue();
    }
}

