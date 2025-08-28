package com.google.common.collect;

import java.util.Objects;

public final class d2 extends x7 {
    public int b;
    public Object c;
    public final x7 d;

    public d2(x7 x70) {
        super();
        this.d = x70;
    }

    @Override
    public boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override
    public Object next() {
        if(this.b <= 0) {
            Object object0 = this.d.next();
            this.c = ((i5)object0).getElement();
            this.b = ((i5)object0).getCount();
        }
        --this.b;
        Object object1 = this.c;
        Objects.requireNonNull(object1);
        return object1;
    }
}

