package com.google.common.graph;

import com.bumptech.glide.h;
import com.google.common.base.j0;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.x7;

public abstract class k {
    public k() {
        super();
        if(j0.checkNotNull(null) != null) {
            throw new ClassCastException();
        }
    }

    public abstract h a();

    public static ImmutableSet b(Iterable iterable0) {
        ImmutableSet immutableSet0 = ImmutableSet.copyOf(iterable0);
        x7 x70 = immutableSet0.iterator();
        if(!x70.hasNext()) {
            return immutableSet0;
        }
        x70.next();
        throw null;
    }

    public final Iterable breadthFirst(Iterable iterable0) {
        return new d(this, k.b(iterable0));
    }

    public final Iterable breadthFirst(Object object0) {
        return this.breadthFirst(ImmutableSet.of(object0));
    }

    public final Iterable depthFirstPostOrder(Iterable iterable0) {
        return new f(this, k.b(iterable0));
    }

    public final Iterable depthFirstPostOrder(Object object0) {
        return this.depthFirstPostOrder(ImmutableSet.of(object0));
    }

    public final Iterable depthFirstPreOrder(Iterable iterable0) {
        return new e(this, k.b(iterable0));
    }

    public final Iterable depthFirstPreOrder(Object object0) {
        return this.depthFirstPreOrder(ImmutableSet.of(object0));
    }

    public static k forGraph(a a0) {
        return new b();  // 初始化器: Lcom/google/common/graph/k;-><init>()V
    }

    public static k forTree(a a0) {
        return new c();  // 初始化器: Lcom/google/common/graph/k;-><init>()V
    }
}

