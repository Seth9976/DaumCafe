package io.reactivex.internal.operators.flowable;

import oe.c;

final class FlowableRange.RangeSubscription extends FlowableRange.BaseRangeSubscription {
    final c downstream;
    private static final long serialVersionUID = 0x23E7F25903D0C345L;

    public FlowableRange.RangeSubscription(c c0, int v, int v1) {
        super(v, v1);
        this.downstream = c0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    public void fastPath() {
        int v = this.end;
        c c0 = this.downstream;
        for(int v1 = this.index; v1 != v; ++v1) {
            if(this.cancelled) {
                return;
            }
            c0.onNext(v1);
        }
        if(this.cancelled) {
            return;
        }
        c0.onComplete();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    public void slowPath(long v) {
        int v1 = this.end;
        int v2 = this.index;
        c c0 = this.downstream;
        do {
            long v3 = 0L;
            while(true) {
                if(v3 != v && v2 != v1) {
                    if(this.cancelled) {
                        return;
                    }
                    c0.onNext(v2);
                    ++v3;
                    ++v2;
                }
                else {
                    if(v2 == v1) {
                        if(!this.cancelled) {
                            c0.onComplete();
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

