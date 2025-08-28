package a4;

import W3.e;
import j4.Y;
import j4.a;
import java.util.Collections;
import java.util.List;

public final class f implements e {
    public final List b;
    public final List c;

    public f(List list0, List list1) {
        super();
        this.b = list0;
        this.c = list1;
    }

    @Override  // W3.e
    public List getCues(long v) {
        int v1 = Y.binarySearchFloor(this.c, v, true, false);
        return v1 == -1 ? Collections.emptyList() : ((List)this.b.get(v1));
    }

    @Override  // W3.e
    public long getEventTime(int v) {
        boolean z = false;
        a.checkArgument(v >= 0);
        List list0 = this.c;
        if(v < list0.size()) {
            z = true;
        }
        a.checkArgument(z);
        return (long)(((Long)list0.get(v)));
    }

    @Override  // W3.e
    public int getEventTimeCount() {
        return this.c.size();
    }

    @Override  // W3.e
    public int getNextEventTimeIndex(long v) {
        int v1 = Y.binarySearchCeil(this.c, v, false, false);
        return v1 < this.c.size() ? v1 : -1;
    }
}

