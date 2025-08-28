package kotlin.collections;

import kotlin.jvm.internal.A;

public final class x0 {
    public final int a;
    public final Object b;

    public x0(int v, Object object0) {
        super();
        this.a = v;
        this.b = object0;
    }

    public final int component1() {
        return this.a;
    }

    public final Object component2() {
        return this.b;
    }

    public final x0 copy(int v, Object object0) {
        return new x0(v, object0);
    }

    public static x0 copy$default(x0 x00, int v, Object object0, int v1, Object object1) {
        if((v1 & 1) != 0) {
            v = x00.a;
        }
        if((v1 & 2) != 0) {
            object0 = x00.b;
        }
        return x00.copy(v, object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x0)) {
            return false;
        }
        return this.a == ((x0)object0).a ? A.areEqual(this.b, ((x0)object0).b) : false;
    }

    public final int getIndex() {
        return this.a;
    }

    public final Object getValue() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b == null ? this.a * 0x1F : this.a * 0x1F + this.b.hashCode();
    }

    @Override
    public String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }
}

