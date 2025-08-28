package com.google.common.graph;

import com.bumptech.glide.h;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

public final class g extends h {
    public final HashSet b;

    public g(HashSet hashSet0) {
        super();
        this.b = hashSet0;
    }

    @Override  // com.bumptech.glide.h
    public final Object j0(ArrayDeque arrayDeque0) {
        Iterator iterator0 = (Iterator)arrayDeque0.getFirst();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Objects.requireNonNull(object0);
            if(this.b.add(object0)) {
                return object0;
            }
            if(false) {
                break;
            }
        }
        arrayDeque0.removeFirst();
        return null;
    }
}

