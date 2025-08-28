package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.d;
import m8.g;
import m8.l;

public abstract class F {
    public final g a;
    public final l b;
    public final o0 c;

    public F(g g0, l l0, o0 o00, s s0) {
        super();
        this.a = g0;
        this.b = l0;
        this.c = o00;
    }

    public abstract d debugFqName();

    public final g getNameResolver() {
        return this.a;
    }

    public final o0 getSource() {
        return this.c;
    }

    public final l getTypeTable() {
        return this.b;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + this.debugFqName();
    }
}

