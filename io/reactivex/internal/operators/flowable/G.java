package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import v7.j;

public final class g implements Iterable {
    public final j b;
    public final Object c;

    public g(j j0, Object object0) {
        super();
        this.b = j0;
        this.c = object0;
    }

    @Override
    public Iterator iterator() {
        f f0 = new f();  // 初始化器: Lio/reactivex/subscribers/a;-><init>()V
        f0.c = this.c;
        this.b.subscribe(f0);
        return f0.getIterable();
    }
}

