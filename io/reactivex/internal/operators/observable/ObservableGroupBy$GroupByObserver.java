package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;

public final class ObservableGroupBy.GroupByObserver extends AtomicInteger implements b, H {
    static final Object NULL_KEY = null;
    final int bufferSize;
    final AtomicBoolean cancelled;
    final boolean delayError;
    final H downstream;
    final Map groups;
    final o keySelector;
    private static final long serialVersionUID = 0xCCD08E47B9F8DD32L;
    b upstream;
    final o valueSelector;

    static {
        ObservableGroupBy.GroupByObserver.NULL_KEY = new Object();
    }

    public ObservableGroupBy.GroupByObserver(H h0, o o0, o o1, int v, boolean z) {
        super();
        this.cancelled = new AtomicBoolean();
        this.downstream = h0;
        this.keySelector = o0;
        this.valueSelector = o1;
        this.bufferSize = v;
        this.delayError = z;
        this.groups = new ConcurrentHashMap();
        this.lazySet(1);
    }

    public void cancel(Object object0) {
        if(object0 == null) {
            object0 = ObservableGroupBy.GroupByObserver.NULL_KEY;
        }
        this.groups.remove(object0);
        if(this.decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.cancelled.compareAndSet(false, true) && this.decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override  // v7.H
    public void onComplete() {
        ArrayList arrayList0 = new ArrayList(this.groups.values());
        this.groups.clear();
        for(Object object0: arrayList0) {
            ((h1)object0).onComplete();
        }
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList(this.groups.values());
        this.groups.clear();
        for(Object object0: arrayList0) {
            ((h1)object0).onError(throwable0);
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Object object3;
        Object object1;
        try {
            object1 = this.keySelector.apply(object0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.onError(throwable0);
            return;
        }
        Object object2 = object1 == null ? ObservableGroupBy.GroupByObserver.NULL_KEY : object1;
        h1 h10 = (h1)this.groups.get(object2);
        if(h10 == null) {
            if(this.cancelled.get()) {
                return;
            }
            h10 = h1.createWith(object1, this.bufferSize, this, this.delayError);
            this.groups.put(object2, h10);
            this.getAndIncrement();
            this.downstream.onNext(h10);
        }
        try {
            object3 = N.requireNonNull(this.valueSelector.apply(object0), "The value supplied is null");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            this.upstream.dispose();
            this.onError(throwable1);
            return;
        }
        h10.onNext(object3);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

