package ge;

import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final ge.s buildIfSupported() {
        return this.isSupported() ? new b() : null;
    }

    public final boolean isSupported() {
        return b.access$isSupported$cp();
    }
}

