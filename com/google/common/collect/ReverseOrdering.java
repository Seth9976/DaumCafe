package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.z;
import java.io.Serializable;
import java.util.Iterator;

final class ReverseOrdering extends H5 implements Serializable {
    final H5 forwardOrder;
    private static final long serialVersionUID;

    public ReverseOrdering(H5 h50) {
        super();
        this.forwardOrder = (H5)j0.checkNotNull(h50);
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return this.forwardOrder.compare(object1, object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof ReverseOrdering ? this.forwardOrder.equals(((ReverseOrdering)object0).forwardOrder) : false;
    }

    @Override
    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    @Override  // com.google.common.collect.H5
    public Object max(Iterable iterable0) {
        return this.forwardOrder.min(iterable0);
    }

    @Override  // com.google.common.collect.H5
    public Object max(Object object0, Object object1) {
        return this.forwardOrder.min(object0, object1);
    }

    @Override  // com.google.common.collect.H5
    public Object max(Object object0, Object object1, Object object2, Object[] arr_object) {
        return this.forwardOrder.min(object0, object1, object2, arr_object);
    }

    @Override  // com.google.common.collect.H5
    public Object max(Iterator iterator0) {
        return this.forwardOrder.min(iterator0);
    }

    @Override  // com.google.common.collect.H5
    public Object min(Iterable iterable0) {
        return this.forwardOrder.max(iterable0);
    }

    @Override  // com.google.common.collect.H5
    public Object min(Object object0, Object object1) {
        return this.forwardOrder.max(object0, object1);
    }

    @Override  // com.google.common.collect.H5
    public Object min(Object object0, Object object1, Object object2, Object[] arr_object) {
        return this.forwardOrder.max(object0, object1, object2, arr_object);
    }

    @Override  // com.google.common.collect.H5
    public Object min(Iterator iterator0) {
        return this.forwardOrder.max(iterator0);
    }

    @Override  // com.google.common.collect.H5
    public H5 reverse() {
        return this.forwardOrder;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.forwardOrder);
        return z.k(s.length() + 10, s, ".reverse()");
    }
}

