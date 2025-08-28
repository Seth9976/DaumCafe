package U3;

import T3.o;
import com.google.android.exoplayer2.Format;
import java.util.List;

public final class j extends l implements o {
    public final m b;

    public j(long v, Format format0, String s, m m0, List list0) {
        super(v, format0, s, m0, list0);
        this.b = m0;
    }

    @Override  // U3.l
    public String getCacheKey() {
        return null;
    }

    @Override  // T3.o
    public long getDurationUs(long v, long v1) {
        return this.b.getSegmentDurationUs(v, v1);
    }

    @Override  // T3.o
    public long getFirstSegmentNum() {
        return this.b.getFirstSegmentNum();
    }

    @Override  // U3.l
    public o getIndex() {
        return this;
    }

    @Override  // U3.l
    public i getIndexUri() {
        return null;
    }

    @Override  // T3.o
    public int getSegmentCount(long v) {
        return this.b.getSegmentCount(v);
    }

    @Override  // T3.o
    public long getSegmentNum(long v, long v1) {
        return this.b.getSegmentNum(v, v1);
    }

    @Override  // T3.o
    public i getSegmentUrl(long v) {
        return this.b.getSegmentUrl(this, v);
    }

    @Override  // T3.o
    public long getTimeUs(long v) {
        return this.b.getSegmentTimeUs(v);
    }

    @Override  // T3.o
    public boolean isExplicit() {
        return this.b.isExplicit();
    }
}

