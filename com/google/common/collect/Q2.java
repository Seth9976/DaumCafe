package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Comparator;

public final class q2 {
    public final ArrayList a;
    public Comparator b;
    public Comparator c;

    public q2() {
        super();
        this.a = p3.newArrayList();
    }

    public ImmutableTable build() {
        return this.buildOrThrow();
    }

    public ImmutableTable buildOrThrow() {
        ArrayList arrayList0 = this.a;
        switch(arrayList0.size()) {
            case 0: {
                return ImmutableTable.of();
            }
            case 1: {
                return new SingletonImmutableTable(((W6)D2.getOnlyElement(arrayList0)));
            }
            default: {
                return RegularImmutableTable.forCells(arrayList0, this.b, this.c);
            }
        }
    }

    public q2 orderColumnsBy(Comparator comparator0) {
        this.c = (Comparator)j0.checkNotNull(comparator0, "columnComparator");
        return this;
    }

    public q2 orderRowsBy(Comparator comparator0) {
        this.b = (Comparator)j0.checkNotNull(comparator0, "rowComparator");
        return this;
    }

    public q2 put(W6 w60) {
        if(w60 instanceof Tables.ImmutableCell) {
            j0.checkNotNull(w60.getRowKey(), "row");
            j0.checkNotNull(w60.getColumnKey(), "column");
            j0.checkNotNull(w60.getValue(), "value");
            this.a.add(w60);
            return this;
        }
        this.put(w60.getRowKey(), w60.getColumnKey(), w60.getValue());
        return this;
    }

    public q2 put(Object object0, Object object1, Object object2) {
        W6 w60 = ImmutableTable.cellOf(object0, object1, object2);
        this.a.add(w60);
        return this;
    }

    public q2 putAll(X6 x60) {
        for(Object object0: x60.cellSet()) {
            this.put(((W6)object0));
        }
        return this;
    }
}

