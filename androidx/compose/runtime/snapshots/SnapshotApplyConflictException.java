package androidx.compose.runtime.snapshots;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001A\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotApplyConflictException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Landroidx/compose/runtime/snapshots/l;", "snapshot", "<init>", "(Landroidx/compose/runtime/snapshots/l;)V", "Landroidx/compose/runtime/snapshots/l;", "getSnapshot", "()Landroidx/compose/runtime/snapshots/l;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SnapshotApplyConflictException extends Exception {
    public static final int $stable = 8;
    private final l snapshot;

    public SnapshotApplyConflictException(l l0) {
        this.snapshot = l0;
    }

    public final l getSnapshot() {
        return this.snapshot;
    }
}

