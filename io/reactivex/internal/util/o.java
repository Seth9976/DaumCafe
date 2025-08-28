package io.reactivex.internal.util;

import A7.e;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscribers.h;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.H;

public abstract class o {
    public static boolean a(long v, c c0, Queue queue0, AtomicLong atomicLong0, e e0) {
        boolean z1;
        boolean z;
        long v1 = v & 0x8000000000000000L;
        while(true) {
            if(Long.compare(v1, v) == 0) {
                try {
                    z1 = e0.getAsBoolean();
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                    z1 = true;
                }
                if(z1) {
                    return true;
                }
                if(queue0.isEmpty()) {
                    c0.onComplete();
                    return true;
                }
                long v2 = atomicLong0.get();
                if(v2 == v1) {
                    long v3 = atomicLong0.addAndGet(-(v1 & 0x7FFFFFFFFFFFFFFFL));
                    if((0x7FFFFFFFFFFFFFFFL & v3) == 0L) {
                        return false;
                    }
                    v = v3;
                    v1 = v3 & 0x8000000000000000L;
                }
                else {
                    v = v2;
                }
            }
            else {
                try {
                    z = e0.getAsBoolean();
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    z = true;
                }
                if(z) {
                    return true;
                }
                Object object0 = queue0.poll();
                if(object0 == null) {
                    c0.onComplete();
                    return true;
                }
                c0.onNext(object0);
                ++v1;
            }
        }
    }

    public static boolean checkTerminated(boolean z, boolean z1, c c0, boolean z2, C7.o o0, n n0) {
        if(((h)n0).cancelled()) {
            o0.clear();
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = ((h)n0).error();
                if(throwable1 != null) {
                    o0.clear();
                    c0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    c0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                Throwable throwable0 = ((h)n0).error();
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return true;
                }
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    public static boolean checkTerminated(boolean z, boolean z1, H h0, boolean z2, C7.o o0, b b0, k k0) {
        if(((io.reactivex.internal.observers.k)k0).cancelled()) {
            o0.clear();
            b0.dispose();
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = ((io.reactivex.internal.observers.k)k0).error();
                if(throwable1 != null) {
                    o0.clear();
                    if(b0 != null) {
                        b0.dispose();
                    }
                    h0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    if(b0 != null) {
                        b0.dispose();
                    }
                    h0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                if(b0 != null) {
                    b0.dispose();
                }
                Throwable throwable0 = ((io.reactivex.internal.observers.k)k0).error();
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return true;
                }
                h0.onComplete();
                return true;
            }
        }
        return false;
    }

    public static C7.o createQueue(int v) {
        return v < 0 ? new io.reactivex.internal.queue.b(-v) : new SpscArrayQueue(v);
    }

    public static void drainLoop(C7.n n0, H h0, boolean z, b b0, k k0) {
        int v = 1;
        do {
            if(o.checkTerminated(((io.reactivex.internal.observers.k)k0).done(), n0.isEmpty(), h0, z, n0, b0, ((io.reactivex.internal.observers.k)k0))) {
                return;
            }
            while(true) {
                boolean z1 = ((io.reactivex.internal.observers.k)k0).done();
                Object object0 = n0.poll();
                if(o.checkTerminated(z1, object0 == null, h0, z, n0, b0, ((io.reactivex.internal.observers.k)k0))) {
                    return;
                }
                if(object0 == null) {
                    break;
                }
                ((io.reactivex.internal.observers.k)k0).accept(h0, object0);
            }
            v = ((io.reactivex.internal.observers.k)k0).leave(-v);
        }
        while(v != 0);
    }

    public static void drainMaxLoop(C7.n n0, c c0, boolean z, b b0, n n1) {
        int v = 1;
        while(true) {
            boolean z1 = ((h)n1).done();
            Object object0 = n0.poll();
            if(o.checkTerminated(z1, object0 == null, c0, z, n0, ((h)n1))) {
                if(b0 != null) {
                    b0.dispose();
                }
                return;
            }
            if(object0 == null) {
                v = ((h)n1).leave(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            long v1 = ((h)n1).requested();
            if(v1 == 0L) {
                break;
            }
            if(((h)n1).accept(c0, object0) && v1 != 0x7FFFFFFFFFFFFFFFL) {
                ((h)n1).produced(1L);
            }
        }
        n0.clear();
        if(b0 != null) {
            b0.dispose();
        }
        c0.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
    }

    public static void postComplete(c c0, Queue queue0, AtomicLong atomicLong0, e e0) {
        long v;
        if(queue0.isEmpty()) {
            c0.onComplete();
            return;
        }
        if(o.a(atomicLong0.get(), c0, queue0, atomicLong0, e0)) {
            return;
        }
        do {
            v = atomicLong0.get();
            if((v & 0x8000000000000000L) != 0L) {
                return;
            }
        }
        while(!atomicLong0.compareAndSet(v, v | 0x8000000000000000L));
        if(v != 0L) {
            o.a(v | 0x8000000000000000L, c0, queue0, atomicLong0, e0);
        }
    }

    public static boolean postCompleteRequest(long v, c c0, Queue queue0, AtomicLong atomicLong0, e e0) {
        do {
            long v1 = atomicLong0.get();
        }
        while(!atomicLong0.compareAndSet(v1, io.reactivex.internal.util.c.addCap(0x7FFFFFFFFFFFFFFFL & v1, v) | v1 & 0x8000000000000000L));
        if(v1 == 0x8000000000000000L) {
            o.a(v | 0x8000000000000000L, c0, queue0, atomicLong0, e0);
            return true;
        }
        return false;
    }

    public static void request(d d0, int v) {
        d0.request((v >= 0 ? ((long)v) : 0x7FFFFFFFFFFFFFFFL));
    }
}

