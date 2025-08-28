package androidx.compose.runtime.snapshots;

import U7.a;
import U7.p;
import androidx.collection.o0;
import androidx.compose.runtime.c;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final l createNonObservableSnapshot() {
        return androidx.compose.runtime.snapshots.s.c(((l)androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().get()), null, false);
    }

    public final l getCurrent() {
        return androidx.compose.runtime.snapshots.s.currentSnapshot();
    }

    public final l getCurrentThreadSnapshot() {
        return (l)androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().get();
    }

    public static void getCurrentThreadSnapshot$annotations() {
    }

    public static void getPreexistingSnapshotId$annotations() {
    }

    public final Object global(a a0) {
        l l0 = this.removeCurrent();
        Object object0 = a0.invoke();
        l.Companion.restoreCurrent(l0);
        return object0;
    }

    public final boolean isApplyObserverNotificationPending() {
        return androidx.compose.runtime.snapshots.s.access$getPendingApplyObserverCount$p().get() > 0;
    }

    public final boolean isInSnapshot() {
        return androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().get() != null;
    }

    public final l makeCurrentNonObservable(l l0) {
        if(l0 instanceof S && ((S)l0).getThreadId$runtime_release() == c.currentThreadId()) {
            ((S)l0).setReadObserver(null);
            return l0;
        }
        if(l0 instanceof T && ((T)l0).getThreadId$runtime_release() == c.currentThreadId()) {
            ((T)l0).setReadObserver(null);
            return l0;
        }
        l0 = androidx.compose.runtime.snapshots.s.c(l0, null, false);
        l0.makeCurrent();
        return l0;
    }

    public final void notifyObjectsInitialized() {
        androidx.compose.runtime.snapshots.s.currentSnapshot().notifyObjectsInitialized$runtime_release();
    }

    public final Object observe(U7.l l0, U7.l l1, a a0) {
        Object object1;
        l l5;
        Object object0;
        if(l0 == null && l1 == null) {
            return a0.invoke();
        }
        l l2 = (l)androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().get();
        if(l2 instanceof S && ((S)l2).getThreadId$runtime_release() == c.currentThreadId()) {
            U7.l l3 = ((S)l2).getReadObserver$runtime_release();
            U7.l l4 = ((S)l2).getWriteObserver$runtime_release();
            try {
                ((S)l2).setReadObserver(androidx.compose.runtime.snapshots.s.d(l0, l3));
                ((S)l2).setWriteObserver(androidx.compose.runtime.snapshots.s.access$mergedWriteObserver(l1, l4));
                object0 = a0.invoke();
            }
            catch(Throwable throwable0) {
                ((S)l2).setReadObserver(l3);
                ((S)l2).setWriteObserver(l4);
                throw throwable0;
            }
            ((S)l2).setReadObserver(l3);
            ((S)l2).setWriteObserver(l4);
            return object0;
        }
        if(l2 == null || l2 instanceof androidx.compose.runtime.snapshots.c) {
            l5 = new S((l2 instanceof androidx.compose.runtime.snapshots.c ? ((androidx.compose.runtime.snapshots.c)l2) : null), l0, l1, true, false);
        }
        else {
            if(l0 == null) {
                return a0.invoke();
            }
            l5 = l2.takeNestedSnapshot(l0);
        }
        try {
            l l6 = l5.makeCurrent();
            try {
                object1 = a0.invoke();
            }
            catch(Throwable throwable2) {
                l5.restoreCurrent(l6);
                throw throwable2;
            }
            l5.restoreCurrent(l6);
        }
        catch(Throwable throwable1) {
            l5.dispose();
            throw throwable1;
        }
        l5.dispose();
        return object1;
    }

    public static Object observe$default(k k0, U7.l l0, U7.l l1, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        if((v & 2) != 0) {
            l1 = null;
        }
        return k0.observe(l0, l1, a0);
    }

    public final int openSnapshotCount() {
        return s0.toList(androidx.compose.runtime.snapshots.s.access$getOpenSnapshots$p()).size();
    }

    public final f registerApplyObserver(p p0) {
        androidx.compose.runtime.snapshots.s.access$advanceGlobalSnapshot(androidx.compose.runtime.snapshots.s.access$getEmptyLambda$p());
        Object object0 = androidx.compose.runtime.snapshots.s.getLock();
        __monitor_enter(object0);
        try {
            androidx.compose.runtime.snapshots.s.access$setApplyObservers$p(s0.plus(androidx.compose.runtime.snapshots.s.access$getApplyObservers$p(), p0));
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return new j(p0, 0);
    }

    public final f registerGlobalWriteObserver(U7.l l0) {
        Object object0 = androidx.compose.runtime.snapshots.s.getLock();
        __monitor_enter(object0);
        try {
            androidx.compose.runtime.snapshots.s.access$setGlobalWriteObservers$p(s0.plus(androidx.compose.runtime.snapshots.s.access$getGlobalWriteObservers$p(), l0));
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        androidx.compose.runtime.snapshots.s.access$advanceGlobalSnapshot();
        return new j(l0, 1);
    }

    public final l removeCurrent() {
        l l0 = (l)androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().get();
        if(l0 != null) {
            androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().set(null);
        }
        return l0;
    }

    public final void restoreCurrent(l l0) {
        if(l0 != null) {
            androidx.compose.runtime.snapshots.s.access$getThreadSnapshot$p().set(l0);
        }
    }

    public final void restoreNonObservable(l l0, l l1, U7.l l2) {
        if(l0 == l1) {
            if(l0 instanceof S) {
                ((S)l0).setReadObserver(l2);
                return;
            }
            if(!(l0 instanceof T)) {
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + l0).toString());
            }
            ((T)l0).setReadObserver(l2);
            return;
        }
        l1.restoreCurrent(l0);
        l1.dispose();
    }

    public final void sendApplyNotifications() {
        Object object0 = androidx.compose.runtime.snapshots.s.getLock();
        __monitor_enter(object0);
        try {
            o0 o00 = ((GlobalSnapshot)androidx.compose.runtime.snapshots.s.access$getCurrentGlobalSnapshot$p().get()).getModified$runtime_release();
            boolean z = false;
            if(o00 != null && o00.isNotEmpty()) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(z) {
            androidx.compose.runtime.snapshots.s.access$advanceGlobalSnapshot();
        }
    }

    public final androidx.compose.runtime.snapshots.c takeMutableSnapshot(U7.l l0, U7.l l1) {
        l l2 = androidx.compose.runtime.snapshots.s.currentSnapshot();
        androidx.compose.runtime.snapshots.c c0 = l2 instanceof androidx.compose.runtime.snapshots.c ? ((androidx.compose.runtime.snapshots.c)l2) : null;
        if(c0 != null) {
            androidx.compose.runtime.snapshots.c c1 = c0.takeNestedMutableSnapshot(l0, l1);
            if(c1 != null) {
                return c1;
            }
        }
        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
    }

    public static androidx.compose.runtime.snapshots.c takeMutableSnapshot$default(k k0, U7.l l0, U7.l l1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        if((v & 2) != 0) {
            l1 = null;
        }
        return k0.takeMutableSnapshot(l0, l1);
    }

    public final l takeSnapshot(U7.l l0) {
        return androidx.compose.runtime.snapshots.s.currentSnapshot().takeNestedSnapshot(l0);
    }

    public static l takeSnapshot$default(k k0, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        return k0.takeSnapshot(l0);
    }

    public final Object withMutableSnapshot(a a0) {
        Object object0;
        androidx.compose.runtime.snapshots.c c0 = k.takeMutableSnapshot$default(this, null, null, 3, null);
        try {
            l l0 = c0.makeCurrent();
            try {
                object0 = a0.invoke();
            }
            catch(Throwable throwable1) {
                c0.restoreCurrent(l0);
                throw throwable1;
            }
            c0.restoreCurrent(l0);
            c0.apply().check();
        }
        catch(Throwable throwable0) {
            c0.dispose();
            throw throwable0;
        }
        c0.dispose();
        return object0;
    }

    public final Object withoutReadObservation(a a0) {
        Object object0;
        l l0 = this.getCurrentThreadSnapshot();
        U7.l l1 = l0 == null ? null : l0.getReadObserver();
        l l2 = this.makeCurrentNonObservable(l0);
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            this.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        this.restoreNonObservable(l0, l2, l1);
        return object0;
    }
}

