package ge;

import kotlin.jvm.internal.s;

public final class p {
    public p(s s0) {
        super();
    }

    // 去混淆评级： 低(20)
    public final q buildIfSupported() {
        return this.isSupported() ? new q(null) : null;
    }

    public final boolean isSupported() {
        return q.access$isSupported$cp();
    }
}

