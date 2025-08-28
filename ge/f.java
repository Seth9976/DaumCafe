package ge;

import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    // 去混淆评级： 低(20)
    public final g buildIfSupported() {
        return this.isSupported() ? new g(null) : null;
    }

    public final boolean isSupported() {
        return g.access$isSupported$cp();
    }
}

