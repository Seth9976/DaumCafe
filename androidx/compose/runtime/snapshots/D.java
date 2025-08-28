package androidx.compose.runtime.snapshots;

import U7.l;
import androidx.collection.o0;
import java.util.Map;
import kotlin.jvm.internal.A;

public final class d extends c {
    public static final int $stable = 8;
    public final c o;
    public boolean p;

    public d(int v, SnapshotIdSet snapshotIdSet0, l l0, l l1, c c0) {
        super(v, snapshotIdSet0, l0, l1);
        this.o = c0;
        c0.nestedActivated$runtime_release(this);
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public o apply() {
        o o0;
        Map map0;
        if(!this.o.getApplied$runtime_release() && !this.o.getDisposed$runtime_release()) {
            o0 o00 = this.getModified$runtime_release();
            int v = this.getId();
            if(o00 == null) {
                map0 = null;
            }
            else {
                SnapshotIdSet snapshotIdSet0 = this.o.getInvalid$runtime_release();
                map0 = s.access$optimisticMerges(this.o, this, snapshotIdSet0);
            }
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                s.access$validateOpen(this);
                if(o00 == null || o00.getSize() == 0) {
                    this.closeAndReleasePinning$runtime_release();
                    goto label_22;
                }
                o0 = this.innerApplyLocked$runtime_release(this.o.getId(), map0, this.o.getInvalid$runtime_release());
                if(A.areEqual(o0, n.INSTANCE)) {
                    o0 o01 = this.o.getModified$runtime_release();
                    if(o01 == null) {
                        this.o.setModified(o00);
                        this.setModified(null);
                    }
                    else {
                        o01.addAll(o00);
                    }
                label_22:
                    if(this.o.getId() < v) {
                        this.o.advance$runtime_release();
                    }
                    SnapshotIdSet snapshotIdSet1 = this.o.getInvalid$runtime_release().clear(v).andNot(this.getPreviousIds$runtime_release());
                    this.o.setInvalid$runtime_release(snapshotIdSet1);
                    this.o.recordPrevious$runtime_release(v);
                    int v1 = this.takeoverPinnedSnapshot$runtime_release();
                    this.o.recordPreviousPinnedSnapshot$runtime_release(v1);
                    this.o.recordPreviousList$runtime_release(this.getPreviousIds$runtime_release());
                    this.o.recordPreviousPinnedSnapshots$runtime_release(this.getPreviousPinnedSnapshots$runtime_release());
                    goto label_35;
                }
                goto label_41;
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(object0);
            throw throwable0;
        label_35:
            __monitor_exit(object0);
            this.setApplied$runtime_release(true);
            if(!this.p) {
                this.p = true;
                this.o.nestedDeactivated$runtime_release(this);
            }
            return n.INSTANCE;
        label_41:
            __monitor_exit(object0);
            return o0;
        }
        return new m(this);
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public void dispose() {
        if(!this.getDisposed$runtime_release()) {
            super.dispose();
            if(!this.p) {
                this.p = true;
                this.o.nestedDeactivated$runtime_release(this);
            }
        }
    }

    public final c getParent() {
        return this.o;
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public androidx.compose.runtime.snapshots.l getRoot() {
        return this.o.getRoot();
    }
}

