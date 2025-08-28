package io.reactivex.internal.operators.observable;

import A7.c;
import A7.o;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.h;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.A;
import v7.F;
import v7.H;

final class ObservableJoin.JoinDisposable extends AtomicInteger implements b, j1 {
    static final Integer LEFT_CLOSE = null;
    static final Integer LEFT_VALUE = null;
    static final Integer RIGHT_CLOSE = null;
    static final Integer RIGHT_VALUE = null;
    final AtomicInteger active;
    volatile boolean cancelled;
    final a disposables;
    final H downstream;
    final AtomicReference error;
    final o leftEnd;
    int leftIndex;
    final Map lefts;
    final io.reactivex.internal.queue.b queue;
    final c resultSelector;
    final o rightEnd;
    int rightIndex;
    final Map rights;
    private static final long serialVersionUID = 0xABBEB4AB90BF18C7L;

    static {
        ObservableJoin.JoinDisposable.LEFT_VALUE = 1;
        ObservableJoin.JoinDisposable.RIGHT_VALUE = 2;
        ObservableJoin.JoinDisposable.LEFT_CLOSE = 3;
        ObservableJoin.JoinDisposable.RIGHT_CLOSE = 4;
    }

    public ObservableJoin.JoinDisposable(H h0, o o0, o o1, c c0) {
        super();
        this.downstream = h0;
        this.disposables = new a();
        this.queue = new io.reactivex.internal.queue.b(A.bufferSize());
        this.lefts = new LinkedHashMap();
        this.rights = new LinkedHashMap();
        this.error = new AtomicReference();
        this.leftEnd = o0;
        this.rightEnd = o1;
        this.resultSelector = c0;
        this.active = new AtomicInteger(2);
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        Object object4;
        F f1;
        Object object2;
        F f0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        io.reactivex.internal.queue.b b0 = this.queue;
        H h0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                b0.clear();
                return;
            }
            if(((Throwable)this.error.get()) != null) {
                b0.clear();
                this.cancelAll();
                this.errorAll(h0);
                return;
            }
            boolean z = this.active.get() == 0;
            Integer integer0 = (Integer)b0.poll();
            if(z && integer0 == null) {
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                h0.onComplete();
                return;
            }
            if(integer0 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            Object object0 = b0.poll();
            if(integer0 == ObservableJoin.JoinDisposable.LEFT_VALUE) {
                int v1 = this.leftIndex;
                this.leftIndex = v1 + 1;
                this.lefts.put(v1, object0);
                try {
                    f0 = (F)N.requireNonNull(this.leftEnd.apply(object0), "The leftEnd returned a null ObservableSource");
                }
                catch(Throwable throwable0) {
                    this.fail(throwable0, h0, b0);
                    return;
                }
                ObservableGroupJoin.LeftRightEndObserver observableGroupJoin$LeftRightEndObserver0 = new ObservableGroupJoin.LeftRightEndObserver(this, true, v1);
                this.disposables.add(observableGroupJoin$LeftRightEndObserver0);
                f0.subscribe(observableGroupJoin$LeftRightEndObserver0);
                if(((Throwable)this.error.get()) != null) {
                    b0.clear();
                    this.cancelAll();
                    this.errorAll(h0);
                    return;
                }
                for(Object object1: this.rights.values()) {
                    try {
                        object2 = N.requireNonNull(this.resultSelector.apply(object0, object1), "The resultSelector returned a null value");
                    }
                    catch(Throwable throwable1) {
                        this.fail(throwable1, h0, b0);
                        return;
                    }
                    h0.onNext(object2);
                }
            }
            else if(integer0 == ObservableJoin.JoinDisposable.RIGHT_VALUE) {
                int v2 = this.rightIndex;
                this.rightIndex = v2 + 1;
                this.rights.put(v2, object0);
                try {
                    f1 = (F)N.requireNonNull(this.rightEnd.apply(object0), "The rightEnd returned a null ObservableSource");
                }
                catch(Throwable throwable2) {
                    this.fail(throwable2, h0, b0);
                    return;
                }
                ObservableGroupJoin.LeftRightEndObserver observableGroupJoin$LeftRightEndObserver1 = new ObservableGroupJoin.LeftRightEndObserver(this, false, v2);
                this.disposables.add(observableGroupJoin$LeftRightEndObserver1);
                f1.subscribe(observableGroupJoin$LeftRightEndObserver1);
                if(((Throwable)this.error.get()) != null) {
                    b0.clear();
                    this.cancelAll();
                    this.errorAll(h0);
                    return;
                }
                for(Object object3: this.lefts.values()) {
                    try {
                        object4 = N.requireNonNull(this.resultSelector.apply(object3, object0), "The resultSelector returned a null value");
                    }
                    catch(Throwable throwable3) {
                        this.fail(throwable3, h0, b0);
                        return;
                    }
                    h0.onNext(object4);
                }
            }
            else {
                if(integer0 == ObservableJoin.JoinDisposable.LEFT_CLOSE) {
                    this.lefts.remove(((ObservableGroupJoin.LeftRightEndObserver)object0).index);
                }
                else {
                    this.rights.remove(((ObservableGroupJoin.LeftRightEndObserver)object0).index);
                }
                this.disposables.remove(((ObservableGroupJoin.LeftRightEndObserver)object0));
            }
        }
    }

    public void errorAll(H h0) {
        Throwable throwable0 = h.terminate(this.error);
        this.lefts.clear();
        this.rights.clear();
        h0.onError(throwable0);
    }

    public void fail(Throwable throwable0, H h0, io.reactivex.internal.queue.b b0) {
        io.reactivex.exceptions.c.throwIfFatal(throwable0);
        h.addThrowable(this.error, throwable0);
        b0.clear();
        this.cancelAll();
        this.errorAll(h0);
    }

    @Override  // io.reactivex.internal.operators.observable.j1
    public void innerClose(boolean z, ObservableGroupJoin.LeftRightEndObserver observableGroupJoin$LeftRightEndObserver0) {
        __monitor_enter(this);
        try {
            this.queue.offer((z ? ObservableJoin.JoinDisposable.LEFT_CLOSE : ObservableJoin.JoinDisposable.RIGHT_CLOSE), observableGroupJoin$LeftRightEndObserver0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.observable.j1
    public void innerCloseError(Throwable throwable0) {
        if(h.addThrowable(this.error, throwable0)) {
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.observable.j1
    public void innerComplete(ObservableGroupJoin.LeftRightObserver observableGroupJoin$LeftRightObserver0) {
        this.disposables.delete(observableGroupJoin$LeftRightObserver0);
        this.active.decrementAndGet();
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.observable.j1
    public void innerError(Throwable throwable0) {
        if(h.addThrowable(this.error, throwable0)) {
            this.active.decrementAndGet();
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.observable.j1
    public void innerValue(boolean z, Object object0) {
        __monitor_enter(this);
        try {
            this.queue.offer((z ? ObservableJoin.JoinDisposable.LEFT_VALUE : ObservableJoin.JoinDisposable.RIGHT_VALUE), object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.drain();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }
}

