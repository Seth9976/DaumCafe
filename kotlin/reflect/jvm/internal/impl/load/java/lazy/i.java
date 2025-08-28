package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import i8.g;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import r8.c;

public final class i implements h {
    public c resolver;

    public i() {
        super();
    }

    public final c getResolver() {
        c c0 = this.resolver;
        if(c0 != null) {
            return c0;
        }
        A.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.h
    public f resolveClass(g g0) {
        A.checkNotNullParameter(g0, "javaClass");
        return this.getResolver().resolveClass(g0);
    }

    public final void setResolver(c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.resolver = c0;
    }
}

