package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import java.util.AbstractList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class CartesianList extends AbstractList implements RandomAccess {
    public final transient ImmutableList b;
    public final transient int[] c;
    public static final int d;

    public CartesianList(ImmutableList immutableList0) {
        super();
        this.b = immutableList0;
        int[] arr_v = new int[immutableList0.size() + 1];
        arr_v[immutableList0.size()] = 1;
        try {
            for(int v = immutableList0.size() - 1; v >= 0; --v) {
                arr_v[v] = d.checkedMultiply(arr_v[v + 1], ((List)immutableList0.get(v)).size());
            }
            this.c = arr_v;
        }
        catch(ArithmeticException unused_ex) {
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
    }

    public static int a(CartesianList cartesianList0, int v, int v1) {
        return v / cartesianList0.c[v1 + 1] % ((List)cartesianList0.b.get(v1)).size();
    }

    @Override
    public boolean contains(Object object0) {
        if(!(object0 instanceof List)) {
            return false;
        }
        ImmutableList immutableList0 = this.b;
        if(((List)object0).size() != immutableList0.size()) {
            return false;
        }
        int v = 0;
        for(Object object1: ((List)object0)) {
            if(!((List)immutableList0.get(v)).contains(object1)) {
                return false;
            }
            ++v;
        }
        return true;
    }

    public ImmutableList get(int v) {
        j0.checkElementIndex(v, this.size());
        return new ImmutableList(v) {
            final int val$index;

            {
                CartesianList.this = cartesianList0;
                this.val$index = v;
                super();
            }

            @Override
            public Object get(int v) {
                j0.checkElementIndex(v, this.size());
                int v1 = CartesianList.a(CartesianList.this, this.val$index, v);
                return ((List)CartesianList.this.b.get(v)).get(v1);
            }

            @Override  // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override
            public int size() {
                return CartesianList.this.b.size();
            }
        };
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override
    public int indexOf(Object object0) {
        if(!(object0 instanceof List)) {
            return -1;
        }
        ImmutableList immutableList0 = this.b;
        if(((List)object0).size() != immutableList0.size()) {
            return -1;
        }
        int v = 0;
        ListIterator listIterator0 = ((List)object0).listIterator();
        while(listIterator0.hasNext()) {
            int v1 = listIterator0.nextIndex();
            int v2 = ((List)immutableList0.get(v1)).indexOf(listIterator0.next());
            if(v2 == -1) {
                return -1;
            }
            v += v2 * this.c[v1 + 1];
        }
        return v;
    }

    @Override
    public int lastIndexOf(Object object0) {
        if(!(object0 instanceof List)) {
            return -1;
        }
        ImmutableList immutableList0 = this.b;
        if(((List)object0).size() != immutableList0.size()) {
            return -1;
        }
        int v = 0;
        ListIterator listIterator0 = ((List)object0).listIterator();
        while(listIterator0.hasNext()) {
            int v1 = listIterator0.nextIndex();
            int v2 = ((List)immutableList0.get(v1)).lastIndexOf(listIterator0.next());
            if(v2 == -1) {
                return -1;
            }
            v += v2 * this.c[v1 + 1];
        }
        return v;
    }

    @Override
    public int size() {
        return this.c[0];
    }
}

