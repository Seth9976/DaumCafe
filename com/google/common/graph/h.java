package com.google.common.graph;

import com.google.common.base.j0;
import java.util.ArrayDeque;
import java.util.Iterator;

public final class h extends com.bumptech.glide.h {
    @Override  // com.bumptech.glide.h
    public final Object j0(ArrayDeque arrayDeque0) {
        Iterator iterator0 = (Iterator)arrayDeque0.getFirst();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            return j0.checkNotNull(object0);
        }
        arrayDeque0.removeFirst();
        return null;
    }
}

