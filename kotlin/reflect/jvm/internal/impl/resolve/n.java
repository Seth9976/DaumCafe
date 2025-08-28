package kotlin.reflect.jvm.internal.impl.resolve;

import U7.l;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.m;

public final class n implements l {
    public final m b;

    public n(m m0) {
        super();
        this.b = m0;
    }

    public Boolean invoke(c c0) {
        return c0.getContainingDeclaration() == this.b;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }
}

