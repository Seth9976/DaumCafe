package kotlinx.serialization.internal;

import T7.a;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import kotlin.text.N;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.b;
import kotlinx.serialization.c;
import kotlinx.serialization.g;

public abstract class r0 {
    public static final b a(Object object0, b[] arr_b) {
        Throwable throwable0;
        Class[] arr_class1;
        try {
            if(arr_b.length == 0) {
                arr_class1 = new Class[0];
            }
            else {
                Class[] arr_class = new Class[arr_b.length];
                for(int v = 0; v < arr_b.length; ++v) {
                    arr_class[v] = b.class;
                }
                arr_class1 = arr_class;
            }
            Object object1 = object0.getClass().getDeclaredMethod("serializer", ((Class[])Arrays.copyOf(arr_class1, arr_class1.length))).invoke(object0, Arrays.copyOf(arr_b, arr_b.length));
            return object1 instanceof b ? ((b)object1) : null;
        label_13:
            throwable0 = invocationTargetException0.getCause();
            if(throwable0 == null) {
                throw invocationTargetException0;
            }
        }
        catch(NoSuchMethodException unused_ex) {
            return null;
        }
        catch(InvocationTargetException invocationTargetException0) {
            goto label_13;
        }
        String s = throwable0.getMessage();
        if(s == null) {
            s = invocationTargetException0.getMessage();
        }
        throw new InvocationTargetException(throwable0, s);
    }

    public static final b compiledSerializerImpl(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        return r0.constructSerializerForGivenTypeArgs(d0, new b[0]);
    }

    public static final b constructSerializerForGivenTypeArgs(Class class0, b[] arr_b) {
        b b3;
        Object object4;
        Object object3;
        Class class4;
        b b2;
        Object object0;
        A.checkNotNullParameter(class0, "<this>");
        A.checkNotNullParameter(arr_b, "args");
        Class class1 = c.class;
        Class class2 = g.class;
        if(class0.isEnum() && class0.getAnnotation(class2) == null && class0.getAnnotation(class1) == null) {
            Object[] arr_object = class0.getEnumConstants();
            String s = class0.getCanonicalName();
            A.checkNotNullExpressionValue(s, "getCanonicalName(...)");
            A.checkNotNull(arr_object, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
            return new EnumSerializer(s, ((Enum[])arr_object));
        }
        Class class3 = PolymorphicSerializer.class;
        if(class0.isInterface()) {
            g g0 = (g)class0.getAnnotation(class2);
            b b0 = g0 == null || A.areEqual(G.getOrCreateKotlinClass(g0.with()), G.getOrCreateKotlinClass(class3)) ? new PolymorphicSerializer(a.getKotlinClass(class0)) : null;
            if(b0 != null) {
                return b0;
            }
        }
        b[] arr_b1 = (b[])Arrays.copyOf(arr_b, arr_b.length);
        try {
            Field field0 = class0.getDeclaredField("Companion");
            field0.setAccessible(true);
            object0 = null;
            object0 = field0.get(null);
        }
        catch(Throwable unused_ex) {
        }
        b b1 = object0 == null ? null : r0.a(object0, ((b[])Arrays.copyOf(arr_b1, arr_b1.length)));
        if(b1 != null) {
            return b1;
        }
        String s1 = class0.getCanonicalName();
        if(s1 == null || N.startsWith$default(s1, "java.", false, 2, null) || N.startsWith$default(s1, "kotlin.", false, 2, null)) {
            b2 = null;
        }
        else {
            Field[] arr_field = class0.getDeclaredFields();
            A.checkNotNullExpressionValue(arr_field, "getDeclaredFields(...)");
            Field field1 = null;
            int v = 0;
            boolean z = false;
            while(v < arr_field.length) {
                Field field2 = arr_field[v];
                if(A.areEqual(field2.getName(), "INSTANCE") && A.areEqual(field2.getType(), class0) && Modifier.isStatic(field2.getModifiers())) {
                    if(!z) {
                        z = true;
                        field1 = field2;
                        goto label_43;
                    }
                    field1 = null;
                    goto label_47;
                }
            label_43:
                ++v;
            }
            if(!z) {
                field1 = null;
            }
        label_47:
            if(field1 == null) {
                b2 = null;
            }
            else {
                Object object1 = field1.get(null);
                Method[] arr_method = class0.getMethods();
                A.checkNotNullExpressionValue(arr_method, "getMethods(...)");
                Method method0 = null;
                int v1 = 0;
                boolean z1 = false;
                while(v1 < arr_method.length) {
                    Method method1 = arr_method[v1];
                    if(A.areEqual(method1.getName(), "serializer")) {
                        Class[] arr_class = method1.getParameterTypes();
                        A.checkNotNullExpressionValue(arr_class, "getParameterTypes(...)");
                        if(arr_class.length == 0 && A.areEqual(method1.getReturnType(), b.class)) {
                            if(!z1) {
                                method0 = method1;
                                z1 = true;
                                goto label_66;
                            }
                            method0 = null;
                            goto label_70;
                        }
                    }
                label_66:
                    ++v1;
                }
                if(!z1) {
                    method0 = null;
                }
            label_70:
                if(method0 == null) {
                    b2 = null;
                }
                else {
                    Object object2 = method0.invoke(object1, null);
                    b2 = object2 instanceof b ? ((b)object2) : null;
                }
            }
        }
        if(b2 != null) {
            return b2;
        }
        b[] arr_b2 = (b[])Arrays.copyOf(arr_b, arr_b.length);
        Class[] arr_class1 = class0.getDeclaredClasses();
        A.checkNotNullExpressionValue(arr_class1, "getDeclaredClasses(...)");
        for(int v2 = 0; true; ++v2) {
            class4 = null;
            if(v2 >= arr_class1.length) {
                break;
            }
            Class class5 = arr_class1[v2];
            if(class5.getAnnotation(i0.class) != null) {
                class4 = class5;
                break;
            }
        }
        if(class4 == null) {
            object3 = null;
        }
        else {
            String s2 = class4.getSimpleName();
            A.checkNotNullExpressionValue(s2, "getSimpleName(...)");
            try {
                Field field3 = class0.getDeclaredField(s2);
                field3.setAccessible(true);
                object3 = null;
                object3 = field3.get(null);
            }
            catch(Throwable unused_ex) {
            }
        }
        if(object3 == null) {
            try {
            label_109:
                Class[] arr_class2 = class0.getDeclaredClasses();
                A.checkNotNullExpressionValue(arr_class2, "getDeclaredClasses(...)");
                Class class6 = null;
                int v3 = 0;
                boolean z2 = false;
                while(v3 < arr_class2.length) {
                    Class class7 = arr_class2[v3];
                    if(A.areEqual(class7.getSimpleName(), "$serializer")) {
                        if(z2) {
                            class6 = null;
                            goto label_126;
                        }
                        z2 = true;
                        class6 = class7;
                    }
                    ++v3;
                }
                if(!z2) {
                    class6 = null;
                }
            label_126:
                if(class6 == null) {
                    object4 = null;
                }
                else {
                    Field field4 = class6.getField("INSTANCE");
                    object4 = field4 == null ? null : field4.get(null);
                }
                b3 = object4 instanceof b ? ((b)object4) : null;
            }
            catch(NoSuchFieldException unused_ex) {
                b3 = null;
            }
        }
        else {
            b3 = r0.a(object3, ((b[])Arrays.copyOf(arr_b2, arr_b2.length)));
            if(b3 == null) {
                goto label_109;
            }
        }
        if(b3 != null) {
            return b3;
        }
        if(class0.getAnnotation(class1) == null) {
            g g1 = (g)class0.getAnnotation(class2);
            if(g1 == null || !A.areEqual(G.getOrCreateKotlinClass(g1.with()), G.getOrCreateKotlinClass(class3))) {
                return null;
            }
        }
        return new PolymorphicSerializer(a.getKotlinClass(class0));
    }

    public static final b constructSerializerForGivenTypeArgs(d d0, b[] arr_b) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(arr_b, "args");
        return r0.constructSerializerForGivenTypeArgs(a.getJavaClass(d0), ((b[])Arrays.copyOf(arr_b, arr_b.length)));
    }

    public static final Object getChecked(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object[v];
    }

    public static final boolean getChecked(boolean[] arr_z, int v) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z[v];
    }

    public static final boolean isReferenceArray(d d0) {
        A.checkNotNullParameter(d0, "rootClass");
        return a.getJavaClass(d0).isArray();
    }

    public static final Void platformSpecificSerializerNotRegistered(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        s0.serializerNotRegistered(d0);
        throw new KotlinNothingValueException();
    }

    public static final Void serializerNotRegistered(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        throw new SerializationException(s0.notRegisteredMessage(a.getKotlinClass(class0)));
    }

    public static final Object[] toNativeArrayImpl(ArrayList arrayList0, d d0) {
        A.checkNotNullParameter(arrayList0, "<this>");
        A.checkNotNullParameter(d0, "eClass");
        Object object0 = Array.newInstance(a.getJavaClass(d0), arrayList0.size());
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] arr_object = arrayList0.toArray(((Object[])object0));
        A.checkNotNullExpressionValue(arr_object, "toArray(...)");
        return arr_object;
    }
}

