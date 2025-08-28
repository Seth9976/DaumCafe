package androidx.compose.runtime;

import kotlin.jvm.internal.A;

public final class c2 implements f2 {
    public static final int $stable;
    public final Object a;

    public c2(Object object0) {
        super();
        this.a = object0;
    }

    public final Object component1() {
        return this.a;
    }

    public final c2 copy(Object object0) {
        return new c2(object0);
    }

    public static c2 copy$default(c2 c20, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = c20.a;
        }
        return c20.copy(object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c2 ? A.areEqual(this.a, ((c2)object0).a) : false;
    }

    public final Object getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override  // androidx.compose.runtime.f2
    public Object readValue(S0 s00) {
        return this.a;
    }

    @Override  // androidx.compose.runtime.f2
    public a1 toProvided(B b0) {
        return this.a == null ? new a1(b0, null, true, null, null, null, false) : new a1(b0, this.a, false, null, null, null, false);
    }

    @Override
    public String toString() {
        return "StaticValueHolder(value=" + this.a + ')';
    }
}

