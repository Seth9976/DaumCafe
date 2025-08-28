package com.google.common.reflect;

import com.google.common.collect.H5;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.T4;
import java.util.HashMap;

public abstract class w {
    public static final t a;
    public static final t b;

    static {
        w.a = new t(0);
        w.b = new t(1);
    }

    public final int a(Object object0, HashMap hashMap0) {
        Integer integer0 = (Integer)hashMap0.get(object0);
        if(integer0 != null) {
            return (int)integer0;
        }
        int v = this.d(object0).isInterface();
        for(Object object1: this.c(object0)) {
            v = Math.max(v, this.a(object1, hashMap0));
        }
        Object object2 = this.e(object0);
        if(object2 != null) {
            v = Math.max(v, this.a(object2, hashMap0));
        }
        hashMap0.put(object0, ((int)(v + 1)));
        return v + 1;
    }

    public ImmutableList b(ImmutableCollection immutableCollection0) {
        HashMap hashMap0 = T4.newHashMap();
        for(Object object0: immutableCollection0) {
            this.a(object0, hashMap0);
        }
        return new v(H5.natural().reverse(), hashMap0).immutableSortedCopy(hashMap0.keySet());
    }

    public abstract Iterable c(Object arg1);

    public abstract Class d(Object arg1);

    public abstract Object e(Object arg1);
}

