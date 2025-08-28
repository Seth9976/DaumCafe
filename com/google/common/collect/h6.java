package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;

public final class H6 extends R4 {
    public final I6 c;

    public H6(I6 i60) {
        this.c = i60;
        super(i60);
    }

    @Override  // com.google.common.collect.R4
    public boolean remove(Object object0) {
        I6 i60 = this.c;
        for(Object object1: i60.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object1;
            if(((Map)map$Entry0.getValue()).equals(object0)) {
                Object object2 = map$Entry0.getKey();
                StandardTable.access$900(i60.e, object2);
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override  // com.google.common.collect.R4
    public boolean removeAll(Collection collection0) {
        j0.checkNotNull(collection0);
        I6 i60 = this.c;
        boolean z = false;
        for(Object object0: p3.newArrayList(i60.e.columnKeySet().iterator())) {
            if(collection0.contains(i60.e.column(object0))) {
                StandardTable.access$900(i60.e, object0);
                z = true;
            }
        }
        return z;
    }

    @Override  // com.google.common.collect.R4
    public boolean retainAll(Collection collection0) {
        j0.checkNotNull(collection0);
        I6 i60 = this.c;
        boolean z = false;
        for(Object object0: p3.newArrayList(i60.e.columnKeySet().iterator())) {
            if(!collection0.contains(i60.e.column(object0))) {
                StandardTable.access$900(i60.e, object0);
                z = true;
            }
        }
        return z;
    }
}

