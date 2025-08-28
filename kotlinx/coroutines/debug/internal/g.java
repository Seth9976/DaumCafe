package kotlinx.coroutines.debug.internal;

import O7.c;
import java.util.List;
import kotlin.coroutines.m;

public final class g {
    public final m a;
    public final p b;
    public final long c;
    public final List d;
    public final String e;
    public final Thread f;
    public final c g;
    public final List h;

    public g(h h0, m m0) {
        super();
        this.a = m0;
        this.b = h0.getCreationStackBottom$kotlinx_coroutines_core();
        this.c = h0.sequenceNumber;
        this.d = h0.getCreationStackTrace();
        this.e = h0.getState$kotlinx_coroutines_core();
        this.f = h0.lastObservedThread;
        this.g = h0.getLastObservedFrame$kotlinx_coroutines_core();
        this.h = h0.lastObservedStackTrace$kotlinx_coroutines_core();
    }

    public final m getContext() {
        return this.a;
    }

    public final c getCreationStackBottom$kotlinx_coroutines_core() {
        return this.b;
    }

    public final List getCreationStackTrace() {
        return this.d;
    }

    public final c getLastObservedFrame() {
        return this.g;
    }

    public final Thread getLastObservedThread() {
        return this.f;
    }

    public final long getSequenceNumber() {
        return this.c;
    }

    public final String getState() {
        return this.e;
    }

    public final List lastObservedStackTrace() {
        return this.h;
    }
}

