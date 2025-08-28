package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.N;

public abstract class f {
    public static final N a;

    static {
        f.a = new N("NO_ELEMENT");
    }

    @kotlin.f
    public static final c BroadcastChannel(int v) {
        if(v != -2) {
            switch(v) {
                case -1: {
                    return new u();
                }
                case 0: {
                    throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
                }
                default: {
                    if(v == 0x7FFFFFFF) {
                        throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
                    }
                    return new BroadcastChannelImpl(v);
                }
            }
        }
        return new BroadcastChannelImpl(k.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core());
    }

    public static final N access$getNO_ELEMENT$p() {
        return f.a;
    }
}

