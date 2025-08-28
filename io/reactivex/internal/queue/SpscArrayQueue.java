package io.reactivex.internal.queue;

import C7.n;
import io.reactivex.internal.util.m;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscArrayQueue extends AtomicReferenceArray implements n {
    private static final Integer MAX_LOOK_AHEAD_STEP = null;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;
    private static final long serialVersionUID = 0xEE018F45006504BFL;

    static {
        SpscArrayQueue.MAX_LOOK_AHEAD_STEP = 0x1000;
    }

    public SpscArrayQueue(int v) {
        super(m.roundToPowerOfTwo(v));
        this.mask = this.length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(v / 4, ((int)SpscArrayQueue.MAX_LOOK_AHEAD_STEP));
    }

    public int calcElementOffset(long v) {
        return ((int)v) & this.mask;
    }

    public int calcElementOffset(long v, int v1) {
        return ((int)v) & v1;
    }

    @Override  // C7.n
    public void clear() {
        while(true) {
            if(this.poll() != null) {
            }
            else if(this.isEmpty()) {
                break;
            }
        }
    }

    @Override  // C7.n
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }

    public Object lvElement(int v) {
        return this.get(v);
    }

    @Override  // C7.n
    public boolean offer(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int v = this.mask;
        long v1 = this.producerIndex.get();
        int v2 = this.calcElementOffset(v1, v);
        if(v1 >= this.producerLookAhead) {
            long v3 = ((long)this.lookAheadStep) + v1;
            if(this.lvElement(this.calcElementOffset(v3, v)) == null) {
                this.producerLookAhead = v3;
            }
            else if(this.lvElement(v2) != null) {
                return false;
            }
        }
        this.soElement(v2, object0);
        this.soProducerIndex(v1 + 1L);
        return true;
    }

    // 去混淆评级： 低(20)
    @Override  // C7.n
    public boolean offer(Object object0, Object object1) {
        return this.offer(object0) && this.offer(object1);
    }

    @Override  // C7.n
    public Object poll() {
        long v = this.consumerIndex.get();
        int v1 = this.calcElementOffset(v);
        Object object0 = this.lvElement(v1);
        if(object0 == null) {
            return null;
        }
        this.soConsumerIndex(v + 1L);
        this.soElement(v1, null);
        return object0;
    }

    public void soConsumerIndex(long v) {
        this.consumerIndex.lazySet(v);
    }

    public void soElement(int v, Object object0) {
        this.lazySet(v, object0);
    }

    public void soProducerIndex(long v) {
        this.producerIndex.lazySet(v);
    }
}

