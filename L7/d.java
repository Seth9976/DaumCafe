package L7;

import java.util.RandomAccess;
import kotlin.I;
import kotlin.K;
import kotlin.collections.b0;
import kotlin.collections.g;

public final class d extends g implements RandomAccess {
    public final short[] b;

    public d(short[] arr_v) {
        this.b = arr_v;
        super();
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof I ? this.contains-xj2QHRw(((I)object0).unbox-impl()) : false;
    }

    public boolean contains-xj2QHRw(short v) {
        return K.contains-xj2QHRw(this.b, v);
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return I.box-impl(this.get-Mh2AYeg(v));
    }

    public short get-Mh2AYeg(int v) {
        return K.get-Mh2AYeg(this.b, v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return K.getSize-impl(this.b);
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof I ? this.indexOf-xj2QHRw(((I)object0).unbox-impl()) : -1;
    }

    public int indexOf-xj2QHRw(short v) {
        return b0.indexOf(this.b, v);
    }

    @Override  // kotlin.collections.a
    public boolean isEmpty() {
        return K.isEmpty-impl(this.b);
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof I ? this.lastIndexOf-xj2QHRw(((I)object0).unbox-impl()) : -1;
    }

    public int lastIndexOf-xj2QHRw(short v) {
        return b0.lastIndexOf(this.b, v);
    }
}

