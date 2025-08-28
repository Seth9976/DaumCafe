package Q3;

import j4.Y;
import r3.h0;
import r3.i0;
import r3.j0;

public final class z extends t {
    public static final Object DUMMY_EXTERNAL_PERIOD_UID;
    public final Object b;
    public final Object c;

    static {
        z.DUMMY_EXTERNAL_PERIOD_UID = new Object();
    }

    public z(j0 j00, Object object0, Object object1) {
        super(j00);
        this.b = object0;
        this.c = object1;
    }

    public z cloneWithUpdatedTimeline(j0 j00) {
        return new z(j00, this.b, this.c);
    }

    public static z createWithDummyTimeline(Object object0) {
        return new z(new y(object0), i0.SINGLE_WINDOW_UID, z.DUMMY_EXTERNAL_PERIOD_UID);
    }

    public static z createWithRealTimeline(j0 j00, Object object0, Object object1) {
        return new z(j00, object0, object1);
    }

    @Override  // Q3.t
    public int getIndexOfPeriod(Object object0) {
        if(z.DUMMY_EXTERNAL_PERIOD_UID.equals(object0)) {
            object0 = this.c;
        }
        return this.a.getIndexOfPeriod(object0);
    }

    @Override  // Q3.t
    public h0 getPeriod(int v, h0 h00, boolean z) {
        this.a.getPeriod(v, h00, z);
        if(Y.areEqual(h00.uid, this.c)) {
            h00.uid = z.DUMMY_EXTERNAL_PERIOD_UID;
        }
        return h00;
    }

    public j0 getTimeline() {
        return this.a;
    }

    @Override  // Q3.t
    public Object getUidOfPeriod(int v) {
        Object object0 = this.a.getUidOfPeriod(v);
        return Y.areEqual(object0, this.c) ? z.DUMMY_EXTERNAL_PERIOD_UID : object0;
    }

    @Override  // Q3.t
    public i0 getWindow(int v, i0 i00, long v1) {
        this.a.getWindow(v, i00, v1);
        if(Y.areEqual(i00.uid, this.b)) {
            i00.uid = i0.SINGLE_WINDOW_UID;
        }
        return i00;
    }
}

