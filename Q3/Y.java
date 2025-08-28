package Q3;

import r3.h0;
import r3.i0;
import r3.j0;

public final class y extends j0 {
    public final Object a;

    public y(Object object0) {
        super();
        this.a = object0;
    }

    @Override  // r3.j0
    public int getIndexOfPeriod(Object object0) {
        return object0 == z.DUMMY_EXTERNAL_PERIOD_UID ? 0 : -1;
    }

    @Override  // r3.j0
    public h0 getPeriod(int v, h0 h00, boolean z) {
        return h00.set(0, z.DUMMY_EXTERNAL_PERIOD_UID, 0, 0x8000000000000001L, 0L);
    }

    @Override  // r3.j0
    public int getPeriodCount() {
        return 1;
    }

    @Override  // r3.j0
    public Object getUidOfPeriod(int v) {
        return z.DUMMY_EXTERNAL_PERIOD_UID;
    }

    @Override  // r3.j0
    public i0 getWindow(int v, i0 i00, long v1) {
        return i00.set(i0.SINGLE_WINDOW_UID, this.a, null, 0x8000000000000001L, 0x8000000000000001L, false, true, false, 0L, 0x8000000000000001L, 0, 0, 0L);
    }

    @Override  // r3.j0
    public int getWindowCount() {
        return 1;
    }
}

