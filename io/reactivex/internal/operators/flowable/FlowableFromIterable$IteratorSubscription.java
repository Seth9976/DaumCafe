package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import oe.c;

final class FlowableFromIterable.IteratorSubscription extends FlowableFromIterable.BaseRangeSubscription {
    final c downstream;
    private static final long serialVersionUID = 0xAC6AB341E79ABF01L;

    public FlowableFromIterable.IteratorSubscription(c c0, Iterator iterator0) {
        super(iterator0);
        this.downstream = c0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void fastPath() {
        Object object0;
        Iterator iterator0 = this.it;
        c c0 = this.downstream;
        while(true) {
            if(this.cancelled) {
                return;
            }
            try {
                object0 = iterator0.next();
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                c0.onError(throwable0);
                return;
            }
            if(this.cancelled) {
                return;
            }
            if(object0 == null) {
                c0.onError(new NullPointerException("Iterator.next() returned a null value"));
                return;
            }
            c0.onNext(object0);
            if(this.cancelled) {
                return;
            }
            try {
                if(iterator0.hasNext()) {
                    continue;
                }
                goto label_24;
            }
            catch(Throwable throwable1) {
            }
            break;
        }
        io.reactivex.exceptions.c.throwIfFatal(throwable1);
        c0.onError(throwable1);
        return;
    label_24:
        if(!this.cancelled) {
            c0.onComplete();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void slowPath(long v) {
        Object object0;
        Iterator iterator0 = this.it;
        c c0 = this.downstream;
        do {
            long v1 = 0L;
            while(true) {
                if(v1 == v) {
                    long v2 = this.get();
                    if(v1 == v2) {
                        break;
                    }
                    v = v2;
                }
                else {
                    if(this.cancelled) {
                        return;
                    }
                    try {
                        object0 = iterator0.next();
                    }
                    catch(Throwable throwable0) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        c0.onError(throwable0);
                        return;
                    }
                    if(this.cancelled) {
                        return;
                    }
                    if(object0 == null) {
                        c0.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    c0.onNext(object0);
                    if(this.cancelled) {
                        return;
                    }
                    try {
                        if(!iterator0.hasNext()) {
                            goto label_26;
                        }
                        goto label_29;
                    }
                    catch(Throwable throwable1) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable1);
                        c0.onError(throwable1);
                        return;
                    }
                label_26:
                    if(!this.cancelled) {
                        c0.onComplete();
                    }
                    return;
                label_29:
                    ++v1;
                }
            }
            v = this.addAndGet(-v1);
        }
        while(v != 0L);
    }
}

