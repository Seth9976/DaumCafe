package kotlin.collections;

import java.util.RandomAccess;

public final class y extends g implements RandomAccess {
    public final byte[] b;

    public y(byte[] arr_b) {
        this.b = arr_b;
        super();
    }

    public boolean contains(byte b) {
        return b0.contains(this.b, b);
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof Byte ? this.contains(((Number)object0).byteValue()) : false;
    }

    public Byte get(int v) {
        return (byte)this.b[v];
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.b.length;
    }

    public int indexOf(byte b) {
        return b0.indexOf(this.b, b);
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof Byte ? this.indexOf(((Number)object0).byteValue()) : -1;
    }

    @Override  // kotlin.collections.a
    public boolean isEmpty() {
        return this.b.length == 0;
    }

    public int lastIndexOf(byte b) {
        return b0.lastIndexOf(this.b, b);
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof Byte ? this.lastIndexOf(((Number)object0).byteValue()) : -1;
    }
}

