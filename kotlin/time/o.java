package kotlin.time;

import kotlin.jvm.internal.A;

public abstract class o {
    public static final c a;

    static {
        o.a = P7.c.IMPLEMENTATIONS.getSystemClock();
    }

    public static final Object serializedInstant(Instant instant0) {
        A.checkNotNullParameter(instant0, "instant");
        return new InstantSerialized(instant0.getEpochSeconds(), instant0.getNanosecondsOfSecond());
    }

    public static final Instant systemClockNow() {
        return o.a.now();
    }
}

