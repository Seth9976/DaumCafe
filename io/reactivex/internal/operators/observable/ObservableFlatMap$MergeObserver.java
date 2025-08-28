package io.reactivex.internal.operators.observable;

import A7.o;
import C7.n;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.h;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableFlatMap.MergeObserver extends AtomicInteger implements b, H {
    static final ObservableFlatMap.InnerObserver[] CANCELLED = null;
    static final ObservableFlatMap.InnerObserver[] EMPTY = null;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    long lastId;
    int lastIndex;
    final o mapper;
    final int maxConcurrency;
    final AtomicReference observers;
    volatile n queue;
    private static final long serialVersionUID = -2117620485640801370L;
    Queue sources;
    long uniqueId;
    b upstream;
    int wip;

    static {
        ObservableFlatMap.MergeObserver.EMPTY = new ObservableFlatMap.InnerObserver[0];
        ObservableFlatMap.MergeObserver.CANCELLED = new ObservableFlatMap.InnerObserver[0];
    }

    public ObservableFlatMap.MergeObserver(H h0, o o0, boolean z, int v, int v1) {
        super();
        this.errors = new AtomicThrowable();
        this.downstream = h0;
        this.mapper = o0;
        this.delayErrors = z;
        this.maxConcurrency = v;
        this.bufferSize = v1;
        if(v != 0x7FFFFFFF) {
            this.sources = new ArrayDeque(v);
        }
        this.observers = new AtomicReference(ObservableFlatMap.MergeObserver.EMPTY);
    }

    public boolean addInner(ObservableFlatMap.InnerObserver observableFlatMap$InnerObserver0) {
        while(true) {
            ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver = (ObservableFlatMap.InnerObserver[])this.observers.get();
            if(arr_observableFlatMap$InnerObserver == ObservableFlatMap.MergeObserver.CANCELLED) {
                observableFlatMap$InnerObserver0.dispose();
                return false;
            }
            ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver1 = new ObservableFlatMap.InnerObserver[arr_observableFlatMap$InnerObserver.length + 1];
            System.arraycopy(arr_observableFlatMap$InnerObserver, 0, arr_observableFlatMap$InnerObserver1, 0, arr_observableFlatMap$InnerObserver.length);
            arr_observableFlatMap$InnerObserver1[arr_observableFlatMap$InnerObserver.length] = observableFlatMap$InnerObserver0;
            AtomicReference atomicReference0 = this.observers;
            do {
                if(atomicReference0.compareAndSet(arr_observableFlatMap$InnerObserver, arr_observableFlatMap$InnerObserver1)) {
                    return true;
                }
            }
            while(atomicReference0.get() == arr_observableFlatMap$InnerObserver);
        }
    }

    public boolean checkTerminate() {
        if(this.cancelled) {
            return true;
        }
        Throwable throwable0 = (Throwable)this.errors.get();
        if(!this.delayErrors && throwable0 != null) {
            this.disposeAll();
            Throwable throwable1 = this.errors.terminate();
            if(throwable1 != h.TERMINATED) {
                this.downstream.onError(throwable1);
            }
            return true;
        }
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            if(this.disposeAll()) {
                Throwable throwable0 = this.errors.terminate();
                if(throwable0 != null && throwable0 != h.TERMINATED) {
                    a.onError(throwable0);
                }
            }
        }
    }

    public boolean disposeAll() {
        this.upstream.dispose();
        ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver = (ObservableFlatMap.InnerObserver[])this.observers.get();
        ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver1 = ObservableFlatMap.MergeObserver.CANCELLED;
        if(arr_observableFlatMap$InnerObserver != arr_observableFlatMap$InnerObserver1) {
            ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver2 = (ObservableFlatMap.InnerObserver[])this.observers.getAndSet(arr_observableFlatMap$InnerObserver1);
            if(arr_observableFlatMap$InnerObserver2 != arr_observableFlatMap$InnerObserver1) {
                for(int v = 0; v < arr_observableFlatMap$InnerObserver2.length; ++v) {
                    arr_observableFlatMap$InnerObserver2[v].dispose();
                }
                return true;
            }
        }
        return false;
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        Object object1;
        int v3;
        H h0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.checkTerminate()) {
                return;
            }
            n n0 = this.queue;
            int v1 = 0;
            if(n0 != null) {
                while(true) {
                    if(this.checkTerminate()) {
                        return;
                    }
                    Object object0 = n0.poll();
                    if(object0 == null) {
                        break;
                    }
                    h0.onNext(object0);
                    ++v1;
                }
            }
            if(v1 == 0) {
                boolean z = this.done;
                n n1 = this.queue;
                ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver = (ObservableFlatMap.InnerObserver[])this.observers.get();
                int v2 = arr_observableFlatMap$InnerObserver.length;
                if(this.maxConcurrency == 0x7FFFFFFF) {
                    v3 = 0;
                }
                else {
                    __monitor_enter(this);
                    try {
                        v3 = this.sources.size();
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(this);
                        throw throwable0;
                    }
                    __monitor_exit(this);
                }
                if(z && (n1 == null || n1.isEmpty()) && v2 == 0 && v3 == 0) {
                    Throwable throwable1 = this.errors.terminate();
                    if(throwable1 != h.TERMINATED) {
                        if(throwable1 == null) {
                            h0.onComplete();
                            return;
                        }
                        h0.onError(throwable1);
                    }
                    return;
                }
                if(v2 != 0) {
                    long v4 = this.lastId;
                    int v5 = this.lastIndex;
                    if(v2 <= v5 || arr_observableFlatMap$InnerObserver[v5].id != v4) {
                        if(v2 <= v5) {
                            v5 = 0;
                        }
                        for(int v6 = 0; v6 < v2 && arr_observableFlatMap$InnerObserver[v5].id != v4; ++v6) {
                            ++v5;
                            v5 = v5 == v2 ? 0 : v5 + 1;
                        }
                        this.lastIndex = v5;
                        this.lastId = arr_observableFlatMap$InnerObserver[v5].id;
                    }
                    int v7 = 0;
                    while(v7 < v2) {
                        if(this.checkTerminate()) {
                            return;
                        }
                        ObservableFlatMap.InnerObserver observableFlatMap$InnerObserver0 = arr_observableFlatMap$InnerObserver[v5];
                        C7.o o0 = observableFlatMap$InnerObserver0.queue;
                        if(o0 != null) {
                            do {
                                try {
                                    object1 = o0.poll();
                                }
                                catch(Throwable throwable2) {
                                    c.throwIfFatal(throwable2);
                                    observableFlatMap$InnerObserver0.dispose();
                                    this.errors.addThrowable(throwable2);
                                    if(this.checkTerminate()) {
                                        return;
                                    }
                                    this.removeInner(observableFlatMap$InnerObserver0);
                                    ++v1;
                                    ++v5;
                                    if(v5 == v2) {
                                        v5 = 0;
                                    }
                                    goto label_85;
                                }
                                if(object1 == null) {
                                    goto label_79;
                                }
                                h0.onNext(object1);
                            }
                            while(!this.checkTerminate());
                            return;
                        }
                    label_79:
                        if(observableFlatMap$InnerObserver0.done && (observableFlatMap$InnerObserver0.queue == null || observableFlatMap$InnerObserver0.queue.isEmpty())) {
                            this.removeInner(observableFlatMap$InnerObserver0);
                            if(this.checkTerminate()) {
                                return;
                            }
                            ++v1;
                        }
                        v5 = v5 + 1 == v2 ? 0 : v5 + 1;
                    label_85:
                        ++v7;
                    }
                    this.lastIndex = v5;
                    this.lastId = arr_observableFlatMap$InnerObserver[v5].id;
                }
                if(v1 == 0) {
                    v = this.addAndGet(-v);
                    if(v == 0) {
                        break;
                    }
                }
                else {
                    if(this.maxConcurrency == 0x7FFFFFFF) {
                        continue;
                    }
                    this.subscribeMore(v1);
                }
            }
            else {
                if(this.maxConcurrency == 0x7FFFFFFF) {
                    continue;
                }
                this.subscribeMore(v1);
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        int v;
        F f0;
        if(this.done) {
            return;
        }
        try {
            f0 = (F)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null ObservableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.onError(throwable0);
            return;
        }
        if(this.maxConcurrency != 0x7FFFFFFF) {
            __monitor_enter(this);
            try {
                v = this.wip;
                if(v == this.maxConcurrency) {
                    this.sources.offer(f0);
                    goto label_14;
                }
                goto label_16;
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        label_14:
            __monitor_exit(this);
            return;
            try {
            label_16:
                this.wip = v + 1;
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
            __monitor_exit(this);
        }
        this.subscribeInner(f0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    public void removeInner(ObservableFlatMap.InnerObserver observableFlatMap$InnerObserver0) {
        ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver1;
        while(true) {
            ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver = (ObservableFlatMap.InnerObserver[])this.observers.get();
            int v = arr_observableFlatMap$InnerObserver.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_observableFlatMap$InnerObserver[v1] == observableFlatMap$InnerObserver0) {
                        break;
                    }
                    else {
                        ++v1;
                        continue;
                    }
                }
                v1 = -1;
                break;
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_observableFlatMap$InnerObserver1 = ObservableFlatMap.MergeObserver.EMPTY;
            }
            else {
                ObservableFlatMap.InnerObserver[] arr_observableFlatMap$InnerObserver2 = new ObservableFlatMap.InnerObserver[v - 1];
                System.arraycopy(arr_observableFlatMap$InnerObserver, 0, arr_observableFlatMap$InnerObserver2, 0, v1);
                System.arraycopy(arr_observableFlatMap$InnerObserver, v1 + 1, arr_observableFlatMap$InnerObserver2, v1, v - v1 - 1);
                arr_observableFlatMap$InnerObserver1 = arr_observableFlatMap$InnerObserver2;
            }
            AtomicReference atomicReference0 = this.observers;
            do {
                if(atomicReference0.compareAndSet(arr_observableFlatMap$InnerObserver, arr_observableFlatMap$InnerObserver1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_observableFlatMap$InnerObserver);
        }
    }

    public void subscribeInner(F f0) {
        boolean z;
        while(f0 instanceof Callable) {
            if(!this.tryEmitScalar(((Callable)f0)) || this.maxConcurrency == 0x7FFFFFFF) {
                return;
            }
            __monitor_enter(this);
            try {
                f0 = (F)this.sources.poll();
                if(f0 == null) {
                    z = true;
                    --this.wip;
                }
                else {
                    z = false;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            if(!z) {
                continue;
            }
            this.drain();
            return;
        }
        long v = this.uniqueId;
        this.uniqueId = v + 1L;
        ObservableFlatMap.InnerObserver observableFlatMap$InnerObserver0 = new ObservableFlatMap.InnerObserver(this, v);
        if(this.addInner(observableFlatMap$InnerObserver0)) {
            f0.subscribe(observableFlatMap$InnerObserver0);
        }
    }

    public void subscribeMore(int v) {
        F f0;
        while(v != 0) {
            __monitor_enter(this);
            try {
                f0 = (F)this.sources.poll();
                if(f0 == null) {
                    --this.wip;
                    goto label_9;
                }
                else {
                    goto label_11;
                }
                goto label_13;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_9:
            __monitor_exit(this);
            goto label_13;
        label_11:
            __monitor_exit(this);
            this.subscribeInner(f0);
        label_13:
            --v;
        }
    }

    public void tryEmit(Object object0, ObservableFlatMap.InnerObserver observableFlatMap$InnerObserver0) {
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
            C7.o o0 = observableFlatMap$InnerObserver0.queue;
            if(o0 == null) {
                o0 = new io.reactivex.internal.queue.b(this.bufferSize);
                observableFlatMap$InnerObserver0.queue = o0;
            }
            o0.offer(object0);
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        else {
            this.downstream.onNext(object0);
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        this.drainLoop();
    }

    public boolean tryEmitScalar(Callable callable0) {
        Object object0;
        try {
            object0 = callable0.call();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.errors.addThrowable(throwable0);
            this.drain();
            return true;
        }
        if(object0 == null) {
            return true;
        }
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
            n n0 = this.queue;
            if(n0 == null) {
                n0 = this.maxConcurrency == 0x7FFFFFFF ? new io.reactivex.internal.queue.b(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
                this.queue = n0;
            }
            if(!n0.offer(object0)) {
                this.onError(new IllegalStateException("Scalar queue full?!"));
                return true;
            }
            if(this.getAndIncrement() != 0) {
                return false;
            }
        }
        else {
            this.downstream.onNext(object0);
            if(this.decrementAndGet() == 0) {
                return true;
            }
        }
        this.drainLoop();
        return true;
    }
}

