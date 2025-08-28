package com.google.common.collect;

import com.google.common.base.z;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

final class LexicographicalOrdering extends H5 implements Serializable {
    final Comparator elementOrder;
    private static final long serialVersionUID;

    public LexicographicalOrdering(Comparator comparator0) {
        super();
        this.elementOrder = comparator0;
    }

    public int compare(Iterable iterable0, Iterable iterable1) {
        Iterator iterator0 = iterable0.iterator();
        Iterator iterator1 = iterable1.iterator();
        while(iterator0.hasNext()) {
            if(!iterator1.hasNext()) {
                return 1;
            }
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            int v = this.elementOrder.compare(object0, object1);
            if(v != 0) {
                return v;
            }
            if(false) {
                break;
            }
        }
        return iterator1.hasNext() ? -1 : 0;
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return this.compare(((Iterable)object0), ((Iterable)object1));
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof LexicographicalOrdering ? this.elementOrder.equals(((LexicographicalOrdering)object0).elementOrder) : false;
    }

    @Override
    public int hashCode() {
        return this.elementOrder.hashCode() ^ 0x7BB78CF5;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.elementOrder);
        return z.k(s.length() + 18, s, ".lexicographical()");
    }
}

