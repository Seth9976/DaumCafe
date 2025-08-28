package kotlinx.coroutines.android;

import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.r;

public abstract class d extends c1 implements e0 {
    public d(s s0) {
        super();
    }

    @Override  // kotlinx.coroutines.e0
    @f
    public Object delay(long v, kotlin.coroutines.d d0) {
        return d0.delay(this, v, d0);
    }

    public abstract d getImmediate();

    @Override  // kotlinx.coroutines.e0
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        return d0.invokeOnTimeout(this, v, runnable0, m0);
    }

    @Override  // kotlinx.coroutines.e0
    public abstract void scheduleResumeAfterDelay(long arg1, r arg2);
}

