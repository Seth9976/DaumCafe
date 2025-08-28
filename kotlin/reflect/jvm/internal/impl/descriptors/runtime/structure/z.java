package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.v;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public final class z extends C implements v {
    public final Class a;
    public final Collection b;

    public z(Class class0) {
        A.checkNotNullParameter(class0, "reflectType");
        super();
        this.a = class0;
        this.b = h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.v
    public Collection getAnnotations() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C
    public Type getReflectType() {
        return this.a;
    }

    // 去混淆评级： 低(20)
    @Override  // i8.v
    public PrimitiveType getType() {
        return A.areEqual(this.a, Void.TYPE) ? null : JvmPrimitiveType.get(this.a.getName()).getPrimitiveType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.v
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
}

