package androidx.compose.runtime.snapshots;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/snapshots/l;", "T", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "invoke", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnapshotKt.takeNewSnapshot.1 extends Lambda implements l {
    final l $block;

    public SnapshotKt.takeNewSnapshot.1(l l0) {
        this.$block = l0;
        super(1);
    }

    public final androidx.compose.runtime.snapshots.l invoke(SnapshotIdSet snapshotIdSet0) {
        androidx.compose.runtime.snapshots.l l0 = (androidx.compose.runtime.snapshots.l)this.$block.invoke(snapshotIdSet0);
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(l0.getId()));
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return l0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((SnapshotIdSet)object0));
    }
}

