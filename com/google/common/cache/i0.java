package com.google.common.cache;

import java.util.AbstractQueue;
import java.util.Iterator;

public final class i0 extends AbstractQueue {
    public final h0 b;

    public i0() {
        super();
        h0 h00 = new h0();  // 初始化器: Ljava/lang/Object;-><init>()V
        h00.b = h00;
        h00.c = h00;
        this.b = h00;
    }

    @Override
    public void clear() {
        h0 h00 = this.b;
        for(p0 p00 = h00.getNextInWriteQueue(); p00 != h00; p00 = p01) {
            p0 p01 = p00.getNextInWriteQueue();
            p00.setNextInWriteQueue(LocalCache.NullEntry.INSTANCE);
            p00.setPreviousInWriteQueue(LocalCache.NullEntry.INSTANCE);
        }
        h00.setNextInWriteQueue(h00);
        h00.setPreviousInWriteQueue(h00);
    }

    @Override
    public boolean contains(Object object0) {
        return ((p0)object0).getNextInWriteQueue() != LocalCache.NullEntry.INSTANCE;
    }

    @Override
    public boolean isEmpty() {
        return this.b.getNextInWriteQueue() == this.b;
    }

    @Override
    public Iterator iterator() {
        return new E(this, this.peek(), 1);
    }

    public boolean offer(p0 p00) {
        p0 p01 = p00.getPreviousInWriteQueue();
        p0 p02 = p00.getNextInWriteQueue();
        p01.setNextInWriteQueue(p02);
        p02.setPreviousInWriteQueue(p01);
        p0 p03 = this.b.getPreviousInWriteQueue();
        p03.setNextInWriteQueue(p00);
        p00.setPreviousInWriteQueue(p03);
        p00.setNextInWriteQueue(this.b);
        this.b.setPreviousInWriteQueue(p00);
        return true;
    }

    @Override
    public boolean offer(Object object0) {
        return this.offer(((p0)object0));
    }

    public p0 peek() {
        p0 p00 = this.b.getNextInWriteQueue();
        return p00 == this.b ? null : p00;
    }

    @Override
    public Object peek() {
        return this.peek();
    }

    public p0 poll() {
        p0 p00 = this.b.getNextInWriteQueue();
        if(p00 == this.b) {
            return null;
        }
        this.remove(p00);
        return p00;
    }

    @Override
    public Object poll() {
        return this.poll();
    }

    @Override
    public boolean remove(Object object0) {
        p0 p00 = ((p0)object0).getPreviousInWriteQueue();
        p0 p01 = ((p0)object0).getNextInWriteQueue();
        p00.setNextInWriteQueue(p01);
        p01.setPreviousInWriteQueue(p00);
        ((p0)object0).setNextInWriteQueue(LocalCache.NullEntry.INSTANCE);
        ((p0)object0).setPreviousInWriteQueue(LocalCache.NullEntry.INSTANCE);
        return p01 != LocalCache.NullEntry.INSTANCE;
    }

    @Override
    public int size() {
        h0 h00 = this.b;
        p0 p00 = h00.getNextInWriteQueue();
        int v = 0;
        while(p00 != h00) {
            ++v;
            p00 = p00.getNextInWriteQueue();
        }
        return v;
    }
}

