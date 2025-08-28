package androidx.compose.runtime.snapshots;

import U7.a;
import U7.p;
import androidx.collection.o0;
import androidx.collection.y0;
import androidx.compose.runtime.T0;
import androidx.compose.runtime.collection.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;

public class c extends l {
    public static final int $stable;
    public final U7.l e;
    public final U7.l f;
    public int g;
    public o0 h;
    public List i;
    public SnapshotIdSet j;
    public int[] k;
    public int l;
    public boolean m;
    public static final int[] n;

    static {
        new b(null);
        c.$stable = 8;
        c.n = new int[0];
    }

    public c(int v, SnapshotIdSet snapshotIdSet0, U7.l l0, U7.l l1) {
        super(v, snapshotIdSet0, null);
        this.e = l0;
        this.f = l1;
        this.j = SnapshotIdSet.Companion.getEMPTY();
        this.k = c.n;
        this.l = 1;
    }

    public final Object advance$runtime_release(a a0) {
        this.recordPrevious$runtime_release(this.getId());
        Object object0 = a0.invoke();
        if(!this.getApplied$runtime_release() && !this.getDisposed$runtime_release()) {
            int v = this.getId();
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                int v1 = s.access$getNextSnapshotId$p();
                s.access$setNextSnapshotId$p(v1 + 1);
                this.setId$runtime_release(v1);
                s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(this.getId()));
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            this.setInvalid$runtime_release(s.addRange(this.getInvalid$runtime_release(), v + 1, this.getId()));
            return object0;
        }
        return object0;
    }

    public final void advance$runtime_release() {
        this.recordPrevious$runtime_release(this.getId());
        if(!this.getApplied$runtime_release() && !this.getDisposed$runtime_release()) {
            int v = this.getId();
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                int v1 = s.access$getNextSnapshotId$p();
                s.access$setNextSnapshotId$p(v1 + 1);
                this.setId$runtime_release(v1);
                s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(this.getId()));
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            this.setInvalid$runtime_release(s.addRange(this.getInvalid$runtime_release(), v + 1, this.getId()));
        }
    }

    public o apply() {
        o o0;
        o0 o01;
        o0 o00 = this.getModified$runtime_release();
        Map map0 = o00 == null ? null : s.access$optimisticMerges(((c)s.access$getCurrentGlobalSnapshot$p().get()), this, s.access$getOpenSnapshots$p().clear(((GlobalSnapshot)s.access$getCurrentGlobalSnapshot$p().get()).getId()));
        List list0 = h0.emptyList();
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            s.access$validateOpen(this);
            if(o00 == null || o00.getSize() == 0) {
                this.closeLocked$runtime_release();
                GlobalSnapshot globalSnapshot0 = (GlobalSnapshot)s.access$getCurrentGlobalSnapshot$p().get();
                s.access$takeNewGlobalSnapshot(globalSnapshot0, s.access$getEmptyLambda$p());
                o01 = globalSnapshot0.getModified$runtime_release();
                if(o01 != null && o01.isNotEmpty()) {
                    list0 = s.access$getApplyObservers$p();
                    goto label_29;
                }
                o01 = null;
                goto label_29;
            }
            GlobalSnapshot globalSnapshot1 = (GlobalSnapshot)s.access$getCurrentGlobalSnapshot$p().get();
            o0 = this.innerApplyLocked$runtime_release(s.access$getNextSnapshotId$p(), map0, s.access$getOpenSnapshots$p().clear(globalSnapshot1.getId()));
            if(A.areEqual(o0, n.INSTANCE)) {
                this.closeLocked$runtime_release();
                s.access$takeNewGlobalSnapshot(globalSnapshot1, s.access$getEmptyLambda$p());
                o01 = globalSnapshot1.getModified$runtime_release();
                this.setModified(null);
                globalSnapshot1.setModified(null);
                list0 = s.access$getApplyObservers$p();
                goto label_29;
            }
            goto label_107;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(object0);
        throw throwable0;
    label_29:
        __monitor_exit(object0);
        this.m = true;
        if(o01 != null) {
            Set set0 = g.wrapIntoSet(o01);
            if(!set0.isEmpty()) {
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((p)list0.get(v1)).invoke(set0, this);
                }
            }
        }
        if(o00 != null && o00.isNotEmpty()) {
            Set set1 = g.wrapIntoSet(o00);
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                ((p)list0.get(v3)).invoke(set1, this);
            }
        }
        Object object1 = s.getLock();
        __monitor_enter(object1);
        try {
            this.releasePinnedSnapshotsForCloseLocked$runtime_release();
            s.access$checkAndOverwriteUnusedRecordsLocked();
            if(o01 == null) {
            label_72:
                if(o00 == null) {
                label_92:
                    List list1 = this.i;
                    if(list1 != null) {
                        int v14 = list1.size();
                        for(int v15 = 0; v15 < v14; ++v15) {
                            s.access$processForUnusedRecordsLocked(((M)list1.get(v15)));
                        }
                    }
                }
                else {
                    Object[] arr_object1 = o00.elements;
                    long[] arr_v1 = o00.metadata;
                    int v9 = arr_v1.length - 2;
                    if(v9 >= 0) {
                        int v10 = 0;
                        while(true) {
                            long v11 = arr_v1[v10];
                            if((~v11 << 7 & v11 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_89;
                            }
                            int v12 = 8 - (~(v10 - v9) >>> 0x1F);
                            for(int v13 = 0; v13 < v12; ++v13) {
                                if((v11 & 0xFFL) < 0x80L) {
                                    s.access$processForUnusedRecordsLocked(((M)arr_object1[(v10 << 3) + v13]));
                                }
                                v11 >>= 8;
                            }
                            if(v12 == 8) {
                            label_89:
                                if(v10 != v9) {
                                    ++v10;
                                    continue;
                                }
                            }
                            goto label_92;
                        }
                    }
                    else {
                        goto label_92;
                    }
                }
            }
            else {
                Object[] arr_object = o01.elements;
                long[] arr_v = o01.metadata;
                int v4 = arr_v.length - 2;
                if(v4 >= 0) {
                    int v5 = 0;
                    while(true) {
                        long v6 = arr_v[v5];
                        if((~v6 << 7 & v6 & 0x8080808080808080L) == 0x8080808080808080L) {
                            goto label_69;
                        }
                        int v7 = 8 - (~(v5 - v4) >>> 0x1F);
                        for(int v8 = 0; v8 < v7; ++v8) {
                            if((v6 & 0xFFL) < 0x80L) {
                                s.access$processForUnusedRecordsLocked(((M)arr_object[(v5 << 3) + v8]));
                            }
                            v6 >>= 8;
                        }
                        if(v7 == 8) {
                        label_69:
                            if(v5 != v4) {
                                ++v5;
                                continue;
                            }
                        }
                        goto label_72;
                    }
                }
                else {
                    goto label_72;
                }
            }
            this.i = null;
        }
        catch(Throwable throwable1) {
            __monitor_exit(object1);
            throw throwable1;
        }
        __monitor_exit(object1);
        return n.INSTANCE;
    label_107:
        __monitor_exit(object0);
        return o0;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void closeLocked$runtime_release() {
        s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().clear(this.getId()).andNot(this.j));
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void dispose() {
        if(!this.getDisposed$runtime_release()) {
            super.dispose();
            this.nestedDeactivated$runtime_release(this);
        }
    }

    public final boolean getApplied$runtime_release() {
        return this.m;
    }

    public final List getMerged$runtime_release() {
        return this.i;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public o0 getModified$runtime_release() {
        return this.h;
    }

    public final SnapshotIdSet getPreviousIds$runtime_release() {
        return this.j;
    }

    public final int[] getPreviousPinnedSnapshots$runtime_release() {
        return this.k;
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
        return false;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public l getRoot() {
        return this;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public int getWriteCount$runtime_release() {
        return this.g;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public U7.l getWriteObserver$runtime_release() {
        return this.f;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public boolean hasPendingChanges() {
        o0 o00 = this.getModified$runtime_release();
        return o00 != null && o00.isNotEmpty();
    }

    public final o innerApplyLocked$runtime_release(int v, Map map0, SnapshotIdSet snapshotIdSet0) {
        o0 o02;
        O o5;
        SnapshotIdSet snapshotIdSet2;
        long[] arr_v1;
        Object[] arr_object1;
        o0 o01;
        List list1;
        SnapshotIdSet snapshotIdSet1 = this.getInvalid$runtime_release().set(this.getId()).or(this.j);
        o0 o00 = this.getModified$runtime_release();
        A.checkNotNull(o00);
        Object[] arr_object = o00.elements;
        long[] arr_v = o00.metadata;
        int v1 = arr_v.length - 2;
        List list0 = null;
        if(v1 >= 0) {
            list1 = null;
            int v2 = 0;
            while(true) {
                long v3 = arr_v[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_73;
                }
                int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                int v5 = 0;
                while(v5 < v4) {
                    if((v3 & 0xFFL) < 0x80L) {
                        M m0 = (M)arr_object[(v2 << 3) + v5];
                        O o0 = m0.getFirstStateRecord();
                        o01 = o00;
                        arr_object1 = arr_object;
                        arr_v1 = arr_v;
                        O o1 = s.access$readable(o0, v, snapshotIdSet0);
                        if(o1 == null) {
                            snapshotIdSet2 = snapshotIdSet1;
                        }
                        else {
                            O o2 = s.access$readable(o0, this.getId(), snapshotIdSet1);
                            if(o2 == null) {
                                snapshotIdSet2 = snapshotIdSet1;
                            }
                            else {
                                snapshotIdSet2 = snapshotIdSet1;
                                if(o2.getSnapshotId$runtime_release() != 1 && !A.areEqual(o1, o2)) {
                                    O o3 = s.access$readable(o0, this.getId(), this.getInvalid$runtime_release());
                                    if(o3 == null) {
                                        s.access$readError();
                                        throw new KotlinNothingValueException();
                                    }
                                    if(map0 == null) {
                                        o5 = m0.mergeRecords(o2, o1, o3);
                                    }
                                    else {
                                        O o4 = (O)map0.get(o1);
                                        if(o4 != null) {
                                            o5 = o4;
                                        }
                                    }
                                    if(o5 == null) {
                                        return new m(this);
                                    }
                                    if(!A.areEqual(o5, o3)) {
                                        if(A.areEqual(o5, o1)) {
                                            if(list0 == null) {
                                                list0 = new ArrayList();
                                            }
                                            list0.add(t.to(m0, o1.create()));
                                            if(list1 == null) {
                                                list1 = new ArrayList();
                                            }
                                            list1.add(m0);
                                        }
                                        else {
                                            if(list0 == null) {
                                                list0 = new ArrayList();
                                            }
                                            list0.add((A.areEqual(o5, o2) ? t.to(m0, o2.create()) : t.to(m0, o5)));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else {
                        snapshotIdSet2 = snapshotIdSet1;
                        o01 = o00;
                        arr_object1 = arr_object;
                        arr_v1 = arr_v;
                    }
                    v3 >>= 8;
                    ++v5;
                    arr_object = arr_object1;
                    arr_v = arr_v1;
                    o00 = o01;
                    snapshotIdSet1 = snapshotIdSet2;
                }
                SnapshotIdSet snapshotIdSet3 = snapshotIdSet1;
                o02 = o00;
                Object[] arr_object2 = arr_object;
                long[] arr_v2 = arr_v;
                if(v4 == 8) {
                    goto label_77;
                label_73:
                    snapshotIdSet3 = snapshotIdSet1;
                    o02 = o00;
                    arr_object2 = arr_object;
                    arr_v2 = arr_v;
                label_77:
                    if(v2 != v1) {
                        ++v2;
                        arr_object = arr_object2;
                        arr_v = arr_v2;
                        o00 = o02;
                        snapshotIdSet1 = snapshotIdSet3;
                        continue;
                    }
                }
                break;
            }
        }
        else {
            o02 = o00;
            list1 = null;
        }
        if(list0 != null) {
            this.advance$runtime_release();
            int v6 = list0.size();
            for(int v7 = 0; v7 < v6; ++v7) {
                Pair pair0 = (Pair)list0.get(v7);
                M m1 = (M)pair0.component1();
                O o6 = (O)pair0.component2();
                o6.setSnapshotId$runtime_release(this.getId());
                Object object0 = s.getLock();
                __monitor_enter(object0);
                try {
                    o6.setNext$runtime_release(m1.getFirstStateRecord());
                    m1.prependStateRecord(o6);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
            }
        }
        if(list1 != null) {
            int v8 = list1.size();
            for(int v9 = 0; v9 < v8; ++v9) {
                o02.remove(((M)list1.get(v9)));
            }
            List list2 = this.i;
            if(list2 != null) {
                list1 = s0.plus(list2, list1);
            }
            this.i = list1;
        }
        return n.INSTANCE;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void nestedActivated$runtime_release(l l0) {
        ++this.l;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void nestedDeactivated$runtime_release(l l0) {
        if(this.l <= 0) {
            T0.throwIllegalArgumentException("no pending nested snapshots");
        }
        int v = this.l - 1;
        this.l = v;
        if(v == 0 && !this.m) {
            o0 o00 = this.getModified$runtime_release();
            if(o00 != null) {
                if(this.m) {
                    T0.throwIllegalStateException("Unsupported operation on a snapshot that has been applied");
                }
                this.setModified(null);
                int v1 = this.getId();
                Object[] arr_object = o00.elements;
                long[] arr_v = o00.metadata;
                int v2 = arr_v.length - 2;
                if(v2 >= 0) {
                    for(int v3 = 0; true; ++v3) {
                        long v4 = arr_v[v3];
                        if((~v4 << 7 & v4 & 0x8080808080808080L) != 0x8080808080808080L) {
                            int v5 = 8 - (~(v3 - v2) >>> 0x1F);
                            for(int v6 = 0; v6 < v5; ++v6) {
                                if((0xFFL & v4) < 0x80L) {
                                    for(O o0 = ((M)arr_object[(v3 << 3) + v6]).getFirstStateRecord(); o0 != null; o0 = o0.getNext$runtime_release()) {
                                        if(o0.getSnapshotId$runtime_release() == v1 || s0.contains(this.j, o0.getSnapshotId$runtime_release())) {
                                            o0.setSnapshotId$runtime_release(0);
                                        }
                                    }
                                }
                                v4 >>= 8;
                            }
                            if(v5 != 8) {
                                this.closeAndReleasePinning$runtime_release();
                                return;
                            }
                        }
                        if(v3 == v2) {
                            break;
                        }
                    }
                    this.closeAndReleasePinning$runtime_release();
                    return;
                }
                this.closeAndReleasePinning$runtime_release();
                return;
            }
            this.closeAndReleasePinning$runtime_release();
        }
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void notifyObjectsInitialized$runtime_release() {
        if(!this.m && !this.getDisposed$runtime_release()) {
            this.advance$runtime_release();
        }
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void recordModified$runtime_release(M m0) {
        o0 o00 = this.getModified$runtime_release();
        if(o00 == null) {
            o00 = y0.mutableScatterSetOf();
            this.setModified(o00);
        }
        o00.add(m0);
    }

    public final void recordPrevious$runtime_release(int v) {
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            this.j = this.j.set(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void recordPreviousList$runtime_release(SnapshotIdSet snapshotIdSet0) {
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            this.j = this.j.or(snapshotIdSet0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void recordPreviousPinnedSnapshot$runtime_release(int v) {
        if(v >= 0) {
            this.k = G.plus(this.k, v);
        }
    }

    public final void recordPreviousPinnedSnapshots$runtime_release(int[] arr_v) {
        if(arr_v.length == 0) {
            return;
        }
        int[] arr_v1 = this.k;
        if(arr_v1.length != 0) {
            arr_v = G.plus(arr_v1, arr_v);
        }
        this.k = arr_v;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void releasePinnedSnapshotsForCloseLocked$runtime_release() {
        for(int v = 0; v < this.k.length; ++v) {
            s.releasePinningLocked(this.k[v]);
        }
        super.releasePinnedSnapshotsForCloseLocked$runtime_release();
    }

    public final void setApplied$runtime_release(boolean z) {
        this.m = z;
    }

    public final void setMerged$runtime_release(List list0) {
        this.i = list0;
    }

    public void setModified(o0 o00) {
        this.h = o00;
    }

    public final void setPreviousIds$runtime_release(SnapshotIdSet snapshotIdSet0) {
        this.j = snapshotIdSet0;
    }

    public final void setPreviousPinnedSnapshots$runtime_release(int[] arr_v) {
        this.k = arr_v;
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public void setWriteCount$runtime_release(int v) {
        this.g = v;
    }

    public c takeNestedMutableSnapshot(U7.l l0, U7.l l1) {
        c c0;
        this.validateNotDisposed$runtime_release();
        if(this.m && this.d < 0) {
            T0.throwIllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        this.recordPrevious$runtime_release(this.getId());
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            int v = s.access$getNextSnapshotId$p();
            s.access$setNextSnapshotId$p(v + 1);
            s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(v));
            SnapshotIdSet snapshotIdSet0 = this.getInvalid$runtime_release();
            this.setInvalid$runtime_release(snapshotIdSet0.set(v));
            c0 = new d(v, s.addRange(snapshotIdSet0, this.getId() + 1, v), s.d(l0, this.getReadObserver$runtime_release()), s.access$mergedWriteObserver(l1, this.getWriteObserver$runtime_release()), this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(!this.getApplied$runtime_release() && !this.getDisposed$runtime_release()) {
            int v1 = this.getId();
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                int v2 = s.access$getNextSnapshotId$p();
                s.access$setNextSnapshotId$p(v2 + 1);
                this.setId$runtime_release(v2);
                s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(this.getId()));
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            this.setInvalid$runtime_release(s.addRange(this.getInvalid$runtime_release(), v1 + 1, this.getId()));
            return c0;
        }
        return c0;
    }

    public static c takeNestedMutableSnapshot$default(c c0, U7.l l0, U7.l l1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takeNestedMutableSnapshot");
        }
        if((v & 1) != 0) {
            l0 = null;
        }
        if((v & 2) != 0) {
            l1 = null;
        }
        return c0.takeNestedMutableSnapshot(l0, l1);
    }

    @Override  // androidx.compose.runtime.snapshots.l
    public l takeNestedSnapshot(U7.l l0) {
        l l1;
        this.validateNotDisposed$runtime_release();
        if(this.m && this.d < 0) {
            T0.throwIllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        int v = this.getId();
        this.recordPrevious$runtime_release(this.getId());
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            int v1 = s.access$getNextSnapshotId$p();
            s.access$setNextSnapshotId$p(v1 + 1);
            s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(v1));
            l1 = new e(v1, s.addRange(this.getInvalid$runtime_release(), v + 1, v1), s.d(l0, this.getReadObserver$runtime_release()), this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(!this.getApplied$runtime_release() && !this.getDisposed$runtime_release()) {
            int v2 = this.getId();
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                int v3 = s.access$getNextSnapshotId$p();
                s.access$setNextSnapshotId$p(v3 + 1);
                this.setId$runtime_release(v3);
                s.access$setOpenSnapshots$p(s.access$getOpenSnapshots$p().set(this.getId()));
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            this.setInvalid$runtime_release(s.addRange(this.getInvalid$runtime_release(), v2 + 1, this.getId()));
            return l1;
        }
        return l1;
    }
}

