package kotlin.collections;

import java.util.RandomAccess;

public final class z extends g implements RandomAccess {
    public final short[] b;

    public z(short[] arr_v) {
        this.b = arr_v;
        super();
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof Short ? this.contains(((Number)object0).shortValue()) : false;
    }

    public boolean contains(short v) {
        return b0.contains(this.b, v);
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return this.get(v);
    }

    public Short get(int v) {
        return (short)this.b[v];
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.b.length;
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof Short ? this.indexOf(((Number)object0).shortValue()) : -1;
    }

    public int indexOf(short v) {
        return b0.indexOf(this.b, v);
    }

    @Override  // kotlin.collections.a
    public boolean isEmpty() {
        return this.b.length == 0;
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof Short ? this.lastIndexOf(((Number)object0).shortValue()) : -1;
    }

    public int lastIndexOf(short v) {
        return b0.lastIndexOf(this.b, v);
    }
}

