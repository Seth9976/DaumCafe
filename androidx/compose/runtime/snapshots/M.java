package androidx.compose.runtime.snapshots;

public final class m extends o {
    public static final int $stable = 8;
    public final l a;

    public m(l l0) {
        super(null);
        this.a = l0;
    }

    @Override  // androidx.compose.runtime.snapshots.o
    public void check() {
        this.a.dispose();
        throw new SnapshotApplyConflictException(this.a);
    }

    public final l getSnapshot() {
        return this.a;
    }

    @Override  // androidx.compose.runtime.snapshots.o
    public boolean getSucceeded() {
        return false;
    }
}

