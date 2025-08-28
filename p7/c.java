package P7;

import R7.d;
import kotlin.j;

public abstract class c {
    public static final b IMPLEMENTATIONS;

    static {
        c.IMPLEMENTATIONS = new d();
    }

    public static final boolean apiVersionIsAtLeast(int v, int v1, int v2) {
        return j.CURRENT.isAtLeast(v, v1, v2);
    }
}

