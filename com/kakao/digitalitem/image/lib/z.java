package com.kakao.digitalitem.image.lib;

import androidx.collection.K;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class z extends K {
    public z(int v) {
        super(v);
    }

    @Override  // androidx.collection.K
    public final Object a(Object object0) {
        A a0 = (A)object0;
        return new ConcurrentHashMap();
    }

    @Override  // androidx.collection.K
    public final void entryRemoved(boolean z, Object object0, Object object1, Object object2) {
        super.entryRemoved(z, ((A)object0), ((ConcurrentMap)object1), ((ConcurrentMap)object2));
        ((ConcurrentMap)object1).clear();
    }

    @Override  // androidx.collection.K
    public final int sizeOf(Object object0, Object object1) {
        ConcurrentMap concurrentMap0 = (ConcurrentMap)object1;
        return ((A)object0).getHeight() * ((A)object0).getWidth();
    }
}

