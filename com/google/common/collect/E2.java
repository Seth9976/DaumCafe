package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class e2 extends O1 {
    public D5 a;
    public boolean b;
    public boolean c;

    public e2() {
        this(4);
    }

    public e2(int v) {
        super();
        this.b = false;
        this.c = false;
        this.a = new D5(v, 0);
    }

    @Override  // com.google.common.collect.O1
    public O1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.O1
    public O1 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    public e2 add(Object object0) {
        return this.addCopies(object0, 1);
    }

    public e2 add(Object[] arr_object) {
        super.add(arr_object);
        return this;
    }

    @Override  // com.google.common.collect.O1
    public O1 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.O1
    public O1 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    public e2 addAll(Iterable iterable0) {
        D5 d50;
        Objects.requireNonNull(this.a);
        if(iterable0 instanceof j5) {
            if(((j5)iterable0) instanceof RegularImmutableMultiset) {
                d50 = ((RegularImmutableMultiset)(((j5)iterable0))).contents;
            }
            else {
                d50 = ((j5)iterable0) instanceof AbstractMapBasedMultiset ? ((AbstractMapBasedMultiset)(((j5)iterable0))).backingMap : null;
            }
            if(d50 != null) {
                this.a.a(Math.max(this.a.c, d50.c));
                for(int v = d50.b(); v >= 0; v = d50.i(v)) {
                    this.addCopies(d50.c(v), d50.d(v));
                }
                return this;
            }
            Set set0 = ((j5)iterable0).entrySet();
            this.a.a(Math.max(this.a.c, set0.size()));
            for(Object object0: ((j5)iterable0).entrySet()) {
                this.addCopies(((i5)object0).getElement(), ((i5)object0).getCount());
            }
            return this;
        }
        super.addAll(iterable0);
        return this;
    }

    public e2 addAll(Iterator iterator0) {
        super.addAll(iterator0);
        return this;
    }

    public e2 addCopies(Object object0, int v) {
        Objects.requireNonNull(this.a);
        if(v == 0) {
            return this;
        }
        if(this.b) {
            this.a = new D5(this.a);
            this.c = false;
        }
        this.b = false;
        j0.checkNotNull(object0);
        this.a.put(object0, this.a.get(object0) + v);
        return this;
    }

    @Override  // com.google.common.collect.O1
    public ImmutableCollection build() {
        return this.build();
    }

    public ImmutableMultiset build() {
        Objects.requireNonNull(this.a);
        D5 d50 = this.a;
        if(d50.c == 0) {
            return ImmutableMultiset.of();
        }
        if(this.c) {
            this.a = new D5(d50);
            this.c = false;
        }
        this.b = true;
        return new RegularImmutableMultiset(this.a);
    }

    public e2 setCount(Object object0, int v) {
        Objects.requireNonNull(this.a);
        if(v == 0 && !this.c) {
            D5 d50 = this.a;
            E5 e50 = new E5();  // 初始化器: Lcom/google/common/collect/D5;-><init>()V
            e50.f(d50.c);
            for(int v1 = d50.b(); v1 != -1; v1 = d50.i(v1)) {
                e50.put(d50.c(v1), d50.d(v1));
            }
            this.a = e50;
            this.c = true;
        }
        else if(this.b) {
            this.a = new D5(this.a);
            this.c = false;
        }
        this.b = false;
        j0.checkNotNull(object0);
        if(v == 0) {
            this.a.remove(object0);
            return this;
        }
        this.a.put(j0.checkNotNull(object0), v);
        return this;
    }
}

