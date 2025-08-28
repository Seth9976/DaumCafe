package q0;

import androidx.collection.z0;
import androidx.core.util.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public final class i {
    public final j a;
    public final z0 b;
    public final ArrayList c;
    public final HashSet d;

    public i() {
        super();
        this.a = new j(10);
        this.b = new z0();
        this.c = new ArrayList();
        this.d = new HashSet();
    }

    public final void a(Object object0, ArrayList arrayList0, HashSet hashSet0) {
        if(arrayList0.contains(object0)) {
            return;
        }
        if(hashSet0.contains(object0)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet0.add(object0);
        ArrayList arrayList1 = (ArrayList)this.b.get(object0);
        if(arrayList1 != null) {
            int v = arrayList1.size();
            for(int v1 = 0; v1 < v; ++v1) {
                this.a(arrayList1.get(v1), arrayList0, hashSet0);
            }
        }
        hashSet0.remove(object0);
        arrayList0.add(object0);
    }

    public void addEdge(Object object0, Object object1) {
        z0 z00 = this.b;
        if(!z00.containsKey(object0) || !z00.containsKey(object1)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayList0 = (ArrayList)z00.get(object0);
        if(arrayList0 == null) {
            arrayList0 = (ArrayList)this.a.acquire();
            if(arrayList0 == null) {
                arrayList0 = new ArrayList();
            }
            z00.put(object0, arrayList0);
        }
        arrayList0.add(object1);
    }

    public void addNode(Object object0) {
        z0 z00 = this.b;
        if(!z00.containsKey(object0)) {
            z00.put(object0, null);
        }
    }

    public void clear() {
        z0 z00 = this.b;
        int v = z00.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ArrayList arrayList0 = (ArrayList)z00.valueAt(v1);
            if(arrayList0 != null) {
                arrayList0.clear();
                this.a.release(arrayList0);
            }
        }
        z00.clear();
    }

    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    public List getIncomingEdges(Object object0) {
        return (List)this.b.get(object0);
    }

    public List getOutgoingEdges(Object object0) {
        z0 z00 = this.b;
        int v = z00.size();
        List list0 = null;
        for(int v1 = 0; v1 < v; ++v1) {
            ArrayList arrayList0 = (ArrayList)z00.valueAt(v1);
            if(arrayList0 != null && arrayList0.contains(object0)) {
                if(list0 == null) {
                    list0 = new ArrayList();
                }
                ((ArrayList)list0).add(z00.keyAt(v1));
            }
        }
        return list0;
    }

    public ArrayList getSortedList() {
        ArrayList arrayList0 = this.c;
        arrayList0.clear();
        HashSet hashSet0 = this.d;
        hashSet0.clear();
        z0 z00 = this.b;
        int v = z00.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.a(z00.keyAt(v1), arrayList0, hashSet0);
        }
        return arrayList0;
    }

    public boolean hasOutgoingEdges(Object object0) {
        z0 z00 = this.b;
        int v = z00.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ArrayList arrayList0 = (ArrayList)z00.valueAt(v1);
            if(arrayList0 != null && arrayList0.contains(object0)) {
                return true;
            }
        }
        return false;
    }
}

