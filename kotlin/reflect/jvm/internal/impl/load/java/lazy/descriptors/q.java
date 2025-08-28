package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import i8.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.L;

public abstract class q extends LazyJavaScope {
    public q(g g0) {
        A.checkNotNullParameter(g0, "c");
        super(g0, null, 2, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public void e(i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "result");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final k0 g() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final l i(r r0, ArrayList arrayList0, L l0, List list0) {
        A.checkNotNullParameter(r0, "method");
        A.checkNotNullParameter(arrayList0, "methodTypeParameters");
        A.checkNotNullParameter(l0, "returnType");
        A.checkNotNullParameter(list0, "valueParameters");
        return new l(l0, null, list0, arrayList0, false, h0.emptyList());
    }
}

