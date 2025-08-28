package kotlin.reflect.jvm.internal.calls;

import T7.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

public final class b implements InvocationHandler {
    public final Class a;
    public final Map b;
    public final l c;
    public final l d;
    public final List e;

    public b(Class class0, Map map0, l l0, l l1, List list0) {
        super();
        this.a = class0;
        this.b = map0;
        this.c = l0;
        this.d = l1;
        this.e = list0;
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) {
        boolean z2;
        Class class0;
        Object object1 = this.a;
        A.checkNotNullParameter(object1, "$annotationClass");
        Map map0 = this.b;
        A.checkNotNullParameter(map0, "$values");
        l l0 = this.c;
        A.checkNotNullParameter(l0, "$toString$delegate");
        l l1 = this.d;
        A.checkNotNullParameter(l1, "$hashCode$delegate");
        List list0 = this.e;
        A.checkNotNullParameter(list0, "$methods");
        String s = method0.getName();
        if(s != null) {
            switch(s) {
                case "annotationType": {
                    return object1;
                }
                case "hashCode": {
                    return ((Number)l1.getValue()).intValue();
                }
                case "toString": {
                    return (String)l0.getValue();
                }
            }
        }
        boolean z = false;
        if(A.areEqual(s, "equals") && arr_object != null && arr_object.length == 1) {
            A.checkNotNullExpressionValue(arr_object, "args");
            Object object2 = b0.single(arr_object);
            Annotation annotation0 = object2 instanceof Annotation ? ((Annotation)object2) : null;
            if(annotation0 == null) {
                class0 = null;
            }
            else {
                d d0 = a.getAnnotationClass(annotation0);
                class0 = d0 == null ? null : a.getJavaClass(d0);
            }
            boolean z1 = true;
            if(A.areEqual(class0, object1)) {
                if(!(list0 instanceof Collection) || !list0.isEmpty()) {
                    for(Object object3: list0) {
                        Object object4 = map0.get(((Method)object3).getName());
                        Object object5 = ((Method)object3).invoke(object2, null);
                        if(object4 instanceof boolean[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.BooleanArray");
                            z2 = Arrays.equals(((boolean[])object4), ((boolean[])object5));
                        }
                        else if(object4 instanceof char[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.CharArray");
                            z2 = Arrays.equals(((char[])object4), ((char[])object5));
                        }
                        else if(object4 instanceof byte[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.ByteArray");
                            z2 = Arrays.equals(((byte[])object4), ((byte[])object5));
                        }
                        else if(object4 instanceof short[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.ShortArray");
                            z2 = Arrays.equals(((short[])object4), ((short[])object5));
                        }
                        else if(object4 instanceof int[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.IntArray");
                            z2 = Arrays.equals(((int[])object4), ((int[])object5));
                        }
                        else if(object4 instanceof float[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.FloatArray");
                            z2 = Arrays.equals(((float[])object4), ((float[])object5));
                        }
                        else if(object4 instanceof long[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.LongArray");
                            z2 = Arrays.equals(((long[])object4), ((long[])object5));
                        }
                        else if(object4 instanceof double[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.DoubleArray");
                            z2 = Arrays.equals(((double[])object4), ((double[])object5));
                        }
                        else if(object4 instanceof Object[]) {
                            A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.Array<*>");
                            z2 = Arrays.equals(((Object[])object4), ((Object[])object5));
                        }
                        else {
                            z2 = A.areEqual(object4, object5);
                        }
                        if(!z2) {
                            z1 = false;
                            break;
                        }
                    }
                }
                if(z1) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
        if(map0.containsKey(s)) {
            return map0.get(s);
        }
        StringBuilder stringBuilder0 = new StringBuilder("Method is not supported: ");
        stringBuilder0.append(method0);
        stringBuilder0.append(" (args: ");
        if(arr_object == null) {
            arr_object = new Object[0];
        }
        stringBuilder0.append(b0.toList(arr_object));
        stringBuilder0.append(')');
        throw new KotlinReflectionInternalError(stringBuilder0.toString());
    }
}

