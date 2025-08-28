package kotlinx.coroutines.channels;

import U7.l;
import kotlin.f;

public abstract class n {
    @f
    public static final k Channel(int v) {
        return n.Channel$default(v, null, null, 6, null);
    }

    public static final k Channel(int v, BufferOverflow bufferOverflow0, l l0) {
        if(v != -2) {
            switch(v) {
                case -1: {
                    if(bufferOverflow0 != BufferOverflow.SUSPEND) {
                        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                    }
                    return new v(1, BufferOverflow.DROP_OLDEST, l0);
                }
                case 0: {
                    return bufferOverflow0 == BufferOverflow.SUSPEND ? new BufferedChannel(0, l0) : new v(1, bufferOverflow0, l0);
                }
                default: {
                    if(v != 0x7FFFFFFF) {
                        return bufferOverflow0 == BufferOverflow.SUSPEND ? new BufferedChannel(v, l0) : new v(v, bufferOverflow0, l0);
                    }
                    return new BufferedChannel(0x7FFFFFFF, l0);
                }
            }
        }
        return bufferOverflow0 == BufferOverflow.SUSPEND ? new BufferedChannel(k.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core(), l0) : new v(1, bufferOverflow0, l0);
    }

    public static k Channel$default(int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        return n.Channel(v);
    }

    public static k Channel$default(int v, BufferOverflow bufferOverflow0, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        if((v1 & 4) != 0) {
            l0 = null;
        }
        return n.Channel(v, bufferOverflow0, l0);
    }

    // 去混淆评级： 低(20)
    public static final Object getOrElse-WpGqRn0(Object object0, l l0) {
        return object0 instanceof q ? l0.invoke(r.exceptionOrNull-impl(object0)) : object0;
    }

    public static final Object onClosed-WpGqRn0(Object object0, l l0) {
        if(object0 instanceof o) {
            l0.invoke(r.exceptionOrNull-impl(object0));
        }
        return object0;
    }

    public static final Object onFailure-WpGqRn0(Object object0, l l0) {
        if(object0 instanceof q) {
            l0.invoke(r.exceptionOrNull-impl(object0));
        }
        return object0;
    }

    public static final Object onSuccess-WpGqRn0(Object object0, l l0) {
        if(!(object0 instanceof q)) {
            l0.invoke(object0);
        }
        return object0;
    }
}

