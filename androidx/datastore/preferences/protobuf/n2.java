package androidx.datastore.preferences.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

public class n2 extends AbstractSet {
    public final o2 b;

    public n2(o2 o20) {
        this.b = o20;
        super();
    }

    @Override
    public boolean add(Object object0) {
        return this.add(((Map.Entry)object0));
    }

    public boolean add(Map.Entry map$Entry0) {
        if(!this.contains(map$Entry0)) {
            Comparable comparable0 = (Comparable)map$Entry0.getKey();
            Object object0 = map$Entry0.getValue();
            this.b.put(comparable0, object0);
            return true;
        }
        return false;
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        Object object1 = ((Map.Entry)object0).getKey();
        Object object2 = this.b.get(object1);
        Object object3 = ((Map.Entry)object0).getValue();
        return object2 == object3 || object2 != null && object2.equals(object3);
    }

    @Override
    public Iterator iterator() {
        return new m2(this.b);
    }

    @Override
    public boolean remove(Object object0) {
        if(this.contains(((Map.Entry)object0))) {
            Object object1 = ((Map.Entry)object0).getKey();
            this.b.remove(object1);
            return true;
        }
        return false;
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

