package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public class h0 extends AbstractCollection {
    public final Collection b;
    public final k0 c;

    public h0(Collection collection0, k0 k00) {
        super();
        this.b = collection0;
        this.c = k00;
    }

    @Override
    public boolean add(Object object0) {
        j0.checkArgument(this.c.apply(object0));
        return this.b.add(object0);
    }

    @Override
    public boolean addAll(Collection collection0) {
        for(Object object0: collection0) {
            j0.checkArgument(this.c.apply(object0));
        }
        return this.b.addAll(collection0);
    }

    @Override
    public void clear() {
        D2.removeIf(this.b, this.c);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean contains(Object object0) {
        return n0.c(object0, this.b) ? this.c.apply(object0) : false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return n0.b(this, collection0);
    }

    @Override
    public boolean isEmpty() {
        return !D2.any(this.b, this.c);
    }

    @Override
    public Iterator iterator() {
        return S2.filter(this.b.iterator(), this.c);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean remove(Object object0) {
        return this.contains(object0) && this.b.remove(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        boolean z = false;
        Iterator iterator0 = this.b.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(this.c.apply(object0) && collection0.contains(object0)) {
                iterator0.remove();
                z = true;
            }
        }
        return z;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        boolean z = false;
        Iterator iterator0 = this.b.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(this.c.apply(object0) && !collection0.contains(object0)) {
                iterator0.remove();
                z = true;
            }
        }
        return z;
    }

    @Override
    public int size() {
        int v = 0;
        for(Object object0: this.b) {
            if(this.c.apply(object0)) {
                ++v;
            }
        }
        return v;
    }

    @Override
    public Object[] toArray() {
        return p3.newArrayList(this.iterator()).toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return p3.newArrayList(this.iterator()).toArray(arr_object);
    }
}

