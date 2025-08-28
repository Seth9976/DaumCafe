package t;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.WeakHashMap;

public class g implements Iterable {
    public c b;
    public c c;
    public final WeakHashMap d;
    public int e;

    public g() {
        super();
        this.d = new WeakHashMap();
        this.e = 0;
    }

    public c a(Object object0) {
        c c0;
        for(c0 = this.b; c0 != null && !c0.b.equals(object0); c0 = c0.d) {
        }
        return c0;
    }

    public Iterator descendingIterator() {
        Iterator iterator0 = new b(this.c, this.b, 1);
        this.d.put(iterator0, Boolean.FALSE);
        return iterator0;
    }

    public Map.Entry eldest() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(this.size() != ((g)object0).size()) {
            return false;
        }
        Iterator iterator0 = this.iterator();
        Iterator iterator1 = ((g)object0).iterator();
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object1 = iterator0.next();
            Map.Entry map$Entry0 = (Map.Entry)object1;
            Object object2 = iterator1.next();
            if(map$Entry0 == null && object2 != null || map$Entry0 != null && !map$Entry0.equals(object2)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return !iterator0.hasNext() && !iterator1.hasNext();
    }

    @Override
    public int hashCode() {
        int v = 0;
        for(Object object0: this) {
            v += ((Map.Entry)object0).hashCode();
        }
        return v;
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0 = new b(this.b, this.c, 0);
        this.d.put(iterator0, Boolean.FALSE);
        return iterator0;
    }

    public d iteratorWithAdditions() {
        d d0 = new d(this);
        this.d.put(d0, Boolean.FALSE);
        return d0;
    }

    public Map.Entry newest() {
        return this.c;
    }

    public Object putIfAbsent(Object object0, Object object1) {
        c c0 = this.a(object0);
        if(c0 != null) {
            return c0.c;
        }
        c c1 = new c(object0, object1);
        ++this.e;
        c c2 = this.c;
        if(c2 == null) {
            this.b = c1;
            this.c = c1;
            return null;
        }
        c2.d = c1;
        c1.e = c2;
        this.c = c1;
        return null;
    }

    public Object remove(Object object0) {
        c c0 = this.a(object0);
        if(c0 == null) {
            return null;
        }
        --this.e;
        WeakHashMap weakHashMap0 = this.d;
        if(!weakHashMap0.isEmpty()) {
            for(Object object1: weakHashMap0.keySet()) {
                ((f)object1).supportRemove(c0);
            }
        }
        c c1 = c0.e;
        if(c1 == null) {
            this.b = c0.d;
        }
        else {
            c1.d = c0.d;
        }
        c c2 = c0.d;
        if(c2 == null) {
            this.c = c1;
        }
        else {
            c2.e = c1;
        }
        c0.d = null;
        c0.e = null;
        return c0.c;
    }

    public int size() {
        return this.e;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("[");
        Iterator iterator0 = this.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            stringBuilder0.append(((Map.Entry)object0).toString());
            if(iterator0.hasNext()) {
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

