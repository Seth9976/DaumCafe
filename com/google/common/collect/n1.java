package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;

public abstract class N1 extends O1 {
    public Object[] a;
    public int b;
    public boolean c;

    public N1(int v) {
        super();
        V6.f(v, "initialCapacity");
        this.a = new Object[v];
        this.b = 0;
    }

    public N1 add(Object object0) {
        j0.checkNotNull(object0);
        this.b(this.b + 1);
        int v = this.b;
        this.b = v + 1;
        this.a[v] = object0;
        return this;
    }

    @Override  // com.google.common.collect.O1
    public O1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.O1
    public O1 add(Object[] arr_object) {
        B5.a(arr_object, arr_object.length);
        this.b(this.b + arr_object.length);
        System.arraycopy(arr_object, 0, this.a, this.b, arr_object.length);
        this.b += arr_object.length;
        return this;
    }

    @Override  // com.google.common.collect.O1
    public O1 addAll(Iterable iterable0) {
        if(iterable0 instanceof Collection) {
            this.b(((Collection)iterable0).size() + this.b);
            if(((Collection)iterable0) instanceof ImmutableCollection) {
                this.b = ((ImmutableCollection)(((Collection)iterable0))).copyIntoArray(this.a, this.b);
                return this;
            }
        }
        super.addAll(iterable0);
        return this;
    }

    public final void b(int v) {
        Object[] arr_object = this.a;
        if(arr_object.length < v) {
            this.a = Arrays.copyOf(arr_object, O1.a(arr_object.length, v));
            this.c = false;
            return;
        }
        if(this.c) {
            this.a = (Object[])arr_object.clone();
            this.c = false;
        }
    }
}

