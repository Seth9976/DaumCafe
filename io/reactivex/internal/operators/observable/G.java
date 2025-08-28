package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import v7.F;

public final class g implements Iterable {
    public final F b;
    public final Object c;

    public g(F f0, Object object0) {
        super();
        this.b = f0;
        this.c = object0;
    }

    @Override
    public Iterator iterator() {
        f f0 = new f();  // 初始化器: Lio/reactivex/observers/c;-><init>()V
        f0.c = this.c;
        this.b.subscribe(f0);
        return f0.getIterable();
    }
}

