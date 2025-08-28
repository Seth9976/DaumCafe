package androidx.compose.runtime.snapshots;

import androidx.collection.o0;
import androidx.compose.animation.j0;
import kotlin.KotlinNothingValueException;

public final class e extends l {
    public static final int $stable = 8;
    public final U7.l e;
    public final l f;

    public e(int v, SnapshotIdSet snapshotIdSet0, U7.l l0, l l1) {
        super(v, snapshotIdSet0, null);
        this.e = l0;
        this.f = l1;
        l1.nestedActivated$runtime_release(this);
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void dispose() {
        if(!this.getDisposed$runtime_release()) {
            l l0 = this.f;
            if(this.getId() != l0.getId()) {
                this.closeAndReleasePinning$runtime_release();
            }
            l0.nestedDeactivated$runtime_release(this);
            super.dispose();
        }
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public o0 getModified$runtime_release() {
        return null;
    }

    public final l getParent() {
        return this.f;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public U7.l getReadObserver() {
        return this.getReadObserver$runtime_release();
    }

    public U7.l getReadObserver$runtime_release() {
        return this.e;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public boolean getReadOnly() {
        return true;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public l getRoot() {
        return this.f.getRoot();
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public U7.l getWriteObserver$runtime_release() {
        return null;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public boolean hasPendingChanges() {
        return false;
    }

    public Void nestedActivated$runtime_release(l l0) {
        throw j0.v();
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void nestedActivated$runtime_release(l l0) {
        this.nestedActivated$runtime_release(l0);
    }

    public Void nestedDeactivated$runtime_release(l l0) {
        throw j0.v();
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void nestedDeactivated$runtime_release(l l0) {
        this.nestedDeactivated$runtime_release(l0);
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void notifyObjectsInitialized$runtime_release() {
    }

    public Void recordModified$runtime_release(M m0) {
        s.access$reportReadonlySnapshotWrite();
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void recordModified$runtime_release(M m0) {
        this.recordModified$runtime_release(m0);
    }

    public e takeNestedSnapshot(U7.l l0) {
        return new e(this.getId(), this.getInvalid$runtime_release(), s.d(l0, this.getReadObserver$runtime_release()), this.f);
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public l takeNestedSnapshot(U7.l l0) {
        return this.takeNestedSnapshot(l0);
    }
}

