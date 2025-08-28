package androidx.compose.runtime;

import kotlin.jvm.internal.A;

public final class n0 {
    public static final int $stable = 8;
    public final Object a;
    public final Object b;

    public n0(Object object0, Object object1) {
        super();
        this.a = object0;
        this.b = object1;
    }

    public final Object component1() {
        return this.a;
    }

    public final Object component2() {
        return this.b;
    }

    public final n0 copy(Object object0, Object object1) {
        return new n0(object0, object1);
    }

    public static n0 copy$default(n0 n00, Object object0, Object object1, int v, Object object2) {
        if((v & 1) != 0) {
            object0 = n00.a;
        }
        if((v & 2) != 0) {
            object1 = n00.b;
        }
        return n00.copy(object0, object1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n0)) {
            return false;
        }
        return A.areEqual(this.a, ((n0)object0).a) ? A.areEqual(this.b, ((n0)object0).b) : false;
    }

    public final Object getLeft() {
        return this.a;
    }

    public final Object getRight() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v1;
        Object object0 = this.a;
        int v = 0;
        if(object0 instanceof Enum) {
            v1 = ((Enum)object0).ordinal();
        }
        else {
            v1 = object0 == null ? 0 : object0.hashCode();
        }
        Object object1 = this.b;
        if(object1 instanceof Enum) {
            return ((Enum)object1).ordinal() + v1 * 0x1F;
        }
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v + v1 * 0x1F;
    }

    @Override
    public String toString() {
        return "JoinedKey(left=" + this.a + ", right=" + this.b + ')';
    }
}

