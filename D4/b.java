package d4;

import W3.e;
import j4.a;
import java.util.Collections;
import java.util.List;

public final class b implements e {
    public static final b EMPTY;
    public final List b;

    static {
        b.EMPTY = new b();
    }

    public b() {
        super();
        this.b = Collections.emptyList();
    }

    public b(W3.b b0) {
        super();
        this.b = Collections.singletonList(b0);
    }

    @Override  // W3.e
    public List getCues(long v) {
        return v < 0L ? Collections.emptyList() : this.b;
    }

    @Override  // W3.e
    public long getEventTime(int v) {
        a.checkArgument(v == 0);
        return 0L;
    }

    @Override  // W3.e
    public int getEventTimeCount() {
        return 1;
    }

    @Override  // W3.e
    public int getNextEventTimeIndex(long v) {
        return v >= 0L ? -1 : 0;
    }
}

