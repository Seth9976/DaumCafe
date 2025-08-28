package io.reactivex.internal.operators.flowable;

import C7.a;

final class FlowableRangeLong.RangeConditionalSubscription extends FlowableRangeLong.BaseRangeSubscription {
    final a downstream;
    private static final long serialVersionUID = 0x23E7F25903D0C345L;

    public FlowableRangeLong.RangeConditionalSubscription(a a0, long v, long v1) {
        super(v, v1);
        this.downstream = a0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void fastPath() {
        long v = this.end;
        a a0 = this.downstream;
        for(long v1 = this.index; v1 != v; ++v1) {
            if(this.cancelled) {
                return;
            }
            a0.tryOnNext(v1);
        }
        if(this.cancelled) {
            return;
        }
        a0.onComplete();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void slowPath(long v) {
        long v1 = this.end;
        long v2 = this.index;
        a a0 = this.downstream;
        do {
            long v3 = 0L;
            while(true) {
                if(v3 != v && v2 != v1) {
                    if(this.cancelled) {
                        return;
                    }
                    if(a0.tryOnNext(v2)) {
                        ++v3;
                    }
                    ++v2;
                }
                else {
                    if(v2 == v1) {
                        if(!this.cancelled) {
                            a0.onComplete();
                        }
                        return;
                    }
                    long v4 = this.get();
                    if(v3 == v4) {
                        break;
                    }
                    v = v4;
                }
            }
            this.index = v2;
            v = this.addAndGet(-v3);
        }
        while(v != 0L);
    }
}

