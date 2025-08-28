package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

public class j2 extends N1 {
    public Object[] d;
    public int e;

    public j2() {
        super(4);
    }

    @Override  // com.google.common.collect.N1
    public N1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.N1
    public O1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.N1
    public O1 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    public j2 add(Object object0) {
        j0.checkNotNull(object0);
        if(this.d != null) {
            int v = ImmutableSet.chooseTableSize(this.b);
            Object[] arr_object = this.d;
            if(v <= arr_object.length) {
                Objects.requireNonNull(arr_object);
                int v1 = this.d.length - 1;
                int v2 = object0.hashCode();
                for(int v3 = V6.t(v2); true; v3 = v4 + 1) {
                    int v4 = v3 & v1;
                    Object[] arr_object1 = this.d;
                    Object object1 = arr_object1[v4];
                    if(object1 == null) {
                        arr_object1[v4] = object0;
                        this.e += v2;
                        super.add(object0);
                        return this;
                    }
                    if(object1.equals(object0)) {
                        return this;
                    }
                }
            }
        }
        this.d = null;
        super.add(object0);
        return this;
    }

    public j2 add(Object[] arr_object) {
        if(this.d != null) {
            for(int v = 0; v < arr_object.length; ++v) {
                this.add(arr_object[v]);
            }
            return this;
        }
        super.add(arr_object);
        return this;
    }

    @Override  // com.google.common.collect.N1
    public O1 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.O1
    public O1 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    public j2 addAll(Iterable iterable0) {
        j0.checkNotNull(iterable0);
        if(this.d != null) {
            for(Object object0: iterable0) {
                this.add(object0);
            }
            return this;
        }
        super.addAll(iterable0);
        return this;
    }

    public j2 addAll(Iterator iterator0) {
        j0.checkNotNull(iterator0);
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.add(object0);
        }
        return this;
    }

    @Override  // com.google.common.collect.O1
    public ImmutableCollection build() {
        return this.build();
    }

    public ImmutableSet build() {
        ImmutableSet immutableSet0;
        int v = this.b;
        switch(v) {
            case 0: {
                return ImmutableSet.of();
            }
            case 1: {
                Object object0 = this.a[0];
                Objects.requireNonNull(object0);
                return ImmutableSet.of(object0);
            }
            default: {
                if(this.d == null || ImmutableSet.chooseTableSize(v) != this.d.length) {
                    immutableSet0 = ImmutableSet.construct(this.b, this.a);
                    this.b = immutableSet0.size();
                }
                else {
                    immutableSet0 = new RegularImmutableSet((ImmutableSet.shouldTrim(this.b, this.a.length) ? Arrays.copyOf(this.a, this.b) : this.a), this.e, this.d, this.d.length - 1, this.b);
                }
                this.c = true;
                this.d = null;
                return immutableSet0;
            }
        }
    }
}

