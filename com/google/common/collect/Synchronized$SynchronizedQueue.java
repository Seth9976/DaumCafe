package com.google.common.collect;

import java.util.Collection;
import java.util.Queue;

class Synchronized.SynchronizedQueue extends Synchronized.SynchronizedCollection implements Queue {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedQueue(Queue queue0, Object object0) {
        super(queue0, object0, null);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Collection delegate() {
        return this.delegate();
    }

    public Queue delegate() {
        return (Queue)super.delegate();
    }

    @Override
    public Object element() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().element();
    }

    @Override
    public boolean offer(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().offer(object0);
    }

    @Override
    public Object peek() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().peek();
    }

    @Override
    public Object poll() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().poll();
    }

    @Override
    public Object remove() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove();
    }
}

