package b4;

import W3.e;
import j4.Y;
import j4.a;
import java.util.Collections;
import java.util.List;

public final class b implements e {
    public final W3.b[] b;
    public final long[] c;

    public b(W3.b[] arr_b, long[] arr_v) {
        super();
        this.b = arr_b;
        this.c = arr_v;
    }

    @Override  // W3.e
    public List getCues(long v) {
        int v1 = Y.binarySearchFloor(this.c, v, true, false);
        if(v1 != -1) {
            W3.b b0 = this.b[v1];
            return b0 == W3.b.EMPTY ? Collections.emptyList() : Collections.singletonList(b0);
        }
        return Collections.emptyList();
    }

    @Override  // W3.e
    public long getEventTime(int v) {
        boolean z = false;
        a.checkArgument(v >= 0);
        long[] arr_v = this.c;
        if(v < arr_v.length) {
            z = true;
        }
        a.checkArgument(z);
        return arr_v[v];
    }

    @Override  // W3.e
    public int getEventTimeCount() {
        return this.c.length;
    }

    @Override  // W3.e
    public int getNextEventTimeIndex(long v) {
        int v1 = Y.binarySearchCeil(this.c, v, false, false);
        return v1 < this.c.length ? v1 : -1;
    }
}

