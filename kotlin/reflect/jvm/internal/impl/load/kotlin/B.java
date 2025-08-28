package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;

public final class b extends c implements S {
    public final d d;

    public b(d d0, X x0) {
        A.checkNotNullParameter(x0, "signature");
        this.d = d0;
        super(d0, x0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.S
    public N visitParameterAnnotation(int v, kotlin.reflect.jvm.internal.impl.name.c c0, o0 o00) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(o00, "source");
        X x0 = X.Companion.fromMethodSignatureAndParameterIndex(this.a, v);
        d d0 = this.d;
        List list0 = (List)d0.b.get(x0);
        if(list0 == null) {
            list0 = new ArrayList();
            d0.b.put(x0, list0);
        }
        return d0.a.g(c0, o00, list0);
    }
}

