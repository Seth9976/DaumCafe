package e8;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.n;

public final class m {
    public static final l Companion;
    public final n a;
    public final a b;

    static {
        m.Companion = new l(null);
    }

    public m(n n0, a a0, s s0) {
        super();
        this.a = n0;
        this.b = a0;
    }

    public final n getDeserialization() {
        return this.a;
    }

    public final U getModule() {
        return this.a.getModuleDescriptor();
    }

    public final a getPackagePartScopeCache() {
        return this.b;
    }
}

