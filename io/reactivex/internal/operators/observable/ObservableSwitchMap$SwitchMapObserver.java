package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableSwitchMap.SwitchMapObserver extends AtomicInteger implements b, H {
    static final ObservableSwitchMap.SwitchMapInnerObserver CANCELLED = null;
    final AtomicReference active;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    final o mapper;
    private static final long serialVersionUID = 0xCF8D368C2BFAAD95L;
    volatile long unique;
    b upstream;

    static {
        ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0 = new ObservableSwitchMap.SwitchMapInnerObserver(null, -1L, 1);
        ObservableSwitchMap.SwitchMapObserver.CANCELLED = observableSwitchMap$SwitchMapInnerObserver0;
        observableSwitchMap$SwitchMapInnerObserver0.cancel();
    }

    public ObservableSwitchMap.SwitchMapObserver(H h0, o o0, int v, boolean z) {
        super();
        this.active = new AtomicReference();
        this.downstream = h0;
        this.mapper = o0;
        this.bufferSize = v;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            this.disposeInner();
        }
    }

    public void disposeInner() {
        ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0 = (ObservableSwitchMap.SwitchMapInnerObserver)this.active.get();
        ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver1 = ObservableSwitchMap.SwitchMapObserver.CANCELLED;
        if(observableSwitchMap$SwitchMapInnerObserver0 != observableSwitchMap$SwitchMapInnerObserver1) {
            ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver2 = (ObservableSwitchMap.SwitchMapInnerObserver)this.active.getAndSet(observableSwitchMap$SwitchMapInnerObserver1);
            if(observableSwitchMap$SwitchMapInnerObserver2 != observableSwitchMap$SwitchMapInnerObserver1 && observableSwitchMap$SwitchMapInnerObserver2 != null) {
                observableSwitchMap$SwitchMapInnerObserver2.cancel();
            }
        }
    }

    public void drain() {
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        H h0 = this.downstream;
        AtomicReference atomicReference0 = this.active;
        boolean z = this.delayErrors;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                return;
            }
            if(this.done) {
                boolean z1 = atomicReference0.get() == null;
                if(!z) {
                    if(((Throwable)this.errors.get()) != null) {
                        h0.onError(this.errors.terminate());
                        return;
                    }
                    if(z1) {
                        h0.onComplete();
                        return;
                    }
                }
                else if(z1) {
                    Throwable throwable0 = (Throwable)this.errors.get();
                    if(throwable0 != null) {
                        h0.onError(throwable0);
                        return;
                    }
                    h0.onComplete();
                    return;
                }
            }
            ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0 = (ObservableSwitchMap.SwitchMapInnerObserver)atomicReference0.get();
            if(observableSwitchMap$SwitchMapInnerObserver0 != null) {
                C7.o o0 = observableSwitchMap$SwitchMapInnerObserver0.queue;
                if(o0 != null) {
                    if(observableSwitchMap$SwitchMapInnerObserver0.done) {
                        boolean z2 = o0.isEmpty();
                        if(!z) {
                            if(((Throwable)this.errors.get()) != null) {
                                h0.onError(this.errors.terminate());
                                return;
                            }
                            if(z2) {
                                while(!atomicReference0.compareAndSet(observableSwitchMap$SwitchMapInnerObserver0, null) && atomicReference0.get() == observableSwitchMap$SwitchMapInnerObserver0) {
                                }
                                continue;
                            }
                        }
                        else if(z2) {
                            while(!atomicReference0.compareAndSet(observableSwitchMap$SwitchMapInnerObserver0, null) && atomicReference0.get() == observableSwitchMap$SwitchMapInnerObserver0) {
                            }
                            continue;
                        }
                    }
                    boolean z3 = false;
                    while(true) {
                        if(this.cancelled) {
                            return;
                        }
                        if(observableSwitchMap$SwitchMapInnerObserver0 != atomicReference0.get()) {
                            goto label_71;
                        }
                        if(!z && ((Throwable)this.errors.get()) != null) {
                            h0.onError(this.errors.terminate());
                            return;
                        }
                        try {
                            boolean z4 = observableSwitchMap$SwitchMapInnerObserver0.done;
                            object0 = o0.poll();
                        }
                        catch(Throwable throwable1) {
                            c.throwIfFatal(throwable1);
                            this.errors.addThrowable(throwable1);
                            while(!atomicReference0.compareAndSet(observableSwitchMap$SwitchMapInnerObserver0, null) && atomicReference0.get() == observableSwitchMap$SwitchMapInnerObserver0) {
                            }
                            if(z) {
                                observableSwitchMap$SwitchMapInnerObserver0.cancel();
                            }
                            else {
                                this.disposeInner();
                                this.upstream.dispose();
                                this.done = true;
                            }
                            z3 = true;
                            object0 = null;
                        }
                        if(z4 && object0 == null) {
                            while(true) {
                                if(atomicReference0.compareAndSet(observableSwitchMap$SwitchMapInnerObserver0, null) || atomicReference0.get() != observableSwitchMap$SwitchMapInnerObserver0) {
                                    goto label_71;
                                }
                            }
                        }
                        else if(object0 != null) {
                            h0.onNext(object0);
                            continue;
                        label_71:
                            z3 = true;
                        }
                        break;
                    }
                    if(!z3) {
                        goto label_73;
                    }
                    continue;
                }
            }
        label_73:
            v = this.addAndGet(-v);
            if(v == 0) {
                break;
            }
        }
    }

    public void innerError(ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0, Throwable throwable0) {
        if(observableSwitchMap$SwitchMapInnerObserver0.index == this.unique && this.errors.addThrowable(throwable0)) {
            if(!this.delayErrors) {
                this.upstream.dispose();
                this.done = true;
            }
            observableSwitchMap$SwitchMapInnerObserver0.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.drain();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(!this.done && this.errors.addThrowable(throwable0)) {
            if(!this.delayErrors) {
                this.disposeInner();
            }
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        F f0;
        long v = this.unique + 1L;
        this.unique = v;
        ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0 = (ObservableSwitchMap.SwitchMapInnerObserver)this.active.get();
        if(observableSwitchMap$SwitchMapInnerObserver0 != null) {
            observableSwitchMap$SwitchMapInnerObserver0.cancel();
        }
        try {
            f0 = (F)N.requireNonNull(this.mapper.apply(object0), "The ObservableSource returned is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.onError(throwable0);
            return;
        }
        ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver1 = new ObservableSwitchMap.SwitchMapInnerObserver(this, v, this.bufferSize);
        ObservableSwitchMap.SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver2;
        while((observableSwitchMap$SwitchMapInnerObserver2 = (ObservableSwitchMap.SwitchMapInnerObserver)this.active.get()) != ObservableSwitchMap.SwitchMapObserver.CANCELLED) {
            AtomicReference atomicReference0 = this.active;
        label_16:
            if(atomicReference0.compareAndSet(observableSwitchMap$SwitchMapInnerObserver2, observableSwitchMap$SwitchMapInnerObserver1)) {
                f0.subscribe(observableSwitchMap$SwitchMapInnerObserver1);
                return;
            }
            if(atomicReference0.get() != observableSwitchMap$SwitchMapInnerObserver2) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_16;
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

