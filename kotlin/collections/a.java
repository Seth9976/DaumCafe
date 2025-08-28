package kotlin.collections;

import java.util.RandomAccess;

public final class A extends g implements RandomAccess {
    public final int[] b;

    public A(int[] arr_v) {
        this.b = arr_v;
        super();
    }

    public boolean contains(int v) {
        return b0.contains(this.b, v);
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof Integer ? this.contains(((Number)object0).intValue()) : false;
    }

    public Integer get(int v) {
        return (int)this.b[v];
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.b.length;
    }

    public int indexOf(int v) {
        return b0.indexOf(this.b, v);
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof Integer ? this.indexOf(((Number)object0).intValue()) : -1;
    }

    @Override  // kotlin.collections.a
    public boolean isEmpty() {
        return this.b.length == 0;
    }

    public int lastIndexOf(int v) {
        return b0.lastIndexOf(this.b, v);
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof Integer ? this.lastIndexOf(((Number)object0).intValue()) : -1;
    }
}

