package ge;

import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final ge.s buildIfSupported() {
        return this.isSupported() ? new e() : null;
    }

    public final boolean isSupported() {
        return e.access$isSupported$cp();
    }
}

