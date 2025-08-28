package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.b;
import kotlin.jvm.internal.s;

public abstract class i implements b {
    public static final h Factory;
    public final kotlin.reflect.jvm.internal.impl.name.i a;

    static {
        i.Factory = new h(null);
    }

    public i(kotlin.reflect.jvm.internal.impl.name.i i0, s s0) {
        super();
        this.a = i0;
    }

    @Override  // i8.b
    public kotlin.reflect.jvm.internal.impl.name.i getName() {
        return this.a;
    }
}

