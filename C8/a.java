package c8;

import java.util.Collection;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class a implements b {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c8.b
    public Collection getConstructors(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        return h0.emptyList();
    }

    @Override  // c8.b
    public Collection getFunctions(i i0, f f0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(f0, "classDescriptor");
        return h0.emptyList();
    }

    @Override  // c8.b
    public Collection getFunctionsNames(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        return h0.emptyList();
    }

    @Override  // c8.b
    public Collection getSupertypes(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        return h0.emptyList();
    }
}

