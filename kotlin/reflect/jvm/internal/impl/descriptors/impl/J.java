package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

public final class j implements a {
    public final k b;

    public j(k k0) {
        super();
        this.b = k0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public o invoke() {
        return TypeIntersectionScope.create(("Scope for type parameter " + this.b.b.asString()), this.b.c.getUpperBounds());
    }
}

