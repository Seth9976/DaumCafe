package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.List;

public class j3 extends AbstractList {
    public final List b;
    public final int c;

    public j3(List list0, int v) {
        super();
        this.b = list0;
        this.c = v;
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public List get(int v) {
        j0.checkElementIndex(v, this.size());
        int v1 = v * this.c;
        return this.b.subList(v1, Math.min(this.c + v1, this.b.size()));
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public int size() {
        return d.divide(this.b.size(), this.c, RoundingMode.CEILING);
    }
}

