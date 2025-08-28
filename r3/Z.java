package r3;

import j4.Y;

public final class z implements Comparable {
    public final W message;
    public int resolvedPeriodIndex;
    public long resolvedPeriodTimeUs;
    public Object resolvedPeriodUid;

    public z(W w0) {
        super();
        this.message = w0;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((z)object0));
    }

    public int compareTo(z z0) {
        Object object0 = this.resolvedPeriodUid;
        if((object0 == null ? 1 : 0) != (z0.resolvedPeriodUid == null ? 1 : 0)) {
            return object0 == null ? 1 : -1;
        }
        if(object0 == null) {
            return 0;
        }
        int v = this.resolvedPeriodIndex - z0.resolvedPeriodIndex;
        return v == 0 ? Y.compareLong(this.resolvedPeriodTimeUs, z0.resolvedPeriodTimeUs) : v;
    }

    public void setResolvedPosition(int v, long v1, Object object0) {
        this.resolvedPeriodIndex = v;
        this.resolvedPeriodTimeUs = v1;
        this.resolvedPeriodUid = object0;
    }
}

