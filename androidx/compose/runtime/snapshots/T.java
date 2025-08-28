package androidx.compose.runtime.snapshots;

import H.f;
import H.k;
import androidx.compose.animation.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class t extends v {
    public t(B b0) {
        super(b0);
    }

    public Void add(Map.Entry map$Entry0) {
        throw j0.v();
    }

    @Override
    public boolean add(Object object0) {
        return ((Boolean)this.add(((Map.Entry)object0))).booleanValue();
    }

    public Void addAll(Collection collection0) {
        throw j0.v();
    }

    @Override
    public boolean addAll(Collection collection0) {
        return ((Boolean)this.addAll(collection0)).booleanValue();
    }

    @Override
    public final boolean contains(Object object0) {
        return M.isMutableMapEntry(object0) ? this.contains(((Map.Entry)object0)) : false;
    }

    public boolean contains(Map.Entry map$Entry0) {
        return A.areEqual(this.getMap().get(map$Entry0.getKey()), map$Entry0.getValue());
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!this.contains(((Map.Entry)object0))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override
    public Iterator iterator() {
        return new I(this.getMap(), ((f)this.getMap().getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator());
    }

    @Override
    public final boolean remove(Object object0) {
        return M.isMutableMapEntry(object0) ? this.remove(((Map.Entry)object0)) : false;
    }

    public boolean remove(Map.Entry map$Entry0) {
        return this.getMap().remove(map$Entry0.getKey()) != null;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        boolean z;
        Iterator iterator0 = collection0.iterator();
    alab1:
        while(true) {
            for(z = false; true; z = true) {
                if(!iterator0.hasNext()) {
                    break alab1;
                }
                Object object0 = iterator0.next();
                if(this.getMap().remove(((Map.Entry)object0).getKey()) == null && !z) {
                    break;
                }
            }
        }
        return z;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        l l2;
        boolean z1;
        H.l l0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(collection0, 10, 16));
        for(Object object0: collection0) {
            Pair pair0 = kotlin.t.to(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        B b0 = this.getMap();
        boolean z = false;
        while(true) {
            Object object1 = C.a;
            __monitor_enter(object1);
            try {
                O o0 = b0.getFirstStateRecord();
                A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                androidx.compose.runtime.snapshots.A a0 = (androidx.compose.runtime.snapshots.A)s.current(((androidx.compose.runtime.snapshots.A)o0));
                l0 = a0.getMap$runtime_release();
                int v = a0.getModification$runtime_release();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            A.checkNotNull(l0);
            k k0 = l0.builder();
            Iterator iterator1 = b0.entrySet().iterator();
            while(true) {
                z1 = true;
                if(!iterator1.hasNext()) {
                    break;
                }
                Object object2 = iterator1.next();
                Map.Entry map$Entry0 = (Map.Entry)object2;
                if(!linkedHashMap0.containsKey(map$Entry0.getKey()) || !A.areEqual(linkedHashMap0.get(map$Entry0.getKey()), map$Entry0.getValue())) {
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
            Object object3 = s.getLock();
            __monitor_enter(object3);
            try {
                l2 = l.Companion.getCurrent();
                androidx.compose.runtime.snapshots.A a2 = (androidx.compose.runtime.snapshots.A)s.writableRecord(a1, b0, l2);
                Object object4 = C.a;
                __monitor_enter(object4);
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
            s.notifyWrite(l2, b0);
            if(z1) {
                return z;
            }
        }
        return z;
    }
}

