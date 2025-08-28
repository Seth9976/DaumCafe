package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

public final class e implements Collection {
    public final f b;

    public e(f f0) {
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
        return this.b.__restricted$indexOfValue(object0) >= 0;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        for(Object object0: collection0) {
            if(!this.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new b(this.b, 1);
    }

    @Override
    public boolean remove(Object object0) {
        f f0 = this.b;
        int v = f0.__restricted$indexOfValue(object0);
        if(v >= 0) {
            f0.removeAt(v);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        f f0 = this.b;
        int v = f0.size();
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            if(collection0.contains(f0.valueAt(v1))) {
                f0.removeAt(v1);
                --v1;
                --v;
                z = true;
            }
        }
        return z;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        f f0 = this.b;
        int v = f0.size();
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            if(!collection0.contains(f0.valueAt(v1))) {
                f0.removeAt(v1);
                --v1;
                --v;
                z = true;
            }
        }
        return z;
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
            arr_object[v1] = f0.valueAt(v1);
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
            arr_object[v1] = this.b.valueAt(v1);
        }
        if(arr_object.length > v) {
            arr_object[v] = null;
        }
        return arr_object;
    }
}

