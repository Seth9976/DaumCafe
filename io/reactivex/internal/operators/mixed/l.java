package io.reactivex.internal.operators.mixed;

import A7.o;
import oe.c;
import v7.j;
import v7.q;
import v7.w;

public final class l extends j {
    public final w c;
    public final o d;

    public l(w w0, o o0) {
        super();
        this.c = w0;
        this.d = o0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        MaybeFlatMapPublisher.FlatMapPublisherSubscriber maybeFlatMapPublisher$FlatMapPublisherSubscriber0 = new MaybeFlatMapPublisher.FlatMapPublisherSubscriber(c0, this.d);
        ((q)this.c).subscribe(maybeFlatMapPublisher$FlatMapPublisherSubscriber0);
    }
}

