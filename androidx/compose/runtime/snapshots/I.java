package androidx.compose.runtime.snapshots;

import androidx.collection.o0;
import androidx.compose.animation.j0;
import kotlin.KotlinNothingValueException;

public final class i extends l {
    public static final int $stable = 8;
    public final U7.l e;
    public int f;

    public i(int v, SnapshotIdSet snapshotIdSet0, U7.l l0) {
        super(v, snapshotIdSet0, null);
        this.e = l0;
        this.f = 1;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void dispose() {
        if(!this.getDisposed$runtime_release()) {
            this.nestedDeactivated$runtime_release(this);
            super.dispose();
        }
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public o0 getModified$runtime_release() {
        return null;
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
        return this;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public U7.l getWriteObserver$runtime_release() {
        return null;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public boolean hasPendingChanges() {
        return false;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void nestedActivated$runtime_release(l l0) {
        ++this.f;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void nestedDeactivated$runtime_release(l l0) {
        int v = this.f - 1;
        this.f = v;
        if(v == 0) {
            this.closeAndReleasePinning$runtime_release();
        }
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void notifyObjectsInitialized$runtime_release() {
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void recordModified$runtime_release(M m0) {
        s.access$reportReadonlySnapshotWrite();
        throw new KotlinNothingValueException();
    }

    public void setModified(o0 o00) {
        throw j0.v();
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public l takeNestedSnapshot(U7.l l0) {
        s.access$validateOpen(this);
        return new e(this.getId(), this.getInvalid$runtime_release(), s.d(l0, this.getReadObserver$runtime_release()), this);
    }
}

