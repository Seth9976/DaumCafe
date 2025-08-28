package kotlinx.coroutines.internal;

import U7.p;
import kotlin.jvm.internal.s;

public final class z {
    public z(s s0) {
        super();
    }

    public final int addFailReason(long v) {
        return (v & 0x2000000000000000L) == 0L ? 1 : 2;
    }

    public final long updateHead(long v, int v1) {
        return v & 0xFFFFFFFFC0000000L | ((long)v1);
    }

    public final long updateTail(long v, int v1) {
        return v & 0xF00000003FFFFFFFL | ((long)v1) << 30;
    }

    public final Object withState(long v, p p0) {
        return p0.invoke(((int)(0x3FFFFFFFL & v)), ((int)((v & 0xFFFFFFFC0000000L) >> 30)));
    }

    public final long wo(long v, long v1) [...] // Inlined contents
}

