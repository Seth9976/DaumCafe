package io.reactivex.internal.operators.observable;

import A7.c;
import A7.o;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.h;
import io.reactivex.subjects.l;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.A;
import v7.F;
import v7.H;

final class ObservableGroupJoin.GroupJoinDisposable extends AtomicInteger implements b, j1 {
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
        ObservableGroupJoin.GroupJoinDisposable.LEFT_VALUE = 1;
        ObservableGroupJoin.GroupJoinDisposable.RIGHT_VALUE = 2;
        ObservableGroupJoin.GroupJoinDisposable.LEFT_CLOSE = 3;
        ObservableGroupJoin.GroupJoinDisposable.RIGHT_CLOSE = 4;
    }

    public ObservableGroupJoin.GroupJoinDisposable(H h0, o o0, o o1, c c0) {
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
        if(this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.cancelAll();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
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
                for(Object object0: this.lefts.values()) {
                    ((l)object0).onComplete();
                }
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
            Object object1 = b0.poll();
            if(integer0 == ObservableGroupJoin.GroupJoinDisposable.LEFT_VALUE) {
                l l0 = l.create();
                int v1 = this.leftIndex;
                this.leftIndex = v1 + 1;
                this.lefts.put(v1, l0);
                try {
                    f0 = (F)N.requireNonNull(this.leftEnd.apply(object1), "The leftEnd returned a null ObservableSource");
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
                try {
                    object2 = N.requireNonNull(this.resultSelector.apply(object1, l0), "The resultSelector returned a null value");
                }
                catch(Throwable throwable1) {
                    this.fail(throwable1, h0, b0);
                    return;
                }
                h0.onNext(object2);
                for(Object object3: this.rights.values()) {
                    l0.onNext(object3);
                }
            }
            else if(integer0 == ObservableGroupJoin.GroupJoinDisposable.RIGHT_VALUE) {
                int v2 = this.rightIndex;
                this.rightIndex = v2 + 1;
                this.rights.put(v2, object1);
                try {
                    f1 = (F)N.requireNonNull(this.rightEnd.apply(object1), "The rightEnd returned a null ObservableSource");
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
                for(Object object4: this.lefts.values()) {
                    ((l)object4).onNext(object1);
                }
            }
            else if(integer0 == ObservableGroupJoin.GroupJoinDisposable.LEFT_CLOSE) {
                l l1 = (l)this.lefts.remove(((ObservableGroupJoin.LeftRightEndObserver)object1).index);
                this.disposables.remove(((ObservableGroupJoin.LeftRightEndObserver)object1));
                if(l1 == null) {
                    continue;
                }
                l1.onComplete();
            }
            else if(integer0 == ObservableGroupJoin.GroupJoinDisposable.RIGHT_CLOSE) {
                this.rights.remove(((ObservableGroupJoin.LeftRightEndObserver)object1).index);
                this.disposables.remove(((ObservableGroupJoin.LeftRightEndObserver)object1));
            }
        }
    }

    public void errorAll(H h0) {
        Throwable throwable0 = h.terminate(this.error);
        for(Object object0: this.lefts.values()) {
            ((l)object0).onError(throwable0);
        }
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
            this.queue.offer((z ? ObservableGroupJoin.GroupJoinDisposable.LEFT_CLOSE : ObservableGroupJoin.GroupJoinDisposable.RIGHT_CLOSE), observableGroupJoin$LeftRightEndObserver0);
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
            this.queue.offer((z ? ObservableGroupJoin.GroupJoinDisposable.LEFT_VALUE : ObservableGroupJoin.GroupJoinDisposable.RIGHT_VALUE), object0);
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

