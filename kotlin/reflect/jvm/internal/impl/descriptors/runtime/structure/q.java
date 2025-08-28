package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.k;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class q extends v implements k {
    public final Constructor a;

    public q(Constructor constructor0) {
        A.checkNotNullParameter(constructor0, "member");
        super();
        this.a = constructor0;
    }

    public Constructor getMember() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v
    public Member getMember() {
        return this.getMember();
    }

    @Override  // i8.k
    public List getTypeParameters() {
        TypeVariable[] arr_typeVariable = this.getMember().getTypeParameters();
        A.checkNotNullExpressionValue(arr_typeVariable, "member.typeParameters");
        List list0 = new ArrayList(arr_typeVariable.length);
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            list0.add(new D(arr_typeVariable[v]));
        }
        return list0;
    }

    @Override  // i8.k
    public List getValueParameters() {
        Type[] arr_type = this.getMember().getGenericParameterTypes();
        A.checkNotNullExpressionValue(arr_type, "types");
        if(arr_type.length == 0) {
            return h0.emptyList();
        }
        Class class0 = this.getMember().getDeclaringClass();
        if(class0.getDeclaringClass() != null && !Modifier.isStatic(class0.getModifiers())) {
            arr_type = (Type[])G.copyOfRange(arr_type, 1, arr_type.length);
        }
        Annotation[][] arr2_annotation = this.getMember().getParameterAnnotations();
        if(arr2_annotation.length < arr_type.length) {
            throw new IllegalStateException("Illegal generic signature: " + this.getMember());
        }
        if(arr2_annotation.length > arr_type.length) {
            A.checkNotNullExpressionValue(arr2_annotation, "annotations");
            arr2_annotation = (Annotation[][])G.copyOfRange(arr2_annotation, arr2_annotation.length - arr_type.length, arr2_annotation.length);
        }
        A.checkNotNullExpressionValue(arr_type, "realTypes");
        A.checkNotNullExpressionValue(arr2_annotation, "realAnnotations");
        return this.a(arr_type, arr2_annotation, this.getMember().isVarArgs());
    }
}

