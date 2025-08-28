package kotlinx.coroutines.debug.internal;

import O7.c;

public final class p implements c {
    public final c b;
    public final StackTraceElement stackTraceElement;

    public p(c c0, StackTraceElement stackTraceElement0) {
        super();
        this.b = c0;
        this.stackTraceElement = stackTraceElement0;
    }

    @Override  // O7.c
    public c getCallerFrame() {
        return this.b;
    }

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        return this.stackTraceElement;
    }
}

