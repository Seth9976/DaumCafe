package io.reactivex.internal.operators.flowable;

import C7.a;

final class FlowableFromArray.ArrayConditionalSubscription extends FlowableFromArray.BaseArraySubscription {
    final a downstream;
    private static final long serialVersionUID = 0x23E7F25903D0C345L;

    public FlowableFromArray.ArrayConditionalSubscription(a a0, Object[] arr_object) {
        super(arr_object);
        this.downstream = a0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void fastPath() {
        Object[] arr_object = this.array;
        a a0 = this.downstream;
        for(int v = this.index; v != arr_object.length; ++v) {
            if(this.cancelled) {
                return;
            }
            Object object0 = arr_object[v];
            if(object0 == null) {
                a0.onError(new NullPointerException("The element at index " + v + " is null"));
                return;
            }
            a0.tryOnNext(object0);
        }
        if(this.cancelled) {
            return;
        }
        a0.onComplete();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void slowPath(long v) {
        Object[] arr_object = this.array;
        int v1 = this.index;
        a a0 = this.downstream;
        do {
            long v2 = 0L;
            while(true) {
                if(v2 != v && v1 != arr_object.length) {
                    if(this.cancelled) {
                        return;
                    }
                    Object object0 = arr_object[v1];
                    if(object0 == null) {
                        a0.onError(new NullPointerException("The element at index " + v1 + " is null"));
                        return;
                    }
                    if(a0.tryOnNext(object0)) {
                        ++v2;
                    }
                    ++v1;
                }
                else {
                    if(v1 == arr_object.length) {
                        if(!this.cancelled) {
                            a0.onComplete();
                        }
                        return;
                    }
                    long v3 = this.get();
                    if(v2 == v3) {
                        break;
                    }
                    v = v3;
                }
            }
            this.index = v1;
            v = this.addAndGet(-v2);
        }
        while(v != 0L);
    }
}

