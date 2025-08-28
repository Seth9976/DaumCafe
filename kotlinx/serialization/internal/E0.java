package kotlinx.serialization.internal;

import V7.a;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class e0 implements a, Map.Entry {
    public final Object b;
    public final Object c;

    public e0(Object object0, Object object1) {
        super();
        this.b = object0;
        this.c = object1;
    }

    public final Object component1() {
        return this.b;
    }

    public final Object component2() {
        return this.c;
    }

    public final e0 copy(Object object0, Object object1) {
        return new e0(object0, object1);
    }

    public static e0 copy$default(e0 e00, Object object0, Object object1, int v, Object object2) {
        if((v & 1) != 0) {
            object0 = e00.b;
        }
        if((v & 2) != 0) {
            object1 = e00.c;
        }
        return e00.copy(object0, object1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e0)) {
            return false;
        }
        return A.areEqual(this.b, ((e0)object0).b) ? A.areEqual(this.c, ((e0)object0).c) : false;
    }

    @Override
    public Object getKey() {
        return this.b;
    }

    @Override
    public Object getValue() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.b == null ? 0 : this.b.hashCode();
        Object object0 = this.c;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public Object setValue(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public String toString() {
        return "MapEntry(key=" + this.b + ", value=" + this.c + ')';
    }
}

