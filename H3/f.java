package H3;

import j4.E;
import x3.j;
import x3.n;

public final class f {
    public static final int SIZE_IN_BYTES = 8;
    public final int id;
    public final long size;

    public f(int v, long v1) {
        super();
        this.id = v;
        this.size = v1;
    }

    public static f peek(n n0, E e0) {
        ((j)n0).peekFully(e0.data, 0, 8);
        e0.setPosition(0);
        return new f(e0.readInt(), e0.readLittleEndianUnsignedInt());
    }
}

