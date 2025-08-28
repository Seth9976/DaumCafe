package io.reactivex.internal.operators.mixed;

import oe.c;
import v7.g;
import v7.j;

public final class b extends j {
    public final g c;
    public final oe.b d;

    public b(g g0, oe.b b0) {
        super();
        this.c = g0;
        this.d = b0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        CompletableAndThenPublisher.AndThenPublisherSubscriber completableAndThenPublisher$AndThenPublisherSubscriber0 = new CompletableAndThenPublisher.AndThenPublisherSubscriber(c0, this.d);
        this.c.subscribe(completableAndThenPublisher$AndThenPublisherSubscriber0);
    }
}

