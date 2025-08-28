package N;

import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public static final int access$generateId(h h0) {
        __monitor_enter(h0);
        try {
            ++i.e;
        }
        catch(Throwable throwable0) {
            __monitor_exit(h0);
            throw throwable0;
        }
        __monitor_exit(h0);
        return i.e;
    }
}

