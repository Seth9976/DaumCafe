package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.m;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.h;

public abstract class o {
    public static h fuse$default(p p0, m m0, int v, BufferOverflow bufferOverflow0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
        }
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 2) != 0) {
            v = -3;
        }
        if((v1 & 4) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        return p0.fuse(m0, v, bufferOverflow0);
    }
}

