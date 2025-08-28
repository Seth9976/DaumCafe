package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.O;
import androidx.compose.runtime.snapshots.l;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.snapshots.x;
import kotlin.L;
import kotlin.jvm.internal.A;

public class SnapshotMutableLongStateImpl extends N implements B0, x {
    public static final int $stable;
    public K1 c;

    public SnapshotMutableLongStateImpl(long v) {
        super();
        K1 k10 = new K1(v);
        if(l.Companion.isInSnapshot()) {
            K1 k11 = new K1(v);
            k11.setSnapshotId$runtime_release(1);
            k10.setNext$runtime_release(k11);
        }
        this.c = k10;
    }

    public Long component1() {
        return this.getLongValue();
    }

    @Override  // androidx.compose.runtime.B0, androidx.compose.runtime.snapshots.x
    public Object component1() {
        return this.component1();
    }

    @Override  // androidx.compose.runtime.B0, androidx.compose.runtime.snapshots.x
    public U7.l component2() {
        return new U7.l() {
            {
                SnapshotMutableLongStateImpl.this = snapshotMutableLongStateImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return L.INSTANCE;
            }

            public final void invoke(long v) {
                SnapshotMutableLongStateImpl.this.setLongValue(v);
            }
        };
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O getFirstStateRecord() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.B0
    public long getLongValue() {
        return ((K1)s.readable(this.c, this)).getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public M1 getPolicy() {
        return N1.structuralEqualityPolicy();
    }

    @Override  // androidx.compose.runtime.B0
    public Long getValue() {
        return B0.super.getValue();
    }

    @Override  // androidx.compose.runtime.B0, androidx.compose.runtime.snapshots.x
    public Object getValue() {
        return B0.super.getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O mergeRecords(O o0, O o1, O o2) {
        A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        A.checkNotNull(o2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        return ((K1)o1).getValue() == ((K1)o2).getValue() ? o1 : null;
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public void prependStateRecord(O o0) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.c = (K1)o0;
    }

    @Override  // androidx.compose.runtime.B0
    public void setLongValue(long v) {
        l l0;
        K1 k10 = (K1)s.current(this.c);
        if(k10.getValue() != v) {
            K1 k11 = this.c;
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                l0 = l.Companion.getCurrent();
                ((K1)s.overwritableRecord(k11, this, l0, k10)).setValue(v);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            s.notifyWrite(l0, this);
        }
    }

    @Override  // androidx.compose.runtime.B0
    public void setValue(long v) {
        B0.super.setValue(v);
    }

    @Override  // androidx.compose.runtime.B0, androidx.compose.runtime.snapshots.x
    public void setValue(Object object0) {
        B0.super.setValue(object0);
    }

    @Override
    public String toString() {
        return "MutableLongState(value=" + ((K1)s.current(this.c)).getValue() + ")@" + this.hashCode();
    }
}

