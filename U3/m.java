package U3;

import j4.Y;
import java.util.List;

public abstract class m extends r {
    public final long d;
    public final long e;
    public final List f;

    public m(i i0, long v, long v1, long v2, long v3, List list0) {
        super(i0, v, v1);
        this.d = v2;
        this.e = v3;
        this.f = list0;
    }

    public long getFirstSegmentNum() {
        return this.d;
    }

    public abstract int getSegmentCount(long arg1);

    public final long getSegmentDurationUs(long v, long v1) {
        long v2 = this.b;
        List list0 = this.f;
        if(list0 != null) {
            return ((p)list0.get(((int)(v - this.d)))).b * 1000000L / v2;
        }
        int v3 = this.getSegmentCount(v1);
        return v3 == -1 || v != this.getFirstSegmentNum() + ((long)v3) - 1L ? this.e * 1000000L / v2 : v1 - this.getSegmentTimeUs(v);
    }

    public long getSegmentNum(long v, long v1) {
        long v2 = this.getFirstSegmentNum();
        long v3 = (long)this.getSegmentCount(v1);
        if(v3 == 0L) {
            return v2;
        }
        if(this.f == null) {
            long v4 = v / (this.e * 1000000L / this.b) + this.d;
            if(v4 >= v2) {
                return v3 == -1L ? v4 : Math.min(v4, v2 + v3 - 1L);
            }
            return v2;
        }
        long v5 = v3 + v2 - 1L;
        long v6 = v2;
        while(v6 <= v5) {
            long v7 = (v5 - v6) / 2L + v6;
            int v8 = Long.compare(this.getSegmentTimeUs(v7), v);
            if(v8 < 0) {
                v6 = v7 + 1L;
                continue;
            }
            if(v8 > 0) {
                v5 = v7 - 1L;
                continue;
            }
            return v7;
        }
        return v6 == v2 ? v6 : v5;
    }

    public final long getSegmentTimeUs(long v) {
        return this.f == null ? Y.scaleLargeTimestamp((v - this.d) * this.e, 1000000L, this.b) : Y.scaleLargeTimestamp(((p)this.f.get(((int)(v - this.d)))).a - this.c, 1000000L, this.b);
    }

    public abstract i getSegmentUrl(l arg1, long arg2);

    public boolean isExplicit() {
        return this.f != null;
    }
}

