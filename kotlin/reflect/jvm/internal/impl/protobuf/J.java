package kotlin.reflect.jvm.internal.impl.protobuf;

public final class j {
    public final E a;
    public final int b;

    public j(E e0, int v) {
        super();
        this.a = e0;
        this.b = v;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof j ? this.a == ((j)object0).a && this.b == ((j)object0).b : false;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this.a) * 0xFFFF + this.b;
    }
}

