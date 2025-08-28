package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.O;
import androidx.compose.runtime.snapshots.l;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.snapshots.x;
import kotlin.L;
import kotlin.jvm.internal.A;

public class SnapshotMutableIntStateImpl extends N implements A0, x {
    public static final int $stable;
    public J1 c;

    public SnapshotMutableIntStateImpl(int v) {
        super();
        J1 j10 = new J1(v);
        if(l.Companion.isInSnapshot()) {
            J1 j11 = new J1(v);
            j11.setSnapshotId$runtime_release(1);
            j10.setNext$runtime_release(j11);
        }
        this.c = j10;
    }

    public Integer component1() {
        return this.getIntValue();
    }

    @Override  // androidx.compose.runtime.A0, androidx.compose.runtime.snapshots.x
    public Object component1() {
        return this.component1();
    }

    @Override  // androidx.compose.runtime.A0, androidx.compose.runtime.snapshots.x
    public U7.l component2() {
        return new U7.l() {
            {
                SnapshotMutableIntStateImpl.this = snapshotMutableIntStateImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                SnapshotMutableIntStateImpl.this.setIntValue(v);
            }
        };
    }

    public final int getDebuggerDisplayValue() {
        return ((J1)s.current(this.c)).getValue();
    }

    public static void getDebuggerDisplayValue$annotations() {
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O getFirstStateRecord() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.A0
    public int getIntValue() {
        return ((J1)s.readable(this.c, this)).getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public M1 getPolicy() {
        return N1.structuralEqualityPolicy();
    }

    @Override  // androidx.compose.runtime.A0
    public Integer getValue() {
        return A0.super.getValue();
    }

    @Override  // androidx.compose.runtime.A0, androidx.compose.runtime.snapshots.x
    public Object getValue() {
        return A0.super.getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O mergeRecords(O o0, O o1, O o2) {
        A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        A.checkNotNull(o2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        return ((J1)o1).getValue() == ((J1)o2).getValue() ? o1 : null;
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public void prependStateRecord(O o0) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.c = (J1)o0;
    }

    @Override  // androidx.compose.runtime.A0
    public void setIntValue(int v) {
        l l0;
        J1 j10 = (J1)s.current(this.c);
        if(j10.getValue() != v) {
            J1 j11 = this.c;
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                l0 = l.Companion.getCurrent();
                ((J1)s.overwritableRecord(j11, this, l0, j10)).setValue(v);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            s.notifyWrite(l0, this);
        }
    }

    @Override  // androidx.compose.runtime.A0
    public void setValue(int v) {
        A0.super.setValue(v);
    }

    @Override  // androidx.compose.runtime.A0, androidx.compose.runtime.snapshots.x
    public void setValue(Object object0) {
        A0.super.setValue(object0);
    }

    @Override
    public String toString() {
        return "MutableIntState(value=" + ((J1)s.current(this.c)).getValue() + ")@" + this.hashCode();
    }
}

