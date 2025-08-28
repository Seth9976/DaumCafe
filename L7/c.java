package L7;

import java.util.RandomAccess;
import kotlin.collections.b0;
import kotlin.collections.g;
import kotlin.v;
import kotlin.x;

public final class c extends g implements RandomAccess {
    public final byte[] b;

    public c(byte[] arr_b) {
        this.b = arr_b;
        super();
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof v ? this.contains-7apg3OU(((v)object0).unbox-impl()) : false;
    }

    public boolean contains-7apg3OU(byte b) {
        return x.contains-7apg3OU(this.b, b);
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return v.box-impl(this.get-w2LRezQ(v));
    }

    public byte get-w2LRezQ(int v) {
        return x.get-w2LRezQ(this.b, v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return x.getSize-impl(this.b);
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof v ? this.indexOf-7apg3OU(((v)object0).unbox-impl()) : -1;
    }

    public int indexOf-7apg3OU(byte b) {
        return b0.indexOf(this.b, b);
    }

    @Override  // kotlin.collections.a
    public boolean isEmpty() {
        return x.isEmpty-impl(this.b);
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof v ? this.lastIndexOf-7apg3OU(((v)object0).unbox-impl()) : -1;
    }

    public int lastIndexOf-7apg3OU(byte b) {
        return b0.lastIndexOf(this.b, b);
    }
}

