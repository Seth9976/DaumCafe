package androidx.collection;

import V7.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class b0 implements d, List {
    public final List b;
    public final int c;
    public int d;

    public b0(List list0, int v, int v1) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.b = list0;
        this.c = v;
        this.d = v1;
    }

    @Override
    public void add(int v, Object object0) {
        this.b.add(v + this.c, object0);
        ++this.d;
    }

    @Override
    public boolean add(Object object0) {
        int v = this.d;
        this.d = v + 1;
        this.b.add(v, object0);
        return true;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.b.addAll(v + this.c, collection0);
        this.d = collection0.size() + this.d;
        return collection0.size() > 0;
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.b.addAll(this.d, collection0);
        this.d = collection0.size() + this.d;
        return collection0.size() > 0;
    }

    @Override
    public void clear() {
        int v = this.d - 1;
        int v1 = this.c;
        if(v1 <= v) {
            while(true) {
                this.b.remove(v);
                if(v == v1) {
                    break;
                }
                --v;
            }
        }
        this.d = v1;
    }

    @Override
    public boolean contains(Object object0) {
        int v = this.d;
        for(int v1 = this.c; v1 < v; ++v1) {
            if(A.areEqual(this.b.get(v1), object0)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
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
    public Object get(int v) {
        s0.access$checkIndex(this, v);
        return this.b.get(v + this.c);
    }

    public int getSize() {
        return this.d - this.c;
    }

    @Override
    public int indexOf(Object object0) {
        int v = this.d;
        int v1 = this.c;
        for(int v2 = v1; v2 < v; ++v2) {
            if(A.areEqual(this.b.get(v2), object0)) {
                return v2 - v1;
            }
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return this.d == this.c;
    }

    @Override
    public Iterator iterator() {
        return new Z(this, 0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        int v = this.d - 1;
        int v1 = this.c;
        if(v1 <= v) {
            while(true) {
                if(A.areEqual(this.b.get(v), object0)) {
                    return v - v1;
                }
                if(v == v1) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    @Override
    public ListIterator listIterator() {
        return new Z(this, 0);
    }

    @Override
    public ListIterator listIterator(int v) {
        return new Z(this, v);
    }

    @Override
    public final Object remove(int v) {
        return this.removeAt(v);
    }

    @Override
    public boolean remove(Object object0) {
        int v = this.d;
        for(int v1 = this.c; v1 < v; ++v1) {
            List list0 = this.b;
            if(A.areEqual(list0.get(v1), object0)) {
                list0.remove(v1);
                --this.d;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        int v = this.d;
        for(Object object0: collection0) {
            this.remove(object0);
        }
        return v != this.d;
    }

    public Object removeAt(int v) {
        s0.access$checkIndex(this, v);
        Object object0 = this.b.remove(v + this.c);
        --this.d;
        return object0;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        int v = this.d;
        int v1 = v - 1;
        int v2 = this.c;
        if(v2 <= v1) {
            while(true) {
                List list0 = this.b;
                if(!collection0.contains(list0.get(v1))) {
                    list0.remove(v1);
                    --this.d;
                }
                if(v1 == v2) {
                    break;
                }
                --v1;
            }
        }
        return v != this.d;
    }

    @Override
    public Object set(int v, Object object0) {
        s0.access$checkIndex(this, v);
        return this.b.set(v + this.c, object0);
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public List subList(int v, int v1) {
        s0.access$checkSubIndex(this, v, v1);
        return new b0(this, v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return r.toArray(this, arr_object);
    }
}

