package me.saket.telephoto.subsamplingimage.internal;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;

public final class c implements e {
    public static final int $stable = 8;
    public final N0 a;

    public c(N0 n00) {
        A.checkNotNullParameter(n00, "job");
        super();
        this.a = n00;
    }

    public final N0 component1() {
        return this.a;
    }

    public final c copy(N0 n00) {
        A.checkNotNullParameter(n00, "job");
        return new c(n00);
    }

    public static c copy$default(c c0, N0 n00, int v, Object object0) {
        if((v & 1) != 0) {
            n00 = c0.a;
        }
        return c0.copy(n00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? A.areEqual(this.a, ((c)object0).a) : false;
    }

    public final N0 getJob() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "InFlight(job=" + this.a + ")";
    }
}

