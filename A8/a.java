package a8;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.load.java.E;
import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.P;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class a implements P {
    public final Ref.BooleanRef a;

    public a(Ref.BooleanRef ref$BooleanRef0) {
        super();
        this.a = ref$BooleanRef0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public N visitAnnotation(c c0, o0 o00) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(o00, "source");
        if(A.areEqual(c0, E.INSTANCE.getREPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION())) {
            this.a.element = true;
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public void visitEnd() {
    }
}

