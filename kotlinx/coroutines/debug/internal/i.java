package kotlinx.coroutines.debug.internal;

import O7.c;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public final class i implements c, d {
    public final d delegate;
    public final h info;

    public i(d d0, h h0) {
        super();
        this.delegate = d0;
        this.info = h0;
    }

    @Override  // O7.c
    public c getCallerFrame() {
        p p0 = this.info.getCreationStackBottom$kotlinx_coroutines_core();
        return p0 == null ? null : p0.getCallerFrame();
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return this.delegate.getContext();
    }

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        p p0 = this.info.getCreationStackBottom$kotlinx_coroutines_core();
        return p0 == null ? null : p0.getStackTraceElement();
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        DebugProbesImpl.access$probeCoroutineCompleted(DebugProbesImpl.INSTANCE, this);
        this.delegate.resumeWith(object0);
    }

    @Override
    public String toString() {
        return this.delegate.toString();
    }
}

