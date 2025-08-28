package T7;

import java.lang.annotation.Annotation;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.o;
import kotlin.reflect.d;

public abstract class a {
    public static final d getAnnotationClass(Annotation annotation0) {
        A.checkNotNullParameter(annotation0, "<this>");
        Class class0 = annotation0.annotationType();
        A.checkNotNullExpressionValue(class0, "annotationType(...)");
        d d0 = a.getKotlinClass(class0);
        A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return d0;
    }

    public static void getDeclaringJavaClass$annotations(Enum enum0) {
    }

    public static final Class getJavaClass(Object object0) {
        A.checkNotNullParameter(object0, "<this>");
        Class class0 = object0.getClass();
        A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>");
        return class0;
    }

    public static final Class getJavaClass(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Class class0 = ((o)d0).getJClass();
        A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return class0;
    }

    public static void getJavaClass$annotations(d d0) {
    }

    public static final Class getJavaObjectType(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Class class0 = ((o)d0).getJClass();
        if(!class0.isPrimitive()) {
            A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return class0;
        }
        switch(class0.getName()) {
            case "boolean": {
                class0 = Boolean.class;
                break;
            }
            case "byte": {
                class0 = Byte.class;
                break;
            }
            case "char": {
                class0 = Character.class;
                break;
            }
            case "double": {
                class0 = Double.class;
                break;
            }
            case "float": {
                class0 = Float.class;
                break;
            }
            case "int": {
                class0 = Integer.class;
                break;
            }
            case "long": {
                class0 = Long.class;
                break;
            }
            case "short": {
                class0 = Short.class;
                break;
            }
            case "void": {
                class0 = Void.class;
            }
        }
        A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return class0;
    }

    public static final Class getJavaPrimitiveType(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Class class0 = ((o)d0).getJClass();
        if(class0.isPrimitive()) {
            A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return class0;
        }
        switch(class0.getName()) {
            case "java.lang.Boolean": {
                return Boolean.TYPE;
            }
            case "java.lang.Byte": {
                return Byte.TYPE;
            }
            case "java.lang.Character": {
                return Character.TYPE;
            }
            case "java.lang.Double": {
                return Double.TYPE;
            }
            case "java.lang.Float": {
                return Float.TYPE;
            }
            case "java.lang.Integer": {
                return Integer.TYPE;
            }
            case "java.lang.Long": {
                return Long.TYPE;
            }
            case "java.lang.Short": {
                return Short.TYPE;
            }
            case "java.lang.Void": {
                return Void.TYPE;
            }
            default: {
                return null;
            }
        }
    }

    public static final d getKotlinClass(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        return G.getOrCreateKotlinClass(class0);
    }

    public static final Class getRuntimeClassOfKClassInstance(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Class class0 = d0.getClass();
        A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<kotlin.reflect.KClass<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>>");
        return class0;
    }

    @f
    public static void getRuntimeClassOfKClassInstance$annotations(d d0) {
    }

    public static final boolean isArrayOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.reifiedOperationMarker(4, "T");
        Class class0 = arr_object.getClass().getComponentType();
        return Object.class.isAssignableFrom(class0);
    }
}

