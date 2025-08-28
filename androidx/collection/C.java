package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class c implements Set {
    public final f b;

    public c(f f0) {
        super();
        this.b = f0;
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.b.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 instanceof Set) {
            Set set0 = (Set)object0;
            try {
                return this.size() == set0.size() && this.containsAll(set0);
            }
            catch(NullPointerException | ClassCastException unused_ex) {
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
        f f0 = this.b;
        int v = f0.size() - 1;
        int v1 = 0;
        while(v >= 0) {
            Object object0 = f0.keyAt(v);
            v1 += (object0 == null ? 0 : object0.hashCode());
            --v;
        }
        return v1;
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new b(this.b, 0);
    }

    @Override
    public boolean remove(Object object0) {
        f f0 = this.b;
        int v = f0.indexOfKey(object0);
        if(v >= 0) {
            f0.removeAt(v);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        return this.b.removeAll(collection0);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        return this.b.retainAll(collection0);
    }

    @Override
    public int size() {
        return this.b.size();
    }

    @Override
    public Object[] toArray() {
        f f0 = this.b;
        int v = f0.size();
        Object[] arr_object = new Object[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = f0.keyAt(v1);
        }
        return arr_object;
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        int v = this.size();
        if(arr_object.length < v) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = this.b.keyAt(v1);
        }
        if(arr_object.length > v) {
            arr_object[v] = null;
        }
        return arr_object;
    }
}

