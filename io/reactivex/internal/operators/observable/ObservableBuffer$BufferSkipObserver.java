package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.H;

final class ObservableBuffer.BufferSkipObserver extends AtomicBoolean implements b, H {
    final Callable bufferSupplier;
    final ArrayDeque buffers;
    final int count;
    final H downstream;
    long index;
    private static final long serialVersionUID = 0x8DE0A1C32DAD5DEEL;
    final int skip;
    b upstream;

    public ObservableBuffer.BufferSkipObserver(H h0, int v, int v1, Callable callable0) {
        super();
        this.downstream = h0;
        this.count = v;
        this.skip = v1;
        this.bufferSupplier = callable0;
        this.buffers = new ArrayDeque();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        while(!this.buffers.isEmpty()) {
            Object object0 = this.buffers.poll();
            this.downstream.onNext(object0);
        }
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.buffers.clear();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Collection collection0;
        long v = this.index;
        this.index = v + 1L;
        if(v % ((long)this.skip) == 0L) {
            try {
                collection0 = (Collection)N.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            }
            catch(Throwable throwable0) {
                this.buffers.clear();
                this.upstream.dispose();
                this.downstream.onError(throwable0);
                return;
            }
            this.buffers.offer(collection0);
        }
        Iterator iterator0 = this.buffers.iterator();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Collection collection1 = (Collection)object1;
            collection1.add(object0);
            if(this.count <= collection1.size()) {
                iterator0.remove();
                this.downstream.onNext(collection1);
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

