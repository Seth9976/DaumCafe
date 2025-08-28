package U3;

import T3.o;

public final class s implements o {
    public final i a;

    public s(i i0) {
        super();
        this.a = i0;
    }

    @Override  // T3.o
    public long getDurationUs(long v, long v1) {
        return v1;
    }

    @Override  // T3.o
    public long getFirstSegmentNum() {
        return 0L;
    }

    @Override  // T3.o
    public int getSegmentCount(long v) {
        return 1;
    }

    @Override  // T3.o
    public long getSegmentNum(long v, long v1) {
        return 0L;
    }

    @Override  // T3.o
    public i getSegmentUrl(long v) {
        return this.a;
    }

    @Override  // T3.o
    public long getTimeUs(long v) {
        return 0L;
    }

    @Override  // T3.o
    public boolean isExplicit() {
        return true;
    }
}

