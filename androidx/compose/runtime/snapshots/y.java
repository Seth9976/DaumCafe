package androidx.compose.runtime.snapshots;

import H.j;
import kotlin.jvm.internal.A;

public final class y extends O {
    public static final int $stable = 8;
    public j c;
    public int d;
    public int e;

    public y(j j0) {
        super();
        this.c = j0;
    }

    @Override  // androidx.compose.runtime.snapshots.O
    public void assign(O o0) {
        Object object0 = z.access$getSync$p();
        __monitor_enter(object0);
        try {
            A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.c = ((y)o0).c;
            this.d = ((y)o0).d;
            this.e = ((y)o0).e;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.snapshots.O
    public O create() {
        return new y(this.c);
    }

    public final j getList$runtime_release() {
        return this.c;
    }

    public final int getModification$runtime_release() {
        return this.d;
    }

    public final int getStructuralChange$runtime_release() {
        return this.e;
    }

    public final void setList$runtime_release(j j0) {
        this.c = j0;
    }

    public final void setModification$runtime_release(int v) {
        this.d = v;
    }

    public final void setStructuralChange$runtime_release(int v) {
        this.e = v;
    }
}

