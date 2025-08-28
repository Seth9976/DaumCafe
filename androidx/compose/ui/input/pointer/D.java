package androidx.compose.ui.input.pointer;

import kotlin.f;
import kotlin.jvm.internal.s;

public final class d {
    public static final int $stable = 8;
    public boolean a;
    public boolean b;

    public d() {
        this(false, false, 3, null);
    }

    public d(boolean z, boolean z1) {
        super();
        this.a = z;
        this.b = z1;
    }

    public d(boolean z, boolean z1, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        this(z, z1);
    }

    public final boolean getDownChange() {
        return this.b;
    }

    @f
    public static void getDownChange$annotations() {
    }

    public final boolean getPositionChange() {
        return this.a;
    }

    @f
    public static void getPositionChange$annotations() {
    }

    public final void setDownChange(boolean z) {
        this.b = z;
    }

    public final void setPositionChange(boolean z) {
        this.a = z;
    }
}

