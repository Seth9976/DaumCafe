package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

abstract class ObservableReplay.BoundedReplayBuffer extends AtomicReference implements A2 {
    private static final long serialVersionUID = 0x2090AEF8EFDE5E9EL;
    int size;
    ObservableReplay.Node tail;

    public ObservableReplay.BoundedReplayBuffer() {
        super();
        ObservableReplay.Node observableReplay$Node0 = new ObservableReplay.Node(null);
        this.tail = observableReplay$Node0;
        this.set(observableReplay$Node0);
    }

    public final void addLast(ObservableReplay.Node observableReplay$Node0) {
        this.tail.set(observableReplay$Node0);
        this.tail = observableReplay$Node0;
        ++this.size;
    }

    public final void collect(Collection collection0) {
        ObservableReplay.Node observableReplay$Node0 = this.getHead();
        while(true) {
            observableReplay$Node0 = (ObservableReplay.Node)observableReplay$Node0.get();
            if(observableReplay$Node0 == null) {
                break;
            }
            Object object0 = this.leaveTransform(observableReplay$Node0.value);
            if(NotificationLite.isComplete(object0) || NotificationLite.isError(object0)) {
                break;
            }
            collection0.add(object0);
        }
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public final void complete() {
        this.addLast(new ObservableReplay.Node(this.enterTransform(NotificationLite.complete())));
        this.truncateFinal();
    }

    public Object enterTransform(Object object0) {
        return object0;
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public final void error(Throwable throwable0) {
        this.addLast(new ObservableReplay.Node(this.enterTransform(NotificationLite.error(throwable0))));
        this.truncateFinal();
    }

    public ObservableReplay.Node getHead() {
        return (ObservableReplay.Node)this.get();
    }

    public boolean hasCompleted() {
        Object object0 = this.tail.value;
        return object0 != null && NotificationLite.isComplete(this.leaveTransform(object0));
    }

    public boolean hasError() {
        Object object0 = this.tail.value;
        return object0 != null && NotificationLite.isError(this.leaveTransform(object0));
    }

    public Object leaveTransform(Object object0) {
        return object0;
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public final void next(Object object0) {
        this.addLast(new ObservableReplay.Node(this.enterTransform(object0)));
        this.truncate();
    }

    public final void removeFirst() {
        ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)((ObservableReplay.Node)this.get()).get();
        --this.size;
        this.setFirst(observableReplay$Node0);
    }

    public final void removeSome(int v) {
        ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)this.get();
        while(v > 0) {
            observableReplay$Node0 = (ObservableReplay.Node)observableReplay$Node0.get();
            --v;
            --this.size;
        }
        this.setFirst(observableReplay$Node0);
        ObservableReplay.Node observableReplay$Node1 = (ObservableReplay.Node)this.get();
        if(observableReplay$Node1.get() == null) {
            this.tail = observableReplay$Node1;
        }
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public final void replay(ObservableReplay.InnerDisposable observableReplay$InnerDisposable0) {
        if(observableReplay$InnerDisposable0.getAndIncrement() != 0) {
            return;
        }
        int v = 1;
        do {
            ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)observableReplay$InnerDisposable0.index();
            if(observableReplay$Node0 == null) {
                observableReplay$Node0 = this.getHead();
                observableReplay$InnerDisposable0.index = observableReplay$Node0;
            }
            while(true) {
                if(observableReplay$InnerDisposable0.isDisposed()) {
                    observableReplay$InnerDisposable0.index = null;
                    return;
                }
                ObservableReplay.Node observableReplay$Node1 = (ObservableReplay.Node)observableReplay$Node0.get();
                if(observableReplay$Node1 == null) {
                    break;
                }
                if(NotificationLite.accept(this.leaveTransform(observableReplay$Node1.value), observableReplay$InnerDisposable0.child)) {
                    observableReplay$InnerDisposable0.index = null;
                    return;
                }
                observableReplay$Node0 = observableReplay$Node1;
            }
            observableReplay$InnerDisposable0.index = observableReplay$Node0;
            v = observableReplay$InnerDisposable0.addAndGet(-v);
        }
        while(v != 0);
    }

    public final void setFirst(ObservableReplay.Node observableReplay$Node0) {
        this.set(observableReplay$Node0);
    }

    public final void trimHead() {
        ObservableReplay.Node observableReplay$Node0 = (ObservableReplay.Node)this.get();
        if(observableReplay$Node0.value != null) {
            ObservableReplay.Node observableReplay$Node1 = new ObservableReplay.Node(null);
            observableReplay$Node1.lazySet(observableReplay$Node0.get());
            this.set(observableReplay$Node1);
        }
    }

    public abstract void truncate();

    public void truncateFinal() {
        this.trimHead();
    }
}

