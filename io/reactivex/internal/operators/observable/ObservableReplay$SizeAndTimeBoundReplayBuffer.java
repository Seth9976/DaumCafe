package io.reactivex.internal.operators.observable;

import G7.k;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.TimeUnit;
import v7.M;

final class ObservableReplay.SizeAndTimeBoundReplayBuffer extends ObservableReplay.BoundedReplayBuffer {
    final int limit;
    final long maxAge;
    final M scheduler;
    private static final long serialVersionUID = 0x2FFD21F3BEA38AACL;
    final TimeUnit unit;

    public ObservableReplay.SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.scheduler = m0;
        this.limit = v;
        this.maxAge = v1;
        this.unit = timeUnit0;
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
    public Object enterTransform(Object object0) {
        return new k(object0, this.scheduler.now(this.unit), this.unit);
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
    public ObservableReplay.Node getHead() {
        ObservableReplay.Node observableReplay$Node2;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)this.get();
        for(ObservableReplay.Node observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get(); true; observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get()) {
            observableReplay$Node2 = observableReplay$Node0;
            observableReplay$Node0 = observableReplay$Node1;
            if(observableReplay$Node0 == null) {
                break;
            }
            k k0 = (k)observableReplay$Node0.value;
            if(NotificationLite.isComplete(k0.value()) || NotificationLite.isError(k0.value()) || k0.time() > v) {
                break;
            }
        }
        return observableReplay$Node2;
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
    public Object leaveTransform(Object object0) {
        return ((k)object0).value();
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
    public void truncate() {
        ObservableReplay.Node observableReplay$Node2;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)this.get();
        ObservableReplay.Node observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get();
        int v1 = 0;
        while(true) {
            observableReplay$Node2 = observableReplay$Node0;
            observableReplay$Node0 = observableReplay$Node1;
            if(observableReplay$Node0 == null) {
                break;
            }
            int v2 = this.size;
            if(v2 > this.limit && v2 > 1) {
                ++v1;
                this.size = v2 - 1;
            }
            else {
                if(((k)observableReplay$Node0.value).time() > v) {
                    break;
                }
                ++v1;
                --this.size;
            }
            observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get();
        }
        if(v1 != 0) {
            this.setFirst(observableReplay$Node2);
        }
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
    public void truncateFinal() {
        ObservableReplay.Node observableReplay$Node2;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)this.get();
        ObservableReplay.Node observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get();
        int v1 = 0;
        while(true) {
            observableReplay$Node2 = observableReplay$Node0;
            observableReplay$Node0 = observableReplay$Node1;
            if(observableReplay$Node0 == null || this.size <= 1 || ((k)observableReplay$Node0.value).time() > v) {
                break;
            }
            ++v1;
            --this.size;
            observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get();
        }
        if(v1 != 0) {
            this.setFirst(observableReplay$Node2);
        }
    }
}

