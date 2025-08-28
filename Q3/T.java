package Q3;

import r3.h0;
import r3.i0;
import r3.j0;

public abstract class t extends j0 {
    public final j0 a;

    public t(j0 j00) {
        super();
        this.a = j00;
    }

    @Override  // r3.j0
    public int getFirstWindowIndex(boolean z) {
        return this.a.getFirstWindowIndex(z);
    }

    @Override  // r3.j0
    public int getIndexOfPeriod(Object object0) {
        return this.a.getIndexOfPeriod(object0);
    }

    @Override  // r3.j0
    public int getLastWindowIndex(boolean z) {
        return this.a.getLastWindowIndex(z);
    }

    @Override  // r3.j0
    public int getNextWindowIndex(int v, int v1, boolean z) {
        return this.a.getNextWindowIndex(v, v1, z);
    }

    @Override  // r3.j0
    public h0 getPeriod(int v, h0 h00, boolean z) {
        return this.a.getPeriod(v, h00, z);
    }

    @Override  // r3.j0
    public int getPeriodCount() {
        return this.a.getPeriodCount();
    }

    @Override  // r3.j0
    public int getPreviousWindowIndex(int v, int v1, boolean z) {
        return this.a.getPreviousWindowIndex(v, v1, z);
    }

    @Override  // r3.j0
    public Object getUidOfPeriod(int v) {
        return this.a.getUidOfPeriod(v);
    }

    @Override  // r3.j0
    public i0 getWindow(int v, i0 i00, long v1) {
        return this.a.getWindow(v, i00, v1);
    }

    @Override  // r3.j0
    public int getWindowCount() {
        return this.a.getWindowCount();
    }
}

