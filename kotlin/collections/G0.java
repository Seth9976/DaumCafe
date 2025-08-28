package kotlin.collections;

import M7.e;
import U7.l;

public final class g0 implements l {
    public final l b;
    public final Comparable c;

    public g0(l l0, Comparable comparable0) {
        this.b = l0;
        this.c = comparable0;
        super();
    }

    public final Integer invoke(Object object0) {
        return e.compareValues(((Comparable)this.b.invoke(object0)), this.c);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

