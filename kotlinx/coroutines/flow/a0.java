package kotlinx.coroutines.flow;

import kotlin.coroutines.m;
import kotlinx.coroutines.channels.BufferOverflow;

public final class a0 {
    public final m context;
    public final int extraBufferCapacity;
    public final BufferOverflow onBufferOverflow;
    public final h upstream;

    public a0(h h0, int v, BufferOverflow bufferOverflow0, m m0) {
        super();
        this.upstream = h0;
        this.extraBufferCapacity = v;
        this.onBufferOverflow = bufferOverflow0;
        this.context = m0;
    }
}

