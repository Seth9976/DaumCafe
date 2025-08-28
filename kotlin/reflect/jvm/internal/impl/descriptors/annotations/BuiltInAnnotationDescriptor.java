package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import U7.a;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class BuiltInAnnotationDescriptor implements d {
    public final n a;
    public final kotlin.reflect.jvm.internal.impl.name.d b;
    public final Map c;
    public final l d;

    public BuiltInAnnotationDescriptor(n n0, kotlin.reflect.jvm.internal.impl.name.d d0, Map map0) {
        A.checkNotNullParameter(n0, "builtIns");
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(map0, "allValueArguments");
        super();
        this.a = n0;
        this.b = d0;
        this.c = map0;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor.type.2 builtInAnnotationDescriptor$type$20 = new a() {
            {
                BuiltInAnnotationDescriptor.this = builtInAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final T invoke() {
                return BuiltInAnnotationDescriptor.access$getBuiltIns$p(BuiltInAnnotationDescriptor.this).getBuiltInClassByFqName(BuiltInAnnotationDescriptor.this.getFqName()).getDefaultType();
            }
        };
        this.d = kotlin.n.lazy(LazyThreadSafetyMode.PUBLICATION, builtInAnnotationDescriptor$type$20);
    }

    public static final n access$getBuiltIns$p(BuiltInAnnotationDescriptor builtInAnnotationDescriptor0) {
        return builtInAnnotationDescriptor0.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public Map getAllValueArguments() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public kotlin.reflect.jvm.internal.impl.name.d getFqName() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public o0 getSource() {
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        return o0.NO_SOURCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public L getType() {
        Object object0 = this.d.getValue();
        A.checkNotNullExpressionValue(object0, "<get-type>(...)");
        return (L)object0;
    }
}

