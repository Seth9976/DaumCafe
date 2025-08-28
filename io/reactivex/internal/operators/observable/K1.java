package io.reactivex.internal.operators.observable;

import A7.c;
import A7.o;
import v7.F;
import v7.H;

public final class k1 extends a {
    public final F c;
    public final o d;
    public final o e;
    public final c f;

    public k1(F f0, F f1, o o0, o o1, c c0) {
        super(f0);
        this.c = f1;
        this.d = o0;
        this.e = o1;
        this.f = c0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ObservableGroupJoin.GroupJoinDisposable observableGroupJoin$GroupJoinDisposable0 = new ObservableGroupJoin.GroupJoinDisposable(h0, this.d, this.e, this.f);
        h0.onSubscribe(observableGroupJoin$GroupJoinDisposable0);
        ObservableGroupJoin.LeftRightObserver observableGroupJoin$LeftRightObserver0 = new ObservableGroupJoin.LeftRightObserver(observableGroupJoin$GroupJoinDisposable0, true);
        observableGroupJoin$GroupJoinDisposable0.disposables.add(observableGroupJoin$LeftRightObserver0);
        ObservableGroupJoin.LeftRightObserver observableGroupJoin$LeftRightObserver1 = new ObservableGroupJoin.LeftRightObserver(observableGroupJoin$GroupJoinDisposable0, false);
        observableGroupJoin$GroupJoinDisposable0.disposables.add(observableGroupJoin$LeftRightObserver1);
        this.b.subscribe(observableGroupJoin$LeftRightObserver0);
        this.c.subscribe(observableGroupJoin$LeftRightObserver1);
    }
}

