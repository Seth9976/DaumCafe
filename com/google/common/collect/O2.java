package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

public final class o2 extends e2 {
    public final Comparator d;
    public Object[] e;
    public int[] f;
    public int g;
    public boolean h;

    public o2(Comparator comparator0) {
        super();
        this.b = false;
        this.c = false;
        this.a = null;
        this.d = (Comparator)j0.checkNotNull(comparator0);
        this.e = new Object[4];
        this.f = new int[4];
    }

    @Override  // com.google.common.collect.e2
    public O1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.e2
    public O1 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    @Override  // com.google.common.collect.e2
    public e2 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.e2
    public e2 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    public o2 add(Object object0) {
        return this.addCopies(object0, 1);
    }

    public o2 add(Object[] arr_object) {
        for(int v = 0; v < arr_object.length; ++v) {
            this.add(arr_object[v]);
        }
        return this;
    }

    @Override  // com.google.common.collect.e2
    public O1 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.e2
    public O1 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    @Override  // com.google.common.collect.e2
    public e2 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.e2
    public e2 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    public o2 addAll(Iterable iterable0) {
        if(iterable0 instanceof j5) {
            for(Object object0: ((j5)iterable0).entrySet()) {
                this.addCopies(((i5)object0).getElement(), ((i5)object0).getCount());
            }
            return this;
        }
        for(Object object1: iterable0) {
            this.add(object1);
        }
        return this;
    }

    public o2 addAll(Iterator iterator0) {
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.add(object0);
        }
        return this;
    }

    @Override  // com.google.common.collect.e2
    public e2 addCopies(Object object0, int v) {
        return this.addCopies(object0, v);
    }

    public o2 addCopies(Object object0, int v) {
        j0.checkNotNull(object0);
        V6.f(v, "occurrences");
        if(v == 0) {
            return this;
        }
        Object[] arr_object = this.e;
        if(this.g == arr_object.length) {
            this.b(true);
        }
        else if(this.h) {
            this.e = Arrays.copyOf(arr_object, arr_object.length);
        }
        this.h = false;
        int v1 = this.g;
        this.e[v1] = object0;
        this.f[v1] = v;
        this.g = v1 + 1;
        return this;
    }

    public final void b(boolean z) {
        int v = this.g;
        if(v == 0) {
            return;
        }
        Object[] arr_object = Arrays.copyOf(this.e, v);
        Comparator comparator0 = this.d;
        Arrays.sort(arr_object, comparator0);
        int v2 = 1;
        for(int v1 = 1; v1 < arr_object.length; ++v1) {
            if(comparator0.compare(arr_object[v2 - 1], arr_object[v1]) < 0) {
                arr_object[v2] = arr_object[v1];
                ++v2;
            }
        }
        Arrays.fill(arr_object, v2, this.g, null);
        if(z) {
            int v3 = this.g;
            if(v2 * 4 > v3 * 3) {
                arr_object = Arrays.copyOf(arr_object, d.saturatedAdd(v3, v3 / 2 + 1));
            }
        }
        int[] arr_v = new int[arr_object.length];
        for(int v4 = 0; v4 < this.g; ++v4) {
            int v5 = Arrays.binarySearch(arr_object, 0, v2, this.e[v4], comparator0);
            int v6 = this.f[v4];
            if(v6 >= 0) {
                arr_v[v5] += v6;
            }
            else {
                arr_v[v5] = ~v6;
            }
        }
        this.e = arr_object;
        this.f = arr_v;
        this.g = v2;
    }

    @Override  // com.google.common.collect.e2
    public ImmutableCollection build() {
        return this.build();
    }

    @Override  // com.google.common.collect.e2
    public ImmutableMultiset build() {
        return this.build();
    }

    public ImmutableSortedMultiset build() {
        int v2;
        this.b(false);
        int v1 = 0;
        for(int v = 0; true; ++v) {
            v2 = this.g;
            if(v >= v2) {
                break;
            }
            int[] arr_v = this.f;
            int v3 = arr_v[v];
            if(v3 > 0) {
                this.e[v1] = this.e[v];
                arr_v[v1] = v3;
                ++v1;
            }
        }
        Arrays.fill(this.e, v1, v2, null);
        Arrays.fill(this.f, v1, this.g, 0);
        this.g = v1;
        Comparator comparator0 = this.d;
        if(v1 == 0) {
            return ImmutableSortedMultiset.emptyMultiset(comparator0);
        }
        RegularImmutableSortedSet regularImmutableSortedSet0 = (RegularImmutableSortedSet)ImmutableSortedSet.construct(comparator0, v1, this.e);
        long[] arr_v1 = new long[this.g + 1];
        for(int v4 = 0; v4 < this.g; ++v4) {
            arr_v1[v4 + 1] = arr_v1[v4] + ((long)this.f[v4]);
        }
        this.h = true;
        return new RegularImmutableSortedMultiset(regularImmutableSortedSet0, arr_v1, 0, this.g);
    }

    @Override  // com.google.common.collect.e2
    public e2 setCount(Object object0, int v) {
        return this.setCount(object0, v);
    }

    public o2 setCount(Object object0, int v) {
        j0.checkNotNull(object0);
        V6.f(v, "count");
        Object[] arr_object = this.e;
        if(this.g == arr_object.length) {
            this.b(true);
        }
        else if(this.h) {
            this.e = Arrays.copyOf(arr_object, arr_object.length);
        }
        this.h = false;
        int v1 = this.g;
        this.e[v1] = object0;
        this.f[v1] = ~v;
        this.g = v1 + 1;
        return this;
    }
}

