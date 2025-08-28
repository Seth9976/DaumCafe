package c4;

import W3.e;
import j4.Y;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class h implements e {
    public final d b;
    public final long[] c;
    public final Map d;
    public final Map e;
    public final Map f;

    public h(d d0, Map map0, Map map1, Map map2) {
        super();
        this.b = d0;
        this.e = map1;
        this.f = map2;
        this.d = map0 == null ? Collections.emptyMap() : Collections.unmodifiableMap(map0);
        this.c = d0.getEventTimesUs();
    }

    @Override  // W3.e
    public List getCues(long v) {
        return this.b.getCues(v, this.d, this.e, this.f);
    }

    @Override  // W3.e
    public long getEventTime(int v) {
        return this.c[v];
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

