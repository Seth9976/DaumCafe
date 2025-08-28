package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class i implements a {
    public final E b;
    public final t0 c;
    public final m d;

    public i(m m0, E e0, t0 t00) {
        super();
        this.d = m0;
        this.b = e0;
        this.c = t00;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public x0 invoke() {
        return new l(this.d, this.b, this.c);
    }
}

