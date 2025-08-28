package androidx.compose.runtime;

import U7.a;
import kotlin.KotlinNothingValueException;
import kotlin.l;
import kotlin.n;

public final class q0 implements f2 {
    public static final int $stable = 8;
    public final l a;

    public q0(a a0) {
        super();
        this.a = n.lazy(a0);
    }

    @Override  // androidx.compose.runtime.f2
    public Object readValue(S0 s00) {
        return this.a.getValue();
    }

    @Override  // androidx.compose.runtime.f2
    public a1 toProvided(B b0) {
        t.composeRuntimeError("Cannot produce a provider from a lazy value holder");
        throw new KotlinNothingValueException();
    }
}

