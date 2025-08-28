package Y3;

import W3.e;
import java.util.List;

public final class k implements e {
    public final List b;

    public k(List list0) {
        super();
        this.b = list0;
    }

    @Override  // W3.e
    public List getCues(long v) {
        return this.b;
    }

    @Override  // W3.e
    public long getEventTime(int v) {
        return 0L;
    }

    @Override  // W3.e
    public int getEventTimeCount() {
        return 1;
    }

    @Override  // W3.e
    public int getNextEventTimeIndex(long v) {
        return -1;
    }
}

