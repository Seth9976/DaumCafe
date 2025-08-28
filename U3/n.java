package U3;

import java.util.List;

public final class n extends m {
    public final List g;

    public n(i i0, long v, long v1, long v2, long v3, List list0, List list1) {
        super(i0, v, v1, v2, v3, list0);
        this.g = list1;
    }

    @Override  // U3.m
    public int getSegmentCount(long v) {
        return this.g.size();
    }

    @Override  // U3.m
    public i getSegmentUrl(l l0, long v) {
        return (i)this.g.get(((int)(v - this.d)));
    }

    @Override  // U3.m
    public boolean isExplicit() {
        return true;
    }
}

