package U3;

import j4.Y;
import java.util.List;

public final class o extends m {
    public final t g;
    public final t h;
    public final long i;

    public o(i i0, long v, long v1, long v2, long v3, long v4, List list0, t t0, t t1) {
        super(i0, v, v1, v2, v4, list0);
        this.g = t0;
        this.h = t1;
        this.i = v3;
    }

    @Override  // U3.r
    public i getInitialization(l l0) {
        return this.g == null ? super.getInitialization(l0) : new i(this.g.buildUri(l0.format.id, 0L, l0.format.bitrate, 0L), 0L, -1L);
    }

    @Override  // U3.m
    public int getSegmentCount(long v) {
        List list0 = this.f;
        if(list0 != null) {
            return list0.size();
        }
        long v1 = this.i;
        if(v1 != -1L) {
            return (int)(v1 - this.d + 1L);
        }
        return v == 0x8000000000000001L ? -1 : ((int)Y.ceilDivide(v, this.e * 1000000L / this.b));
    }

    @Override  // U3.m
    public i getSegmentUrl(l l0, long v) {
        long v1 = this.d;
        List list0 = this.f;
        if(list0 != null) {
            long v2 = ((p)list0.get(((int)(v - v1)))).a;
            return new i(this.h.buildUri(l0.format.id, v, l0.format.bitrate, v2), 0L, -1L);
        }
        return new i(this.h.buildUri(l0.format.id, v, l0.format.bitrate, (v - v1) * this.e), 0L, -1L);
    }
}

