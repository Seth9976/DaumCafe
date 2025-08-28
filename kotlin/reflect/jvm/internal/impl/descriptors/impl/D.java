package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;

public final class d implements a {
    public final e b;

    public d(e e0) {
        super();
        this.b = e0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public k0 invoke() {
        return new G(this.b);
    }
}

