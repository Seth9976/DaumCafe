package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

public final class FlowableGroupBy.GroupBySubscriber extends BasicIntQueueSubscription implements o {
    static final Object NULL_KEY = null;
    final int bufferSize;
    final AtomicBoolean cancelled;
    final boolean delayError;
    boolean done;
    final c downstream;
    Throwable error;
    final Queue evictedGroups;
    volatile boolean finished;
    final AtomicInteger groupCount;
    final Map groups;
    final A7.o keySelector;
    boolean outputFused;
    final b queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xCCD08E47B9F8DD32L;
    d upstream;
    final A7.o valueSelector;

    static {
        FlowableGroupBy.GroupBySubscriber.NULL_KEY = new Object();
    }

    public FlowableGroupBy.GroupBySubscriber(c c0, A7.o o0, A7.o o1, int v, boolean z, Map map0, Queue queue0) {
        super();
        this.cancelled = new AtomicBoolean();
        this.requested = new AtomicLong();
        this.groupCount = new AtomicInteger(1);
        this.downstream = c0;
        this.keySelector = o0;
        this.valueSelector = o1;
        this.bufferSize = v;
        this.delayError = z;
        this.groups = map0;
        this.evictedGroups = queue0;
        this.queue = new b(v);
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        if(this.cancelled.compareAndSet(false, true)) {
            this.completeEvictions();
            if(this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    public void cancel(Object object0) {
        if(object0 == null) {
            object0 = FlowableGroupBy.GroupBySubscriber.NULL_KEY;
        }
        this.groups.remove(object0);
        if(this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            if(!this.outputFused && this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, b b0) {
        if(this.cancelled.get()) {
            b0.clear();
            return true;
        }
        if(this.delayError) {
            if(z && z1) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return true;
                }
                c0.onComplete();
                return true;
            }
        }
        else if(z) {
            Throwable throwable1 = this.error;
            if(throwable1 != null) {
                b0.clear();
                c0.onError(throwable1);
                return true;
            }
            if(z1) {
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.queue.clear();
    }

    private void completeEvictions() {
        if(this.evictedGroups != null) {
            int v = 0;
            h1 h10;
            while((h10 = (h1)this.evictedGroups.poll()) != null) {
                h10.onComplete();
                ++v;
            }
            if(v != 0) {
                this.groupCount.addAndGet(-v);
            }
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        if(this.outputFused) {
            this.drainFused();
            return;
        }
        this.drainNormal();
    }

    public void drainFused() {
        b b0 = this.queue;
        c c0 = this.downstream;
        int v = 1;
        do {
            if(this.cancelled.get()) {
                return;
            }
            boolean z = this.finished;
            if(z && !this.delayError) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    b0.clear();
                    c0.onError(throwable0);
                    return;
                }
            }
            c0.onNext(null);
            if(z) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    c0.onError(throwable1);
                    return;
                }
                c0.onComplete();
                return;
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public void drainNormal() {
        b b0 = this.queue;
        c c0 = this.downstream;
        int v = 1;
        do {
            long v1 = this.requested.get();
            long v2 = 0L;
            int v3;
            while((v3 = Long.compare(v2, v1)) != 0) {
                boolean z = this.finished;
                z7.b b1 = (z7.b)b0.poll();
                if(this.checkTerminated(z, b1 == null, c0, b0)) {
                    return;
                }
                if(b1 == null) {
                    break;
                }
                c0.onNext(b1);
                ++v2;
            }
            if(v3 == 0 && this.checkTerminated(this.finished, b0.isEmpty(), c0, b0)) {
                return;
            }
            if(v2 != 0L) {
                if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.addAndGet(-v2);
                }
                this.upstream.request(v2);
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.done) {
            for(Object object0: this.groups.values()) {
                ((h1)object0).onComplete();
            }
            this.groups.clear();
            Queue queue0 = this.evictedGroups;
            if(queue0 != null) {
                queue0.clear();
            }
            this.done = true;
            this.finished = true;
            this.drain();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        for(Object object0: this.groups.values()) {
            ((h1)object0).onError(throwable0);
        }
        this.groups.clear();
        Queue queue0 = this.evictedGroups;
        if(queue0 != null) {
            queue0.clear();
        }
        this.error = throwable0;
        this.finished = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Object object3;
        boolean z;
        Object object1;
        b b0;
        if(this.done) {
            return;
        }
        try {
            b0 = this.queue;
            object1 = this.keySelector.apply(object0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        Object object2 = object1 == null ? FlowableGroupBy.GroupBySubscriber.NULL_KEY : object1;
        h1 h10 = (h1)this.groups.get(object2);
        if(h10 == null) {
            if(this.cancelled.get()) {
                return;
            }
            h10 = h1.createWith(object1, this.bufferSize, this, this.delayError);
            this.groups.put(object2, h10);
            this.groupCount.getAndIncrement();
            z = true;
        }
        else {
            z = false;
        }
        try {
            object3 = N.requireNonNull(this.valueSelector.apply(object0), "The valueSelector returned null");
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            this.upstream.cancel();
            this.onError(throwable1);
            return;
        }
        h10.onNext(object3);
        this.completeEvictions();
        if(z) {
            b0.offer(h10);
            this.drain();
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(((long)this.bufferSize));
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        return this.poll();
    }

    public z7.b poll() {
        return (z7.b)this.queue.poll();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        if((v & 2) != 0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }
}

