package androidx.compose.runtime;

import kotlin.jvm.internal.A;

public final class d0 implements f2 {
    public static final int $stable;
    public final D0 a;

    public d0(D0 d00) {
        super();
        this.a = d00;
    }

    public final D0 component1() {
        return this.a;
    }

    public final d0 copy(D0 d00) {
        return new d0(d00);
    }

    public static d0 copy$default(d0 d00, D0 d01, int v, Object object0) {
        if((v & 1) != 0) {
            d01 = d00.a;
        }
        return d00.copy(d01);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d0 ? A.areEqual(this.a, ((d0)object0).a) : false;
    }

    public final D0 getState() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // androidx.compose.runtime.f2
    public Object readValue(S0 s00) {
        return this.a.getValue();
    }

    @Override  // androidx.compose.runtime.f2
    public a1 toProvided(B b0) {
        return new a1(b0, null, false, null, this.a, null, true);
    }

    @Override
    public String toString() {
        return "DynamicValueHolder(state=" + this.a + ')';
    }
}

