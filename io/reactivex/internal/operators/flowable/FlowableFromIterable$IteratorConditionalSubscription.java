package io.reactivex.internal.operators.flowable;

import C7.a;
import io.reactivex.exceptions.c;
import java.util.Iterator;

final class FlowableFromIterable.IteratorConditionalSubscription extends FlowableFromIterable.BaseRangeSubscription {
    final a downstream;
    private static final long serialVersionUID = 0xAC6AB341E79ABF01L;

    public FlowableFromIterable.IteratorConditionalSubscription(a a0, Iterator iterator0) {
        super(iterator0);
        this.downstream = a0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void fastPath() {
        Object object0;
        Iterator iterator0 = this.it;
        a a0 = this.downstream;
        while(true) {
            if(this.cancelled) {
                return;
            }
            try {
                object0 = iterator0.next();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                a0.onError(throwable0);
                return;
            }
            if(this.cancelled) {
                return;
            }
            if(object0 == null) {
                a0.onError(new NullPointerException("Iterator.next() returned a null value"));
                return;
            }
            a0.tryOnNext(object0);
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
        c.throwIfFatal(throwable1);
        a0.onError(throwable1);
        return;
    label_24:
        if(!this.cancelled) {
            a0.onComplete();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void slowPath(long v) {
        Object object0;
        Iterator iterator0 = this.it;
        a a0 = this.downstream;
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
                        c.throwIfFatal(throwable0);
                        a0.onError(throwable0);
                        return;
                    }
                    if(this.cancelled) {
                        return;
                    }
                    if(object0 == null) {
                        a0.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    boolean z = a0.tryOnNext(object0);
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
                        c.throwIfFatal(throwable1);
                        a0.onError(throwable1);
                        return;
                    }
                label_26:
                    if(!this.cancelled) {
                        a0.onComplete();
                    }
                    return;
                label_29:
                    if(!z) {
                        continue;
                    }
                    ++v1;
                }
            }
            v = this.addAndGet(-v1);
        }
        while(v != 0L);
    }
}

