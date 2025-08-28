package com.google.common.collect;

import java.util.Collection;

public class u4 extends E4 {
    public final v4 c;

    public u4(v4 v40) {
        this.c = v40;
        super(v40);
    }

    @Override  // com.google.common.collect.E4
    public boolean remove(Object object0) {
        v4 v40 = this.c;
        if(v40.containsKey(object0)) {
            v40.e.remove(object0);
            return true;
        }
        return false;
    }

    @Override  // com.google.common.collect.h6
    public boolean removeAll(Collection collection0) {
        return v4.c(this.c.e, this.c.f, collection0);
    }

    @Override  // com.google.common.collect.h6
    public boolean retainAll(Collection collection0) {
        return v4.d(this.c.e, this.c.f, collection0);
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

