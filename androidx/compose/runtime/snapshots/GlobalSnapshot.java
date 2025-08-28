package androidx.compose.runtime.snapshots;

import U7.l;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;

public final class GlobalSnapshot extends c {
    public static final int $stable;

    public GlobalSnapshot(int v, SnapshotIdSet snapshotIdSet0) {
        l l0;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            List list0 = s.access$getGlobalWriteObservers$p();
            l0 = (l)s0.singleOrNull(list0);
            if(l0 == null) {
                l0 = new l() {
                    final List $it;

                    {
                        this.$it = list0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(object0);
                        return L.INSTANCE;
                    }

                    public final void invoke(Object object0) {
                        List list0 = this.$it;
                        int v = list0.size();
                        for(int v1 = 0; v1 < v; ++v1) {
                            ((l)list0.get(v1)).invoke(object0);
                        }
                    }
                };
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        super(v, snapshotIdSet0, null, l0);
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public o apply() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public void dispose() {
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            this.releasePinnedSnapshotLocked$runtime_release();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public Void nestedActivated$runtime_release(androidx.compose.runtime.snapshots.l l0) {
        throw j0.v();
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public void nestedActivated$runtime_release(androidx.compose.runtime.snapshots.l l0) {
        this.nestedActivated$runtime_release(l0);
    }

    public Void nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.l l0) {
        throw j0.v();
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public void nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.l l0) {
        this.nestedDeactivated$runtime_release(l0);
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public void notifyObjectsInitialized$runtime_release() {
        s.access$advanceGlobalSnapshot();
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public c takeNestedMutableSnapshot(l l0, l l1) {
        return (c)s.access$takeNewSnapshot(new l(l1) {
            final l $readObserver;
            final l $writeObserver;

            {
                this.$readObserver = l0;
                this.$writeObserver = l1;
                super(1);
            }

            public final c invoke(SnapshotIdSet snapshotIdSet0) {
                int v;
                Object object0 = s.getLock();
                __monitor_enter(object0);
                try {
                    v = s.access$getNextSnapshotId$p();
                    s.access$setNextSnapshotId$p(v + 1);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
                return new c(v, snapshotIdSet0, this.$readObserver, this.$writeObserver);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SnapshotIdSet)object0));
            }
        });
    }

    @Override  // androidx.compose.runtime.snapshots.c
    public androidx.compose.runtime.snapshots.l takeNestedSnapshot(l l0) {
        return s.access$takeNewSnapshot(new l() {
            final l $readObserver;

            {
                this.$readObserver = l0;
                super(1);
            }

            public final i invoke(SnapshotIdSet snapshotIdSet0) {
                int v;
                Object object0 = s.getLock();
                __monitor_enter(object0);
                try {
                    v = s.access$getNextSnapshotId$p();
                    s.access$setNextSnapshotId$p(v + 1);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
                return new i(v, snapshotIdSet0, this.$readObserver);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SnapshotIdSet)object0));
            }
        });
    }
}

