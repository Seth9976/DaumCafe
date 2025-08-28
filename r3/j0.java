package r3;

import android.util.Pair;
import j4.a;

public abstract class j0 {
    public static final j0 EMPTY;

    static {
        j0.EMPTY = new g0();  // 初始化器: Lr3/j0;-><init>()V
    }

    public j0() {
        super();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j0)) {
            return false;
        }
        if(((j0)object0).getWindowCount() == this.getWindowCount() && ((j0)object0).getPeriodCount() == this.getPeriodCount()) {
            i0 i00 = new i0();
            h0 h00 = new h0();
            i0 i01 = new i0();
            h0 h01 = new h0();
            for(int v = 0; v < this.getWindowCount(); ++v) {
                if(!this.getWindow(v, i00).equals(((j0)object0).getWindow(v, i01))) {
                    return false;
                }
            }
            for(int v1 = 0; v1 < this.getPeriodCount(); ++v1) {
                if(!this.getPeriod(v1, h00, true).equals(((j0)object0).getPeriod(v1, h01, true))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    // 去混淆评级： 低(20)
    public int getFirstWindowIndex(boolean z) {
        return this.isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object arg1);

    // 去混淆评级： 低(20)
    public int getLastWindowIndex(boolean z) {
        return this.isEmpty() ? -1 : this.getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int v, h0 h00, i0 i00, int v1, boolean z) {
        int v2 = this.getPeriod(v, h00).windowIndex;
        if(this.getWindow(v2, i00).lastPeriodIndex == v) {
            int v3 = this.getNextWindowIndex(v2, v1, z);
            return v3 == -1 ? -1 : this.getWindow(v3, i00).firstPeriodIndex;
        }
        return v + 1;
    }

    public int getNextWindowIndex(int v, int v1, boolean z) {
        switch(v1) {
            case 0: {
                return v == this.getLastWindowIndex(z) ? -1 : v + 1;
            }
            case 1: {
                return v;
            }
            default: {
                if(v1 != 2) {
                    throw new IllegalStateException();
                }
                return v == this.getLastWindowIndex(z) ? this.getFirstWindowIndex(z) : v + 1;
            }
        }
    }

    public final h0 getPeriod(int v, h0 h00) {
        return this.getPeriod(v, h00, false);
    }

    public abstract h0 getPeriod(int arg1, h0 arg2, boolean arg3);

    public h0 getPeriodByUid(Object object0, h0 h00) {
        return this.getPeriod(this.getIndexOfPeriod(object0), h00, true);
    }

    public abstract int getPeriodCount();

    public final Pair getPeriodPosition(i0 i00, h0 h00, int v, long v1) {
        return (Pair)a.checkNotNull(this.getPeriodPosition(i00, h00, v, v1, 0L));
    }

    public final Pair getPeriodPosition(i0 i00, h0 h00, int v, long v1, long v2) {
        a.checkIndex(v, 0, this.getWindowCount());
        this.getWindow(v, i00, v2);
        if(v1 == 0x8000000000000001L) {
            v1 = i00.getDefaultPositionUs();
            if(v1 == 0x8000000000000001L) {
                return null;
            }
        }
        int v3 = i00.firstPeriodIndex;
        long v4 = i00.getPositionInFirstPeriodUs() + v1;
        for(long v5 = this.getPeriod(v3, h00, true).getDurationUs(); v5 != 0x8000000000000001L && v4 >= v5 && v3 < i00.lastPeriodIndex; v5 = this.getPeriod(v3, h00, true).getDurationUs()) {
            v4 -= v5;
            ++v3;
        }
        return Pair.create(a.checkNotNull(h00.uid), v4);
    }

    public int getPreviousWindowIndex(int v, int v1, boolean z) {
        switch(v1) {
            case 0: {
                return v == this.getFirstWindowIndex(z) ? -1 : v - 1;
            }
            case 1: {
                return v;
            }
            default: {
                if(v1 != 2) {
                    throw new IllegalStateException();
                }
                return v == this.getFirstWindowIndex(z) ? this.getLastWindowIndex(z) : v - 1;
            }
        }
    }

    public abstract Object getUidOfPeriod(int arg1);

    public final i0 getWindow(int v, i0 i00) {
        return this.getWindow(v, i00, 0L);
    }

    public abstract i0 getWindow(int arg1, i0 arg2, long arg3);

    @Deprecated
    public final i0 getWindow(int v, i0 i00, boolean z) {
        return this.getWindow(v, i00, 0L);
    }

    public abstract int getWindowCount();

    @Override
    public int hashCode() {
        i0 i00 = new i0();
        h0 h00 = new h0();
        int v = this.getWindowCount() + 0xD9;
        for(int v2 = 0; v2 < this.getWindowCount(); ++v2) {
            v = v * 0x1F + this.getWindow(v2, i00).hashCode();
        }
        int v3 = this.getPeriodCount() + v * 0x1F;
        for(int v1 = 0; v1 < this.getPeriodCount(); ++v1) {
            v3 = v3 * 0x1F + this.getPeriod(v1, h00, true).hashCode();
        }
        return v3;
    }

    public final boolean isEmpty() {
        return this.getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int v, h0 h00, i0 i00, int v1, boolean z) {
        return this.getNextPeriodIndex(v, h00, i00, v1, z) == -1;
    }
}

