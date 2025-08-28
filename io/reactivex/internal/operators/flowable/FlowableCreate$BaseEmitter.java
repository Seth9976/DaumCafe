package io.reactivex.internal.operators.flowable;

import A7.f;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.l;

abstract class FlowableCreate.BaseEmitter extends AtomicLong implements d, l {
    final c downstream;
    final SequentialDisposable serial;
    private static final long serialVersionUID = 0x65AC35EE8A56A4BFL;

    public FlowableCreate.BaseEmitter(c c0) {
        super();
        this.downstream = c0;
        this.serial = new SequentialDisposable();
    }

    @Override  // oe.d
    public final void cancel() {
        this.serial.dispose();
        this.onUnsubscribed();
    }

    public void complete() {
        if(this.isCancelled()) {
            return;
        }
        try {
            this.downstream.onComplete();
        }
        catch(Throwable throwable0) {
            this.serial.dispose();
            throw throwable0;
        }
        this.serial.dispose();
    }

    public boolean error(Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if(this.isCancelled()) {
            return false;
        }
        try {
            this.downstream.onError(throwable0);
        }
        catch(Throwable throwable1) {
            this.serial.dispose();
            throw throwable1;
        }
        this.serial.dispose();
        return true;
    }

    @Override  // v7.l
    public final boolean isCancelled() {
        return this.serial.isDisposed();
    }

    @Override  // v7.l
    public void onComplete() {
        this.complete();
    }

    @Override  // v7.l
    public final void onError(Throwable throwable0) {
        if(!this.tryOnError(throwable0)) {
            a.onError(throwable0);
        }
    }

    @Override  // v7.l
    public abstract void onNext(Object arg1);

    public void onRequested() {
    }

    public void onUnsubscribed() {
    }

    @Override  // oe.d
    public final void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this, v);
            this.onRequested();
        }
    }

    @Override  // v7.l
    public final long requested() {
        return this.get();
    }

    @Override  // v7.l
    public final l serialize() {
        return new FlowableCreate.SerializedEmitter(this);
    }

    @Override  // v7.l
    public final void setCancellable(f f0) {
        this.setDisposable(new CancellableDisposable(f0));
    }

    @Override  // v7.l
    public final void setDisposable(b b0) {
        this.serial.update(b0);
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{" + super.toString() + "}";
    }

    @Override  // v7.l
    public boolean tryOnError(Throwable throwable0) {
        return this.error(throwable0);
    }
}

