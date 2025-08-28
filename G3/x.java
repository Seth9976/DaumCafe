package G3;

import j4.Q;
import x3.b;
import x3.g;

public final class x extends g {
    public x(Q q0, long v, long v1) {
        super(new b(), new w(q0), v, v + 1L, 0L, v1, 0xBCL, 1000);
    }

    public static int b(int v, byte[] arr_b) {
        return arr_b[v + 3] & 0xFF | ((arr_b[v] & 0xFF) << 24 | (arr_b[v + 1] & 0xFF) << 16 | (arr_b[v + 2] & 0xFF) << 8);
    }
}

