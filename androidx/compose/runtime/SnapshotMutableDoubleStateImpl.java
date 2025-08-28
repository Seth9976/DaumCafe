package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.O;
import androidx.compose.runtime.snapshots.l;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.snapshots.x;
import kotlin.L;
import kotlin.jvm.internal.A;

public class SnapshotMutableDoubleStateImpl extends N implements x, y0 {
    public static final int $stable;
    public H1 c;

    public SnapshotMutableDoubleStateImpl(double f) {
        super();
        H1 h10 = new H1(f);
        if(l.Companion.isInSnapshot()) {
            H1 h11 = new H1(f);
            h11.setSnapshotId$runtime_release(1);
            h10.setNext$runtime_release(h11);
        }
        this.c = h10;
    }

    public Double component1() {
        return this.getDoubleValue();
    }

    @Override  // androidx.compose.runtime.y0, androidx.compose.runtime.snapshots.x
    public Object component1() {
        return this.component1();
    }

    @Override  // androidx.compose.runtime.y0, androidx.compose.runtime.snapshots.x
    public U7.l component2() {
        return new U7.l() {
            {
                SnapshotMutableDoubleStateImpl.this = snapshotMutableDoubleStateImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).doubleValue());
                return L.INSTANCE;
            }

            public final void invoke(double f) {
                SnapshotMutableDoubleStateImpl.this.setDoubleValue(f);
            }
        };
    }

    @Override  // androidx.compose.runtime.y0
    public double getDoubleValue() {
        return ((H1)s.readable(this.c, this)).getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O getFirstStateRecord() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public M1 getPolicy() {
        return N1.structuralEqualityPolicy();
    }

    @Override  // androidx.compose.runtime.y0
    public Double getValue() {
        return y0.super.getValue();
    }

    @Override  // androidx.compose.runtime.y0, androidx.compose.runtime.snapshots.x
    public Object getValue() {
        return y0.super.getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O mergeRecords(O o0, O o1, O o2) {
        A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        A.checkNotNull(o2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        return ((H1)o1).getValue() == ((H1)o2).getValue() ? o1 : null;
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public void prependStateRecord(O o0) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        this.c = (H1)o0;
    }

    @Override  // androidx.compose.runtime.y0
    public void setDoubleValue(double f) {
        l l0;
        H1 h10 = (H1)s.current(this.c);
        if(h10.getValue() != f) {
            H1 h11 = this.c;
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                l0 = l.Companion.getCurrent();
                ((H1)s.overwritableRecord(h11, this, l0, h10)).setValue(f);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            s.notifyWrite(l0, this);
        }
    }

    @Override  // androidx.compose.runtime.y0
    public void setValue(double f) {
        y0.super.setValue(f);
    }

    @Override  // androidx.compose.runtime.y0, androidx.compose.runtime.snapshots.x
    public void setValue(Object object0) {
        y0.super.setValue(object0);
    }

    @Override
    public String toString() {
        return "MutableDoubleState(value=" + ((H1)s.current(this.c)).getValue() + ")@" + this.hashCode();
    }
}

