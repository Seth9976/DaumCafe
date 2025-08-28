package androidx.compose.runtime.snapshots;

import U7.a;
import U7.l;
import androidx.collection.o0;
import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.T1;
import androidx.compose.runtime.collection.g;
import androidx.compose.runtime.g2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public abstract class s {
    public static final l a;
    public static final T1 b;
    public static final Object c;
    public static SnapshotIdSet d;
    public static int e;
    public static final p f;
    public static final F g;
    public static List h;
    public static List i;
    public static final AtomicReference j;
    public static final androidx.compose.runtime.snapshots.l k;
    public static final AtomicInt l;

    static {
        s.a = SnapshotKt.emptyLambda.1.INSTANCE;
        s.b = new T1();
        s.c = new Object();
        s.d = SnapshotIdSet.Companion.getEMPTY();
        s.e = 2;
        s.f = new p();
        s.g = new F();
        s.h = h0.emptyList();
        s.i = h0.emptyList();
        int v = s.e;
        s.e = v + 1;
        GlobalSnapshot globalSnapshot0 = new GlobalSnapshot(v, SnapshotIdSet.Companion.getEMPTY());
        s.d = s.d.set(globalSnapshot0.getId());
        AtomicReference atomicReference0 = new AtomicReference(globalSnapshot0);
        s.j = atomicReference0;
        s.k = (androidx.compose.runtime.snapshots.l)atomicReference0.get();
        s.l = new AtomicInt(0);
    }

    public static final Object a(l l0) {
        Object object2;
        o0 o00;
        Object object1;
        A.checkNotNull(s.k, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        GlobalSnapshot globalSnapshot0 = (GlobalSnapshot)s.k;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            object1 = s.j.get();
            o00 = ((GlobalSnapshot)object1).getModified$runtime_release();
            if(o00 != null) {
                s.l.add(1);
            }
            object2 = s.h(((androidx.compose.runtime.snapshots.l)object1), l0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(o00 != null) {
            try {
                List list0 = s.h;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((U7.p)list0.get(v1)).invoke(g.wrapIntoSet(o00), object1);
                }
            }
            catch(Throwable throwable1) {
                s.l.add(-1);
                throw throwable1;
            }
            s.l.add(-1);
        }
        Object object3 = s.getLock();
        __monitor_enter(object3);
        try {
            s.b();
            if(o00 != null) {
                Object[] arr_object = o00.elements;
                long[] arr_v = o00.metadata;
                int v2 = arr_v.length - 2;
                if(v2 >= 0) {
                    int v3 = 0;
                    while(true) {
                        long v4 = arr_v[v3];
                        if((~v4 << 7 & v4 & 0x8080808080808080L) == 0x8080808080808080L) {
                            goto label_48;
                        }
                        int v5 = 8 - (~(v3 - v2) >>> 0x1F);
                        for(int v6 = 0; v6 < v5; ++v6) {
                            if((0xFFL & v4) < 0x80L) {
                                M m0 = (M)arr_object[(v3 << 3) + v6];
                                if(s.e(m0)) {
                                    s.g.add(m0);
                                }
                            }
                            v4 >>= 8;
                        }
                        if(v5 == 8) {
                        label_48:
                            if(v3 != v2) {
                                ++v3;
                                continue;
                            }
                        }
                        break;
                    }
                }
            }
        }
        catch(Throwable throwable2) {
            __monitor_exit(object3);
            throw throwable2;
        }
        __monitor_exit(object3);
        return object2;
    }

    public static final Object access$advanceGlobalSnapshot(l l0) {
        return s.a(l0);
    }

    public static final void access$advanceGlobalSnapshot() {
        s.a(SnapshotKt.advanceGlobalSnapshot.3.INSTANCE);
    }

    public static final void access$checkAndOverwriteUnusedRecordsLocked() {
        s.b();
    }

    public static final androidx.compose.runtime.snapshots.l access$createTransparentSnapshotWithNoParentReadObserver(androidx.compose.runtime.snapshots.l l0, l l1, boolean z) {
        return s.c(l0, l1, z);
    }

    public static final List access$getApplyObservers$p() {
        return s.h;
    }

    public static final AtomicReference access$getCurrentGlobalSnapshot$p() {
        return s.j;
    }

    public static final l access$getEmptyLambda$p() {
        return s.a;
    }

    public static final List access$getGlobalWriteObservers$p() {
        return s.i;
    }

    public static final int access$getNextSnapshotId$p() {
        return s.e;
    }

    public static final SnapshotIdSet access$getOpenSnapshots$p() {
        return s.d;
    }

    public static final AtomicInt access$getPendingApplyObserverCount$p() {
        return s.l;
    }

    public static final T1 access$getThreadSnapshot$p() {
        return s.b;
    }

    public static final l access$mergedReadObserver(l l0, l l1, boolean z) {
        if(!z) {
            l1 = null;
        }
        if(l0 != null && l1 != null && l0 != l1) {
            return new SnapshotKt.mergedReadObserver.1(l0, l1);
        }
        return l0 == null ? l1 : l0;
    }

    public static final l access$mergedWriteObserver(l l0, l l1) {
        if(l0 != null && l1 != null && l0 != l1) {
            return new SnapshotKt.mergedWriteObserver.1(l0, l1);
        }
        return l0 == null ? l1 : l0;
    }

    public static final Map access$optimisticMerges(c c0, c c1, SnapshotIdSet snapshotIdSet0) {
        int v7;
        long[] arr_v2;
        int v6;
        long[] arr_v1;
        o0 o00 = c1.getModified$runtime_release();
        int v = c0.getId();
        if(o00 != null) {
            SnapshotIdSet snapshotIdSet1 = c1.getInvalid$runtime_release().set(c1.getId()).or(c1.getPreviousIds$runtime_release());
            Object[] arr_object = o00.elements;
            long[] arr_v = o00.metadata;
            int v1 = arr_v.length - 2;
            if(v1 >= 0) {
                int v2 = 0;
                Map map0 = null;
                while(true) {
                    long v3 = arr_v[v2];
                    if((~v3 << 7 & v3 & 0x8080808080808080L) == 0x8080808080808080L) {
                        arr_v2 = arr_v;
                        v7 = v;
                    }
                    else {
                        int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                        int v5 = 0;
                        while(v5 < v4) {
                            if((0xFFL & v3) < 0x80L) {
                                M m0 = (M)arr_object[(v2 << 3) + v5];
                                O o0 = m0.getFirstStateRecord();
                                O o1 = s.g(o0, v, snapshotIdSet0);
                                if(o1 != null) {
                                    O o2 = s.g(o0, v, snapshotIdSet1);
                                    if(o2 != null && !A.areEqual(o1, o2)) {
                                        arr_v1 = arr_v;
                                        v6 = v;
                                        O o3 = s.g(o0, c1.getId(), c1.getInvalid$runtime_release());
                                        if(o3 != null) {
                                            O o4 = m0.mergeRecords(o2, o1, o3);
                                            if(o4 == null) {
                                                return null;
                                            }
                                            if(map0 == null) {
                                                map0 = new HashMap();
                                            }
                                            map0.put(o1, o4);
                                            goto label_39;
                                        }
                                        s.f();
                                        throw null;
                                    }
                                }
                            }
                            arr_v1 = arr_v;
                            v6 = v;
                        label_39:
                            v3 >>= 8;
                            ++v5;
                            arr_v = arr_v1;
                            v = v6;
                        }
                        arr_v2 = arr_v;
                        v7 = v;
                        if(v4 != 8) {
                            break;
                        }
                    }
                    if(v2 == v1) {
                        break;
                    }
                    ++v2;
                    arr_v = arr_v2;
                    v = v7;
                }
                return map0;
            }
            return null;
        }
        return null;
    }

    public static final void access$processForUnusedRecordsLocked(M m0) {
        if(s.e(m0)) {
            s.g.add(m0);
        }
    }

    public static final Void access$readError() {
        s.f();
        throw null;
    }

    public static final O access$readable(O o0, int v, SnapshotIdSet snapshotIdSet0) {
        return s.g(o0, v, snapshotIdSet0);
    }

    public static final Void access$reportReadonlySnapshotWrite() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public static final void access$setApplyObservers$p(List list0) {
        s.h = list0;
    }

    public static final void access$setGlobalWriteObservers$p(List list0) {
        s.i = list0;
    }

    public static final void access$setNextSnapshotId$p(int v) {
        s.e = v;
    }

    public static final void access$setOpenSnapshots$p(SnapshotIdSet snapshotIdSet0) {
        s.d = snapshotIdSet0;
    }

    public static final Object access$takeNewGlobalSnapshot(androidx.compose.runtime.snapshots.l l0, l l1) {
        return s.h(l0, l1);
    }

    public static final androidx.compose.runtime.snapshots.l access$takeNewSnapshot(l l0) {
        return (androidx.compose.runtime.snapshots.l)s.a(new SnapshotKt.takeNewSnapshot.1(l0));
    }

    public static final void access$validateOpen(androidx.compose.runtime.snapshots.l l0) {
        int v;
        if(!s.d.get(l0.getId())) {
            StringBuilder stringBuilder0 = new StringBuilder("Snapshot is not open: id=");
            stringBuilder0.append(l0.getId());
            stringBuilder0.append(", disposed=");
            stringBuilder0.append(l0.getDisposed$runtime_release());
            stringBuilder0.append(", applied=");
            c c0 = l0 instanceof c ? ((c)l0) : null;
            Boolean boolean0 = c0 == null ? "read-only" : Boolean.valueOf(c0.getApplied$runtime_release());
            stringBuilder0.append(boolean0);
            stringBuilder0.append(", lowestPin=");
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                v = s.f.lowestOrDefault(-1);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            stringBuilder0.append(v);
            throw new IllegalStateException(stringBuilder0.toString().toString());
        }
    }

    public static final SnapshotIdSet addRange(SnapshotIdSet snapshotIdSet0, int v, int v1) {
        while(v < v1) {
            snapshotIdSet0 = snapshotIdSet0.set(v);
            ++v;
        }
        return snapshotIdSet0;
    }

    public static final void b() {
        F f0 = s.g;
        int v = f0.getSize$runtime_release();
        int v2 = 0;
        for(int v1 = 0; true; ++v1) {
            Object object0 = null;
            if(v1 >= v) {
                break;
            }
            g2 g20 = f0.getValues$runtime_release()[v1];
            if(g20 != null) {
                object0 = g20.get();
            }
            if(object0 != null && s.e(((M)object0))) {
                if(v2 != v1) {
                    f0.getValues$runtime_release()[v2] = g20;
                    f0.getHashes$runtime_release()[v2] = f0.getHashes$runtime_release()[v1];
                }
                ++v2;
            }
        }
        for(int v3 = v2; v3 < v; ++v3) {
            f0.getValues$runtime_release()[v3] = null;
            f0.getHashes$runtime_release()[v3] = 0;
        }
        if(v2 != v) {
            f0.setSize$runtime_release(v2);
        }
    }

    public static final androidx.compose.runtime.snapshots.l c(androidx.compose.runtime.snapshots.l l0, l l1, boolean z) {
        if(!(l0 instanceof c) && l0 != null) {
            return new T(l0, l1, false, z);
        }
        return l0 instanceof c ? new S(((c)l0), l1, null, false, z) : new S(null, l1, null, false, z);
    }

    public static final O current(O o0) {
        O o2;
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrent();
        O o1 = s.g(o0, l0.getId(), l0.getInvalid$runtime_release());
        if(o1 == null) {
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                androidx.compose.runtime.snapshots.l l1 = k0.getCurrent();
                o2 = s.g(o0, l1.getId(), l1.getInvalid$runtime_release());
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            if(o2 != null) {
                return o2;
            }
            s.f();
            throw null;
        }
        return o1;
    }

    public static final O current(O o0, androidx.compose.runtime.snapshots.l l0) {
        O o1 = s.g(o0, l0.getId(), l0.getInvalid$runtime_release());
        if(o1 != null) {
            return o1;
        }
        s.f();
        throw null;
    }

    public static final androidx.compose.runtime.snapshots.l currentSnapshot() {
        androidx.compose.runtime.snapshots.l l0 = (androidx.compose.runtime.snapshots.l)s.b.get();
        return l0 == null ? ((androidx.compose.runtime.snapshots.l)s.j.get()) : l0;
    }

    public static l d(l l0, l l1) {
        if(l0 != null && l1 != null && l0 != l1) {
            return new SnapshotKt.mergedReadObserver.1(l0, l1);
        }
        return l0 == null ? l1 : l0;
    }

    public static final boolean e(M m0) {
        O o3;
        O o0 = m0.getFirstStateRecord();
        int v = s.f.lowestOrDefault(s.e);
        O o1 = null;
        O o2 = null;
        int v1 = 0;
        while(o0 != null) {
            int v2 = o0.getSnapshotId$runtime_release();
            if(v2 != 0) {
                if(v2 >= v) {
                    ++v1;
                }
                else if(o1 == null) {
                    ++v1;
                    o1 = o0;
                }
                else {
                    if(o0.getSnapshotId$runtime_release() < o1.getSnapshotId$runtime_release()) {
                        o3 = o1;
                        o1 = o0;
                    }
                    else {
                        o3 = o0;
                    }
                    if(o2 == null) {
                        o2 = m0.getFirstStateRecord();
                        O o4 = o2;
                        while(true) {
                            if(o2 != null) {
                                if(o2.getSnapshotId$runtime_release() < v) {
                                    if(o4.getSnapshotId$runtime_release() < o2.getSnapshotId$runtime_release()) {
                                        o4 = o2;
                                    }
                                    o2 = o2.getNext$runtime_release();
                                    continue;
                                }
                                else {
                                    break;
                                }
                            }
                            o2 = o4;
                            break;
                        }
                    }
                    o1.setSnapshotId$runtime_release(0);
                    o1.assign(o2);
                    o1 = o3;
                }
            }
            o0 = o0.getNext$runtime_release();
        }
        return v1 > 1;
    }

    public static final void f() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final O g(O o0, int v, SnapshotIdSet snapshotIdSet0) {
        O o1 = null;
        while(o0 != null) {
            int v1 = o0.getSnapshotId$runtime_release();
            if(v1 != 0 && v1 <= v && !snapshotIdSet0.get(v1) && (o1 == null || o1.getSnapshotId$runtime_release() < o0.getSnapshotId$runtime_release())) {
                o1 = o0;
            }
            o0 = o0.getNext$runtime_release();
        }
        return o1 == null ? null : o1;
    }

    public static final Object getLock() {
        return s.c;
    }

    public static void getLock$annotations() {
    }

    public static final androidx.compose.runtime.snapshots.l getSnapshotInitializer() {
        return s.k;
    }

    public static void getSnapshotInitializer$annotations() {
    }

    public static final Object h(androidx.compose.runtime.snapshots.l l0, l l1) {
        Object object0 = l1.invoke(s.d.clear(l0.getId()));
        Object object1 = s.getLock();
        __monitor_enter(object1);
        try {
            int v = s.e;
            s.e = v + 1;
            s.d = s.d.clear(l0.getId());
            GlobalSnapshot globalSnapshot0 = new GlobalSnapshot(v, s.d);
            s.j.set(globalSnapshot0);
            l0.dispose();
            s.d = s.d.set(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return object0;
    }

    public static final O newOverwritableRecordLocked(O o0, M m0) {
        O o1 = m0.getFirstStateRecord();
        int v = s.f.lowestOrDefault(s.e);
        SnapshotIdSet snapshotIdSet0 = SnapshotIdSet.Companion.getEMPTY();
        O o2 = null;
        O o3 = null;
        while(o1 != null) {
            if(o1.getSnapshotId$runtime_release() == 0) {
                o2 = o1;
                break;
            }
            int v1 = o1.getSnapshotId$runtime_release();
            if(v1 != 0 && v1 <= v - 1 && !snapshotIdSet0.get(v1)) {
                if(o3 == null) {
                    o3 = o1;
                    goto label_17;
                }
                if(o1.getSnapshotId$runtime_release() >= o3.getSnapshotId$runtime_release()) {
                    o2 = o3;
                    break;
                }
                o2 = o1;
                break;
            }
        label_17:
            o1 = o1.getNext$runtime_release();
        }
        if(o2 != null) {
            o2.setSnapshotId$runtime_release(0x7FFFFFFF);
            return o2;
        }
        o2 = o0.create();
        o2.setSnapshotId$runtime_release(0x7FFFFFFF);
        o2.setNext$runtime_release(m0.getFirstStateRecord());
        A.checkNotNull(o2, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked$lambda$16");
        m0.prependStateRecord(o2);
        A.checkNotNull(o2, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return o2;
    }

    public static final O newWritableRecord(O o0, M m0, androidx.compose.runtime.snapshots.l l0) {
        O o1;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            o1 = s.newOverwritableRecordLocked(o0, m0);
            o1.assign(o0);
            o1.setSnapshotId$runtime_release(l0.getId());
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return o1;
    }

    public static final void notifyWrite(androidx.compose.runtime.snapshots.l l0, M m0) {
        l0.setWriteCount$runtime_release(l0.getWriteCount$runtime_release() + 1);
        l l1 = l0.getWriteObserver$runtime_release();
        if(l1 != null) {
            l1.invoke(m0);
        }
    }

    public static final Object overwritable(O o0, M m0, O o1, l l0) {
        Object object1;
        androidx.compose.runtime.snapshots.l l1;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            l1 = androidx.compose.runtime.snapshots.l.Companion.getCurrent();
            object1 = l0.invoke(s.overwritableRecord(o0, m0, l1, o1));
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        s.notifyWrite(l1, m0);
        return object1;
    }

    public static final O overwritableRecord(O o0, M m0, androidx.compose.runtime.snapshots.l l0, O o1) {
        O o2;
        if(l0.getReadOnly()) {
            l0.recordModified$runtime_release(m0);
        }
        int v = l0.getId();
        if(o1.getSnapshotId$runtime_release() == v) {
            return o1;
        }
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            o2 = s.newOverwritableRecordLocked(o0, m0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        o2.setSnapshotId$runtime_release(v);
        if(o1.getSnapshotId$runtime_release() != 1) {
            l0.recordModified$runtime_release(m0);
        }
        return o2;
    }

    public static final O readable(O o0, M m0) {
        O o3;
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrent();
        l l1 = l0.getReadObserver();
        if(l1 != null) {
            l1.invoke(m0);
        }
        O o1 = s.g(o0, l0.getId(), l0.getInvalid$runtime_release());
        if(o1 == null) {
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                androidx.compose.runtime.snapshots.l l2 = k0.getCurrent();
                O o2 = m0.getFirstStateRecord();
                A.checkNotNull(o2, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
                o3 = s.g(o2, l2.getId(), l2.getInvalid$runtime_release());
                if(o3 == null) {
                    s.f();
                    throw null;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            return o3;
        }
        return o1;
    }

    public static final O readable(O o0, M m0, androidx.compose.runtime.snapshots.l l0) {
        l l1 = l0.getReadObserver();
        if(l1 != null) {
            l1.invoke(m0);
        }
        O o1 = s.g(o0, l0.getId(), l0.getInvalid$runtime_release());
        if(o1 != null) {
            return o1;
        }
        s.f();
        throw null;
    }

    public static final void releasePinningLocked(int v) {
        s.f.remove(v);
    }

    public static final Object sync(a a0) {
        Object object1;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            object1 = a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return object1;
    }

    public static final int trackPinning(int v, SnapshotIdSet snapshotIdSet0) {
        int v2;
        int v1 = snapshotIdSet0.lowest(v);
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            v2 = s.f.add(v1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return v2;
    }

    public static final Object withCurrent(O o0, l l0) {
        return l0.invoke(s.current(o0));
    }

    public static final Object writable(O o0, M m0, l l0) {
        Object object1;
        androidx.compose.runtime.snapshots.l l1;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            l1 = androidx.compose.runtime.snapshots.l.Companion.getCurrent();
            object1 = l0.invoke(s.writableRecord(o0, m0, l1));
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        s.notifyWrite(l1, m0);
        return object1;
    }

    public static final Object writable(O o0, M m0, androidx.compose.runtime.snapshots.l l0, l l1) {
        Object object1;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            object1 = l1.invoke(s.writableRecord(o0, m0, l0));
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        s.notifyWrite(l0, m0);
        return object1;
    }

    public static final O writableRecord(O o0, M m0, androidx.compose.runtime.snapshots.l l0) {
        O o2;
        if(l0.getReadOnly()) {
            l0.recordModified$runtime_release(m0);
        }
        int v = l0.getId();
        O o1 = s.g(o0, v, l0.getInvalid$runtime_release());
        if(o1 != null) {
            if(o1.getSnapshotId$runtime_release() == l0.getId()) {
                return o1;
            }
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                o2 = s.g(m0.getFirstStateRecord(), v, l0.getInvalid$runtime_release());
                if(o2 == null) {
                    s.f();
                    throw null;
                }
                if(o2.getSnapshotId$runtime_release() != v) {
                    O o3 = s.newOverwritableRecordLocked(o2, m0);
                    o3.assign(o2);
                    o3.setSnapshotId$runtime_release(l0.getId());
                    o2 = o3;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(o2, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
            if(o1.getSnapshotId$runtime_release() != 1) {
                l0.recordModified$runtime_release(m0);
            }
            return o2;
        }
        s.f();
        throw null;
    }
}

