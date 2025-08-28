package io.reactivex.internal.functions;

import A7.o;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class y implements o {
    public final Comparator b;

    public y(Comparator comparator0) {
        super();
        this.b = comparator0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((List)object0));
    }

    public List apply(List list0) {
        Collections.sort(list0, this.b);
        return list0;
    }
}

