package kotlinx.coroutines;

import kotlinx.coroutines.internal.N;

public abstract class x0 {
    public static final N a;
    public static final N b;

    static {
        x0.a = new N("REMOVED_TASK");
        x0.b = new N("CLOSED_EMPTY");
    }

    public static final N access$getCLOSED_EMPTY$p() {
        return x0.b;
    }

    public static final N access$getDISPOSED_TASK$p() {
        return x0.a;
    }

    public static final long delayNanosToMillis(long v) [...] // Inlined contents

    public static final long delayToNanos(long v) {
        if(v > 0L) {
            return v < 0x8637BD05AF6L ? 1000000L * v : 0x7FFFFFFFFFFFFFFFL;
        }
        return 0L;
    }
}

