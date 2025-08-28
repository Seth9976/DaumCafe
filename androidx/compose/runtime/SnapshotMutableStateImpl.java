package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.O;
import androidx.compose.runtime.snapshots.l;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.snapshots.x;
import kotlin.L;
import kotlin.jvm.internal.A;

public class SnapshotMutableStateImpl extends N implements x {
    public static final int $stable;
    public final M1 c;
    public L1 d;

    public SnapshotMutableStateImpl(Object object0, M1 m10) {
        super();
        this.c = m10;
        L1 l10 = new L1(object0);
        if(l.Companion.isInSnapshot()) {
            L1 l11 = new L1(object0);
            l11.setSnapshotId$runtime_release(1);
            l10.setNext$runtime_release(l11);
        }
        this.d = l10;
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public Object component1() {
        return this.getValue();
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public U7.l component2() {
        return new U7.l() {
            {
                SnapshotMutableStateImpl.this = snapshotMutableStateImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                SnapshotMutableStateImpl.this.setValue(object0);
            }
        };
    }

    public final Object getDebuggerDisplayValue() {
        return ((L1)s.current(this.d)).getValue();
    }

    public static void getDebuggerDisplayValue$annotations() {
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O getFirstStateRecord() {
        return this.d;
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public M1 getPolicy() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public Object getValue() {
        return ((L1)s.readable(this.d, this)).getValue();
    }

    public static void getValue$annotations() {
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public O mergeRecords(O o0, O o1, O o2) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        A.checkNotNull(o2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        if(!this.getPolicy().equivalent(((L1)o1).getValue(), ((L1)o2).getValue())) {
            Object object0 = this.getPolicy().merge(((L1)o0).getValue(), ((L1)o1).getValue(), ((L1)o2).getValue());
            if(object0 != null) {
                o1 = ((L1)o2).create();
                A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.mergeRecords$lambda$4>");
                ((L1)o1).setValue(object0);
                return o1;
            }
            return null;
        }
        return o1;
    }

    @Override  // androidx.compose.runtime.snapshots.N
    public void prependStateRecord(O o0) {
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.d = (L1)o0;
    }

    @Override  // androidx.compose.runtime.snapshots.x
    public void setValue(Object object0) {
        l l0;
        L1 l10 = (L1)s.current(this.d);
        if(!this.getPolicy().equivalent(l10.getValue(), object0)) {
            L1 l11 = this.d;
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                l0 = l.Companion.getCurrent();
                ((L1)s.overwritableRecord(l11, this, l0, l10)).setValue(object0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            s.notifyWrite(l0, this);
        }
    }

    @Override
    public String toString() {
        return "MutableState(value=" + ((L1)s.current(this.d)).getValue() + ")@" + this.hashCode();
    }
}

