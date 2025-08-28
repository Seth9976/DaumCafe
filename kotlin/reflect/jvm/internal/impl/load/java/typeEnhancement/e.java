package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.types.T;

public final class e {
    public final T a;
    public final int b;
    public final boolean c;

    public e(T t0, int v, boolean z) {
        super();
        this.a = t0;
        this.b = v;
        this.c = z;
    }

    public final boolean getForWarnings() {
        return this.c;
    }

    public final int getSubtreeSize() {
        return this.b;
    }

    public final T getType() {
        return this.a;
    }
}

