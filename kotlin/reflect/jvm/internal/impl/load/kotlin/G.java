package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class g implements P {
    public final h a;
    public final ArrayList b;

    public g(h h0, ArrayList arrayList0) {
        super();
        this.a = h0;
        this.b = arrayList0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public N visitAnnotation(c c0, o0 o00) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(o00, "source");
        return this.a.g(c0, o00, this.b);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public void visitEnd() {
    }
}

