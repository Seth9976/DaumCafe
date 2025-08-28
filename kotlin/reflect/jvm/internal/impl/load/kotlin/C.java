package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;

public class c implements P {
    public final X a;
    public final ArrayList b;
    public final d c;

    public c(d d0, X x0) {
        A.checkNotNullParameter(x0, "signature");
        this.c = d0;
        super();
        this.a = x0;
        this.b = new ArrayList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public N visitAnnotation(kotlin.reflect.jvm.internal.impl.name.c c0, o0 o00) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(o00, "source");
        return this.c.a.g(c0, o00, this.b);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public void visitEnd() {
        ArrayList arrayList0 = this.b;
        if(!arrayList0.isEmpty()) {
            this.c.b.put(this.a, arrayList0);
        }
    }
}

