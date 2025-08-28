package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.f;
import i8.x;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class n extends C implements f {
    public final Type a;
    public final C b;
    public final Collection c;

    public n(Type type0) {
        A.checkNotNullParameter(type0, "reflectType");
        C c0;
        super();
        this.a = type0;
        if(type0 instanceof GenericArrayType) {
            Type type1 = ((GenericArrayType)type0).getGenericComponentType();
            A.checkNotNullExpressionValue(type1, "genericComponentType");
            c0 = C.Factory.create(type1);
        }
        else if(type0 instanceof Class && ((Class)type0).isArray()) {
            Class class0 = ((Class)type0).getComponentType();
            A.checkNotNullExpressionValue(class0, "getComponentType()");
            c0 = C.Factory.create(class0);
        }
        else {
            throw new IllegalArgumentException("Not an array type (" + type0.getClass() + "): " + type0);
        }
        this.b = c0;
        this.c = h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.f
    public Collection getAnnotations() {
        return this.c;
    }

    @Override  // i8.f
    public x getComponentType() {
        return this.getComponentType();
    }

    public C getComponentType() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C
    public final Type getReflectType() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.f
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
}

