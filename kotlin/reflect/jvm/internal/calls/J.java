package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class j extends D {
    public j(Constructor constructor0) {
        A.checkNotNullParameter(constructor0, "constructor");
        Class class0 = constructor0.getDeclaringClass();
        A.checkNotNullExpressionValue(class0, "constructor.declaringClass");
        Class class1 = constructor0.getDeclaringClass();
        Class class2 = class1.getDeclaringClass();
        Class class3 = class2 == null || Modifier.isStatic(class1.getModifiers()) ? null : class2;
        Type[] arr_type = constructor0.getGenericParameterTypes();
        A.checkNotNullExpressionValue(arr_type, "constructor.genericParameterTypes");
        super(constructor0, class0, class3, arr_type, null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.D
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        return ((Constructor)this.getMember()).newInstance(Arrays.copyOf(arr_object, arr_object.length));
    }
}

