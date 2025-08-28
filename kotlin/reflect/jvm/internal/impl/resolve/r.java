package kotlin.reflect.jvm.internal.impl.resolve;

import U7.l;
import kotlin.L;
import kotlin.reflect.jvm.internal.impl.descriptors.c;

public final class r implements l {
    public final k b;
    public final c c;

    public r(k k0, c c0) {
        super();
        this.b = k0;
        this.c = c0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }

    public L invoke(c c0) {
        this.b.inheritanceConflict(this.c, c0);
        return L.INSTANCE;
    }
}

