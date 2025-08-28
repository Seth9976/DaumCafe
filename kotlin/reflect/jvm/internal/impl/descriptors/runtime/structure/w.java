package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.b;
import i8.r;
import i8.x;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class w extends v implements r {
    public final Method a;

    public w(Method method0) {
        A.checkNotNullParameter(method0, "member");
        super();
        this.a = method0;
    }

    @Override  // i8.r
    public b getAnnotationParameterDefaultValue() {
        Object object0 = this.getMember().getDefaultValue();
        return object0 != null ? i.Factory.create(object0, null) : null;
    }

    @Override  // i8.r
    public boolean getHasAnnotationParameterDefaultValue() {
        return this.getAnnotationParameterDefaultValue() != null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v
    public Member getMember() {
        return this.getMember();
    }

    public Method getMember() {
        return this.a;
    }

    @Override  // i8.r
    public x getReturnType() {
        return this.getReturnType();
    }

    public C getReturnType() {
        Type type0 = this.getMember().getGenericReturnType();
        A.checkNotNullExpressionValue(type0, "member.genericReturnType");
        return C.Factory.create(type0);
    }

    @Override  // i8.r
    public List getTypeParameters() {
        TypeVariable[] arr_typeVariable = this.getMember().getTypeParameters();
        A.checkNotNullExpressionValue(arr_typeVariable, "member.typeParameters");
        List list0 = new ArrayList(arr_typeVariable.length);
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            list0.add(new D(arr_typeVariable[v]));
        }
        return list0;
    }

    @Override  // i8.r
    public List getValueParameters() {
        Type[] arr_type = this.getMember().getGenericParameterTypes();
        A.checkNotNullExpressionValue(arr_type, "member.genericParameterTypes");
        Annotation[][] arr2_annotation = this.getMember().getParameterAnnotations();
        A.checkNotNullExpressionValue(arr2_annotation, "member.parameterAnnotations");
        return this.a(arr_type, arr2_annotation, this.getMember().isVarArgs());
    }
}

