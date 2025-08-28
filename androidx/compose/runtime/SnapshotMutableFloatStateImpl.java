package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.O;
import androidx.compose.runtime.snapshots.l;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.snapshots.x;
import kotlin.L;
import kotlin.jvm.internal.A;

public class SnapshotMutableFloatStateImpl extends N implements x, z0 {
    public static final int $stable;
    public I1 c;

    public SnapshotMutableFloatStateImpl(float f) {
        super();
        I1 i10 = new I1(f);
        if(l.Companion.isInSnapshot()) {
            I1 i11 = new I1(f);
            i11.setSnapshotId$runtime_release(1);
            i10.setNext$runtime_release(i11);
        }
        this.c = i10;
    }

    public Float component1() {
        return this.getFloatValue();
    }

    @Override  // androidx.compose.runtime.z0, androidx.compose.runtime.snapshots.x
    public Object component1() {
        return this.component1();
    }

    @Override  // androidx.compose.runtime.z0, androidx.compose.runtime.snapshots.x
    public U7.l component2() {
        return new U7.l() {
            {
                SnapshotMutableFloatStateImpl.this = snapshotMutableFloatStateImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
                SnapshotMutableFloatStateImpl.this.setFloatValue(f);
            }
        };
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O getFirstStateRecord() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.z0
    public float getFloatValue() {
        return ((I1)s.readable(this.c, this)).getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public M1 getPolicy() {
        return N1.structuralEqualityPolicy();
    }

    @Override  // androidx.compose.runtime.z0
    public Float getValue() {
        return z0.super.getValue();
    }

    @Override  // androidx.compose.runtime.z0, androidx.compose.runtime.snapshots.x
    public Object getValue() {
        return z0.super.getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O mergeRecords(O o0, O o1, O o2) {
        A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        A.checkNotNull(o2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        return ((I1)o1).getValue() == ((I1)o2).getValue() ? o1 : null;
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public void prependStateRecord(O o0) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.c = (I1)o0;
    }

    @Override  // androidx.compose.runtime.z0
    public void setFloatValue(float f) {
        l l0;
        I1 i10 = (I1)s.current(this.c);
        if(i10.getValue() != f) {
            I1 i11 = this.c;
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                l0 = l.Companion.getCurrent();
                ((I1)s.overwritableRecord(i11, this, l0, i10)).setValue(f);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            s.notifyWrite(l0, this);
        }
    }

    @Override  // androidx.compose.runtime.z0
    public void setValue(float f) {
        z0.super.setValue(f);
    }

    @Override  // androidx.compose.runtime.z0, androidx.compose.runtime.snapshots.x
    public void setValue(Object object0) {
        z0.super.setValue(object0);
    }

    @Override
    public String toString() {
        return "MutableFloatState(value=" + ((I1)s.current(this.c)).getValue() + ")@" + this.hashCode();
    }
}

