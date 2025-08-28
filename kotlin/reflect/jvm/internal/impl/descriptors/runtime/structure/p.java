package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.a;
import i8.i;
import i8.j;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class p extends C implements j {
    public final Type a;
    public final r b;

    public p(Type type0) {
        A.checkNotNullParameter(type0, "reflectType");
        ReflectJavaClass reflectJavaClass0;
        super();
        this.a = type0;
        Type type1 = this.getReflectType();
        if(type1 instanceof Class) {
            reflectJavaClass0 = new ReflectJavaClass(((Class)type1));
        }
        else if(type1 instanceof TypeVariable) {
            reflectJavaClass0 = new D(((TypeVariable)type1));
        }
        else if(type1 instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType)type1).getRawType();
            A.checkNotNull(type2, "null cannot be cast to non-null type java.lang.Class<*>");
            reflectJavaClass0 = new ReflectJavaClass(((Class)type2));
        }
        else {
            throw new IllegalStateException("Not a classifier type (" + type1.getClass() + "): " + type1);
        }
        this.b = reflectJavaClass0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.j
    public a findAnnotation(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.j
    public Collection getAnnotations() {
        return h0.emptyList();
    }

    @Override  // i8.j
    public i getClassifier() {
        return this.b;
    }

    @Override  // i8.j
    public String getClassifierQualifiedName() {
        throw new UnsupportedOperationException("Type not found: " + this.getReflectType());
    }

    @Override  // i8.j
    public String getPresentableText() {
        return this.getReflectType().toString();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C
    public Type getReflectType() {
        return this.a;
    }

    @Override  // i8.j
    public List getTypeArguments() {
        Iterable iterable0 = ReflectClassUtilKt.getParameterizedTypeArguments(this.getReflectType());
        B b0 = C.Factory;
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(b0.create(((Type)object0)));
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C, i8.j
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    @Override  // i8.j
    public boolean isRaw() {
        Type type0 = this.getReflectType();
        if(type0 instanceof Class) {
            TypeVariable[] arr_typeVariable = ((Class)type0).getTypeParameters();
            A.checkNotNullExpressionValue(arr_typeVariable, "getTypeParameters()");
            return arr_typeVariable.length != 0;
        }
        return false;
    }
}

