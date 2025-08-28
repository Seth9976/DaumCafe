package androidx.compose.ui.layout;

import U7.p;
import kotlin.jvm.internal.s;

public abstract class b {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final int Unspecified = 0x80000000;
    public final p a;

    static {
        b.Companion = new a(null);
    }

    public b(p p0, s s0) {
        super();
        this.a = p0;
    }

    public final p getMerger$ui_release() {
        return this.a;
    }
}

