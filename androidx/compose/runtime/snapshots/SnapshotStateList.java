package androidx.compose.runtime.snapshots;

import H.a;
import H.i;
import H.j;
import V7.d;
import androidx.compose.runtime.T0;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class SnapshotStateList implements d, M, List, RandomAccess {
    public static final int $stable;
    public y b;

    public SnapshotStateList() {
        super();
        j j0 = a.persistentListOf();
        y y0 = new y(j0);
        if(l.Companion.isInSnapshot()) {
            y y1 = new y(j0);
            y1.setSnapshotId$runtime_release(1);
            y0.setNext$runtime_release(y1);
        }
        this.b = y0;
    }

    public final boolean a(U7.l l0) {
        boolean z;
        l l1;
        Object object1;
        j j0;
        while(true) {
            Object object0 = z.access$getSync$p();
            __monitor_enter(object0);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(j0);
            i i0 = j0.builder();
            object1 = l0.invoke(i0);
            j j1 = ((PersistentVectorBuilder)i0).build();
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l1 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l1);
                Object object3 = z.access$getSync$p();
                __monitor_enter(object3);
                try {
                    if(y2.getModification$runtime_release() == v) {
                        y2.setList$runtime_release(j1);
                        z = true;
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                    }
                    else {
                        z = false;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object3);
                    throw throwable2;
                }
                __monitor_exit(object3);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object2);
                throw throwable1;
            }
            __monitor_exit(object2);
            s.notifyWrite(l1, this);
            if(z) {
                return ((Boolean)object1).booleanValue();
            }
        }
        return ((Boolean)object1).booleanValue();
    }

    @Override
    public void add(int v, Object object0) {
        boolean z;
        l l0;
        j j0;
        do {
            Object object1 = z.access$getSync$p();
            __monitor_enter(object1);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v1 = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            A.checkNotNull(j0);
            j j1 = j0.add(v, object0);
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object3 = z.access$getSync$p();
                __monitor_enter(object3);
                try {
                    if(y2.getModification$runtime_release() == v1) {
                        y2.setList$runtime_release(j1);
                        z = true;
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                    }
                    else {
                        z = false;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object3);
                    throw throwable2;
                }
                __monitor_exit(object3);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object2);
                throw throwable1;
            }
            __monitor_exit(object2);
            s.notifyWrite(l0, this);
        }
        while(!z);
    }

    @Override
    public boolean add(Object object0) {
        l l0;
        j j0;
        while(true) {
            Object object1 = z.access$getSync$p();
            __monitor_enter(object1);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            A.checkNotNull(j0);
            j j1 = j0.add(object0);
            boolean z = false;
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object3 = z.access$getSync$p();
                __monitor_enter(object3);
                try {
                    if(y2.getModification$runtime_release() == v) {
                        y2.setList$runtime_release(j1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        z = true;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object3);
                    throw throwable2;
                }
                __monitor_exit(object3);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object2);
                throw throwable1;
            }
            __monitor_exit(object2);
            s.notifyWrite(l0, this);
            if(z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        return this.a(new U7.l(collection0) {
            final Collection $elements;
            final int $index;

            {
                this.$index = v;
                this.$elements = collection0;
                super(1);
            }

            public final Boolean invoke(List list0) {
                return Boolean.valueOf(list0.addAll(this.$index, this.$elements));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        });
    }

    @Override
    public boolean addAll(Collection collection0) {
        l l0;
        j j0;
        while(true) {
            Object object0 = z.access$getSync$p();
            __monitor_enter(object0);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(j0);
            j j1 = j0.addAll(collection0);
            boolean z = false;
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object2 = z.access$getSync$p();
                __monitor_enter(object2);
                try {
                    if(y2.getModification$runtime_release() == v) {
                        y2.setList$runtime_release(j1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        z = true;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object2);
                    throw throwable2;
                }
                __monitor_exit(object2);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            s.notifyWrite(l0, this);
            if(z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void clear() {
        l l0;
        O o0 = this.getFirstStateRecord();
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        y y0 = (y)o0;
        Object object0 = s.getLock();
        __monitor_enter(object0);
        try {
            l0 = l.Companion.getCurrent();
            y y1 = (y)s.writableRecord(y0, this, l0);
            Object object1 = z.access$getSync$p();
            __monitor_enter(object1);
            try {
                y1.setList$runtime_release(a.persistentListOf());
                y1.setModification$runtime_release(y1.getModification$runtime_release() + 1);
                y1.setStructuralChange$runtime_release(y1.getStructuralChange$runtime_release() + 1);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        s.notifyWrite(l0, this);
    }

    @Override
    public boolean contains(Object object0) {
        return this.getReadable$runtime_release().getList$runtime_release().contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.getReadable$runtime_release().getList$runtime_release().containsAll(collection0);
    }

    @Override
    public Object get(int v) {
        return this.getReadable$runtime_release().getList$runtime_release().get(v);
    }

    public final List getDebuggerDisplayValue() {
        O o0 = this.getFirstStateRecord();
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((y)s.current(((y)o0))).getList$runtime_release();
    }

    public static void getDebuggerDisplayValue$annotations() {
    }

    @Override  // androidx.compose.runtime.snapshots.M
    public O getFirstStateRecord() {
        return this.b;
    }

    public final y getReadable$runtime_release() {
        O o0 = this.getFirstStateRecord();
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (y)s.readable(((y)o0), this);
    }

    public static void getReadable$runtime_release$annotations() {
    }

    public int getSize() {
        return this.getReadable$runtime_release().getList$runtime_release().size();
    }

    public final int getStructure$runtime_release() {
        O o0 = this.getFirstStateRecord();
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((y)s.current(((y)o0))).getStructuralChange$runtime_release();
    }

    @Override
    public int indexOf(Object object0) {
        return this.getReadable$runtime_release().getList$runtime_release().indexOf(object0);
    }

    @Override
    public boolean isEmpty() {
        return this.getReadable$runtime_release().getList$runtime_release().isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.listIterator();
    }

    @Override
    public int lastIndexOf(Object object0) {
        return this.getReadable$runtime_release().getList$runtime_release().lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        return new G(this, 0);
    }

    @Override
    public ListIterator listIterator(int v) {
        return new G(this, v);
    }

    @Override  // androidx.compose.runtime.snapshots.M
    public O mergeRecords(O o0, O o1, O o2) {
        return M.super.mergeRecords(o0, o1, o2);
    }

    @Override  // androidx.compose.runtime.snapshots.M
    public void prependStateRecord(O o0) {
        o0.setNext$runtime_release(this.getFirstStateRecord());
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.b = (y)o0;
    }

    @Override
    public final Object remove(int v) {
        return this.removeAt(v);
    }

    @Override
    public boolean remove(Object object0) {
        l l0;
        j j0;
        while(true) {
            Object object1 = z.access$getSync$p();
            __monitor_enter(object1);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            A.checkNotNull(j0);
            j j1 = ((AbstractPersistentList)j0).remove(object0);
            boolean z = false;
            if(A.areEqual(j1, ((AbstractPersistentList)j0))) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object3 = z.access$getSync$p();
                __monitor_enter(object3);
                try {
                    if(y2.getModification$runtime_release() == v) {
                        y2.setList$runtime_release(j1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        z = true;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object3);
                    throw throwable2;
                }
                __monitor_exit(object3);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object2);
                throw throwable1;
            }
            __monitor_exit(object2);
            s.notifyWrite(l0, this);
            if(z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        l l0;
        j j0;
        while(true) {
            Object object0 = z.access$getSync$p();
            __monitor_enter(object0);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(j0);
            j j1 = ((AbstractPersistentList)j0).removeAll(collection0);
            boolean z = false;
            if(A.areEqual(j1, ((AbstractPersistentList)j0))) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object2 = z.access$getSync$p();
                __monitor_enter(object2);
                try {
                    if(y2.getModification$runtime_release() == v) {
                        y2.setList$runtime_release(j1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        z = true;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object2);
                    throw throwable2;
                }
                __monitor_exit(object2);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            s.notifyWrite(l0, this);
            if(z) {
                return true;
            }
        }
        return false;
    }

    public Object removeAt(int v) {
        boolean z;
        l l0;
        j j0;
        Object object0 = this.get(v);
        do {
            Object object1 = z.access$getSync$p();
            __monitor_enter(object1);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v1 = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            A.checkNotNull(j0);
            j j1 = j0.removeAt(v);
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object3 = z.access$getSync$p();
                __monitor_enter(object3);
                try {
                    if(y2.getModification$runtime_release() == v1) {
                        y2.setList$runtime_release(j1);
                        z = true;
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                    }
                    else {
                        z = false;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object3);
                    throw throwable2;
                }
                __monitor_exit(object3);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object2);
                throw throwable1;
            }
            __monitor_exit(object2);
            s.notifyWrite(l0, this);
        }
        while(!z);
        return object0;
    }

    public final void removeRange(int v, int v1) {
        boolean z;
        l l0;
        j j0;
        while(true) {
            Object object0 = z.access$getSync$p();
            __monitor_enter(object0);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v2 = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(j0);
            i i0 = j0.builder();
            i0.subList(v, v1).clear();
            j j1 = ((PersistentVectorBuilder)i0).build();
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object2 = z.access$getSync$p();
                __monitor_enter(object2);
                try {
                    if(y2.getModification$runtime_release() == v2) {
                        y2.setList$runtime_release(j1);
                        z = true;
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                    }
                    else {
                        z = false;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object2);
                    throw throwable2;
                }
                __monitor_exit(object2);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            s.notifyWrite(l0, this);
            if(z) {
                return;
            }
        }
    }

    @Override
    public boolean retainAll(Collection collection0) {
        return this.a(new U7.l() {
            final Collection $elements;

            {
                this.$elements = collection0;
                super(1);
            }

            public final Boolean invoke(List list0) {
                return Boolean.valueOf(list0.retainAll(this.$elements));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        });
    }

    public final int retainAllInRange$runtime_release(Collection collection0, int v, int v1) {
        boolean z;
        l l0;
        j j0;
        int v2 = this.size();
        while(true) {
            Object object0 = z.access$getSync$p();
            __monitor_enter(object0);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v3 = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(j0);
            i i0 = j0.builder();
            i0.subList(v, v1).retainAll(collection0);
            j j1 = ((PersistentVectorBuilder)i0).build();
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object1 = s.getLock();
            __monitor_enter(object1);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object2 = z.access$getSync$p();
                __monitor_enter(object2);
                try {
                    if(y2.getModification$runtime_release() == v3) {
                        y2.setList$runtime_release(j1);
                        z = true;
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                        y2.setStructuralChange$runtime_release(y2.getStructuralChange$runtime_release() + 1);
                    }
                    else {
                        z = false;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object2);
                    throw throwable2;
                }
                __monitor_exit(object2);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            s.notifyWrite(l0, this);
            if(z) {
                return v2 - this.size();
            }
        }
        return v2 - this.size();
    }

    @Override
    public Object set(int v, Object object0) {
        boolean z;
        l l0;
        j j0;
        Object object1 = this.get(v);
        do {
            Object object2 = z.access$getSync$p();
            __monitor_enter(object2);
            try {
                O o0 = this.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                y y0 = (y)s.current(((y)o0));
                int v1 = y0.getModification$runtime_release();
                j0 = y0.getList$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object2);
                throw throwable0;
            }
            __monitor_exit(object2);
            A.checkNotNull(j0);
            j j1 = j0.set(v, object0);
            if(A.areEqual(j1, j0)) {
                break;
            }
            O o1 = this.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            y y1 = (y)o1;
            Object object3 = s.getLock();
            __monitor_enter(object3);
            try {
                l0 = l.Companion.getCurrent();
                y y2 = (y)s.writableRecord(y1, this, l0);
                Object object4 = z.access$getSync$p();
                __monitor_enter(object4);
                try {
                    if(y2.getModification$runtime_release() == v1) {
                        y2.setList$runtime_release(j1);
                        z = true;
                        y2.setModification$runtime_release(y2.getModification$runtime_release() + 1);
                    }
                    else {
                        z = false;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object4);
                    throw throwable2;
                }
                __monitor_exit(object4);
            }
            catch(Throwable throwable1) {
                __monitor_exit(object3);
                throw throwable1;
            }
            __monitor_exit(object3);
            s.notifyWrite(l0, this);
        }
        while(!z);
        return object1;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public List subList(int v, int v1) {
        if(v < 0 || v > v1 || v1 > this.size()) {
            T0.throwIllegalArgumentException("fromIndex or toIndex are out of bounds");
        }
        return new Q(this, v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return r.toArray(this, arr_object);
    }

    public final List toList() {
        return this.getReadable$runtime_release().getList$runtime_release();
    }

    @Override
    public String toString() {
        O o0 = this.getFirstStateRecord();
        A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((y)s.current(((y)o0))).getList$runtime_release() + ")@" + this.hashCode();
    }
}

