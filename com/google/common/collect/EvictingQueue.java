package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

public final class EvictingQueue extends x1 implements Serializable {
    private final Queue delegate;
    final int maxSize;
    private static final long serialVersionUID;

    private EvictingQueue(int v) {
        super();
        j0.checkArgument(v >= 0, "maxSize (%s) must >= 0", v);
        this.delegate = new ArrayDeque(v);
        this.maxSize = v;
    }

    @Override  // com.google.common.collect.n1
    public boolean add(Object object0) {
        j0.checkNotNull(object0);
        if(this.maxSize == 0) {
            return true;
        }
        if(this.size() == this.maxSize) {
            this.delegate.remove();
        }
        this.delegate.add(object0);
        return true;
    }

    @Override  // com.google.common.collect.n1
    public boolean addAll(Collection collection0) {
        int v = collection0.size();
        if(v >= this.maxSize) {
            this.clear();
            return D2.addAll(this, D2.skip(collection0, v - this.maxSize));
        }
        return this.standardAddAll(collection0);
    }

    public static EvictingQueue create(int v) {
        return new EvictingQueue(v);
    }

    @Override  // com.google.common.collect.n1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.n1
    public Collection delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.x1
    public Queue delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.x1
    public boolean offer(Object object0) {
        return this.add(object0);
    }

    public int remainingCapacity() {
        return this.maxSize - this.size();
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray() {
        return super.toArray();
    }
}

