package ba;

import kotlin.jvm.internal.A;

public final class b extends f {
    public static final int $stable;
    public static final a Companion;

    static {
        b.Companion = new a(null);
        b.$stable = 8;
    }

    public b(e e0) {
        A.checkNotNullParameter(e0, "inputValidationListener");
        super("[a-zA-Z0-9.-]+", e0);
    }
}

