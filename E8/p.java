package e8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

public final class p {
    public static final p INSTANCE;

    static {
        p.INSTANCE = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String constructorDesc(Constructor constructor0) {
        A.checkNotNullParameter(constructor0, "constructor");
        StringBuilder stringBuilder0 = new StringBuilder("(");
        Class[] arr_class = constructor0.getParameterTypes();
        A.checkNotNullExpressionValue(arr_class, "constructor.parameterTypes");
        for(int v = 0; v < arr_class.length; ++v) {
            Class class0 = arr_class[v];
            A.checkNotNullExpressionValue(class0, "parameterType");
            stringBuilder0.append(ReflectClassUtilKt.getDesc(class0));
        }
        stringBuilder0.append(")V");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "sb.toString()");
        return s;
    }

    public final String fieldDesc(Field field0) {
        A.checkNotNullParameter(field0, "field");
        Class class0 = field0.getType();
        A.checkNotNullExpressionValue(class0, "field.type");
        return ReflectClassUtilKt.getDesc(class0);
    }

    public final String methodDesc(Method method0) {
        A.checkNotNullParameter(method0, "method");
        StringBuilder stringBuilder0 = new StringBuilder("(");
        Class[] arr_class = method0.getParameterTypes();
        A.checkNotNullExpressionValue(arr_class, "method.parameterTypes");
        for(int v = 0; v < arr_class.length; ++v) {
            Class class0 = arr_class[v];
            A.checkNotNullExpressionValue(class0, "parameterType");
            stringBuilder0.append(ReflectClassUtilKt.getDesc(class0));
        }
        stringBuilder0.append(")");
        Class class1 = method0.getReturnType();
        A.checkNotNullExpressionValue(class1, "method.returnType");
        stringBuilder0.append(ReflectClassUtilKt.getDesc(class1));
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "sb.toString()");
        return s;
    }
}

