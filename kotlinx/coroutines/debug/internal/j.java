package kotlinx.coroutines.debug.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.s;

public final class j {
    public static final AtomicIntegerFieldUpdater a;
    public static final AtomicLongFieldUpdater b;
    private volatile int installations$volatile;
    private volatile long sequenceNumber$volatile;

    static {
        j.a = AtomicIntegerFieldUpdater.newUpdater(j.class, "installations$volatile");
        j.b = AtomicLongFieldUpdater.newUpdater(j.class, "sequenceNumber$volatile");
    }

    public j(s s0) {
        super();
    }

    public static final AtomicIntegerFieldUpdater access$getInstallations$volatile$FU() {
        return j.a;
    }

    public static final AtomicLongFieldUpdater access$getSequenceNumber$volatile$FU() {
        return j.b;
    }
}

