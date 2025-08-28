package androidx.compose.ui.text.font;

import kotlin.jvm.internal.s;

public final class o0 implements p0 {
    public static final int $stable;
    public final Object b;
    public final boolean c;

    public o0(Object object0, boolean z) {
        super();
        this.b = object0;
        this.c = z;
    }

    public o0(Object object0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = true;
        }
        this(object0, z);
    }

    @Override  // androidx.compose.ui.text.font.p0
    public boolean getCacheable() {
        return this.c;
    }

    @Override  // androidx.compose.ui.text.font.p0
    public Object getValue() {
        return this.b;
    }
}

