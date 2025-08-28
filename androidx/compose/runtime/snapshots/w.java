package androidx.compose.runtime.snapshots;

import H.f;
import H.k;
import androidx.compose.animation.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class w extends v {
    public w(B b0) {
        super(b0);
    }

    public Void add(Object object0) {
        throw j0.v();
    }

    @Override
    public boolean add(Object object0) {
        return ((Boolean)this.add(object0)).booleanValue();
    }

    public Void addAll(Collection collection0) {
        throw j0.v();
    }

    @Override
    public boolean addAll(Collection collection0) {
        return ((Boolean)this.addAll(collection0)).booleanValue();
    }

    @Override
    public boolean contains(Object object0) {
        return this.getMap().containsValue(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!this.getMap().containsValue(object0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public L iterator() {
        return new L(this.getMap(), ((f)this.getMap().getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator());
    }

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public boolean remove(Object object0) {
        return this.getMap().removeValue$runtime_release(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        l l2;
        boolean z1;
        H.l l0;
        Set set0 = s0.toSet(collection0);
        B b0 = this.getMap();
        boolean z = false;
        while(true) {
            Object object0 = C.a;
            __monitor_enter(object0);
            try {
                O o0 = b0.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                androidx.compose.runtime.snapshots.A a0 = (androidx.compose.runtime.snapshots.A)s.current(((androidx.compose.runtime.snapshots.A)o0));
                l0 = a0.getMap$runtime_release();
                int v = a0.getModification$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(l0);
            k k0 = l0.builder();
            Iterator iterator0 = b0.entrySet().iterator();
            while(true) {
                z1 = true;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object1 = iterator0.next();
                Map.Entry map$Entry0 = (Map.Entry)object1;
                if(set0.contains(map$Entry0.getValue())) {
                    k0.remove(map$Entry0.getKey());
                    z = true;
                }
            }
            H.l l1 = k0.build();
            if(A.areEqual(l1, l0)) {
                break;
            }
            O o1 = b0.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            androidx.compose.runtime.snapshots.A a1 = (androidx.compose.runtime.snapshots.A)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l2 = l.Companion.getCurrent();
                androidx.compose.runtime.snapshots.A a2 = (androidx.compose.runtime.snapshots.A)s.writableRecord(a1, b0, l2);
                Object object3 = C.a;
                __monitor_enter(object3);
                try {
                    if(a2.getModification$runtime_release() == v) {
                        a2.setMap$runtime_release(l1);
                        a2.setModification$runtime_release(a2.getModification$runtime_release() + 1);
                    }
                    else {
                        z1 = false;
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
            s.notifyWrite(l2, b0);
            if(z1) {
                return z;
            }
        }
        return z;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        l l2;
        boolean z1;
        H.l l0;
        Set set0 = s0.toSet(collection0);
        B b0 = this.getMap();
        boolean z = false;
        while(true) {
            Object object0 = C.a;
            __monitor_enter(object0);
            try {
                O o0 = b0.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                androidx.compose.runtime.snapshots.A a0 = (androidx.compose.runtime.snapshots.A)s.current(((androidx.compose.runtime.snapshots.A)o0));
                l0 = a0.getMap$runtime_release();
                int v = a0.getModification$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            A.checkNotNull(l0);
            k k0 = l0.builder();
            Iterator iterator0 = b0.entrySet().iterator();
            while(true) {
                z1 = true;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object1 = iterator0.next();
                Map.Entry map$Entry0 = (Map.Entry)object1;
                if(!set0.contains(map$Entry0.getValue())) {
                    k0.remove(map$Entry0.getKey());
                    z = true;
                }
            }
            H.l l1 = k0.build();
            if(A.areEqual(l1, l0)) {
                break;
            }
            O o1 = b0.getFirstStateRecord();
            A.checkNotNull(o1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            androidx.compose.runtime.snapshots.A a1 = (androidx.compose.runtime.snapshots.A)o1;
            Object object2 = s.getLock();
            __monitor_enter(object2);
            try {
                l2 = l.Companion.getCurrent();
                androidx.compose.runtime.snapshots.A a2 = (androidx.compose.runtime.snapshots.A)s.writableRecord(a1, b0, l2);
                Object object3 = C.a;
                __monitor_enter(object3);
                try {
                    if(a2.getModification$runtime_release() == v) {
                        a2.setMap$runtime_release(l1);
                        a2.setModification$runtime_release(a2.getModification$runtime_release() + 1);
                    }
                    else {
                        z1 = false;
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
            s.notifyWrite(l2, b0);
            if(z1) {
                return z;
            }
        }
        return z;
    }
}

