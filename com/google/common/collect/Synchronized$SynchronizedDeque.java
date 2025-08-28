package com.google.common.collect;

import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

final class Synchronized.SynchronizedDeque extends Synchronized.SynchronizedQueue implements Deque {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedDeque(Deque deque0, Object object0) {
        super(deque0, object0);
    }

    @Override
    public void addFirst(Object object0) {
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            this.delegate().addFirst(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
    }

    @Override
    public void addLast(Object object0) {
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            this.delegate().addLast(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedQueue
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedQueue
    public Collection delegate() {
        return this.delegate();
    }

    public Deque delegate() {
        return (Deque)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedQueue
    public Queue delegate() {
        return this.delegate();
    }

    @Override
    public Iterator descendingIterator() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().descendingIterator();
    }

    @Override
    public Object getFirst() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().getFirst();
    }

    @Override
    public Object getLast() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().getLast();
    }

    @Override
    public boolean offerFirst(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().offerFirst(object0);
    }

    @Override
    public boolean offerLast(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().offerLast(object0);
    }

    @Override
    public Object peekFirst() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().peekFirst();
    }

    @Override
    public Object peekLast() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().peekLast();
    }

    @Override
    public Object pollFirst() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().pollFirst();
    }

    @Override
    public Object pollLast() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().pollLast();
    }

    @Override
    public Object pop() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().pop();
    }

    @Override
    public void push(Object object0) {
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            this.delegate().push(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
    }

    @Override
    public Object removeFirst() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeFirst();
    }

    @Override
    public boolean removeFirstOccurrence(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeFirstOccurrence(object0);
    }

    @Override
    public Object removeLast() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeLast();
    }

    @Override
    public boolean removeLastOccurrence(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeLastOccurrence(object0);
    }
}

