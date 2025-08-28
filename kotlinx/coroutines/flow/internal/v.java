package kotlinx.coroutines.flow.internal;

import O7.c;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public final class v implements c, d {
    public final d b;
    public final m c;

    public v(d d0, m m0) {
        super();
        this.b = d0;
        this.c = m0;
    }

    // 去混淆评级： 低(20)
    @Override  // O7.c
    public c getCallerFrame() {
        return this.b instanceof c ? ((c)this.b) : null;
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return this.c;
    }

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        this.b.resumeWith(object0);
    }
}

