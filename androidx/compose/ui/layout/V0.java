package androidx.compose.ui.layout;

import androidx.compose.ui.w;
import kotlin.jvm.internal.s;

public final class v0 {
    public static final int $stable = 8;
    public final w a;
    public final N b;
    public final Object c;

    public v0(w w0, N n0, Object object0) {
        super();
        this.a = w0;
        this.b = n0;
        this.c = object0;
    }

    public v0(w w0, N n0, Object object0, int v, s s0) {
        if((v & 4) != 0) {
            object0 = null;
        }
        this(w0, n0, object0);
    }

    public final N getCoordinates() {
        return this.b;
    }

    public final Object getExtra() {
        return this.c;
    }

    public final w getModifier() {
        return this.a;
    }

    @Override
    public String toString() {
        return "ModifierInfo(" + this.a + ", " + this.b + ", " + this.c + ')';
    }
}

