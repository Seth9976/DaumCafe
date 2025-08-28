package androidx.datastore.preferences.protobuf;

public final class z0 {
    public final J1 a;
    public final int b;

    public z0(J1 j10, int v) {
        super();
        this.a = j10;
        this.b = v;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof z0 ? this.a == ((z0)object0).a && this.b == ((z0)object0).b : false;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this.a) * 0xFFFF + this.b;
    }
}

