package e7;

import androidx.compose.ui.contentcapture.a;
import com.squareup.moshi.C;
import com.squareup.moshi.D;
import com.squareup.moshi.E;
import com.squareup.moshi.H;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.h0;
import com.squareup.moshi.y0;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.s;

public abstract class f {
    public static final Class DEFAULT_CONSTRUCTOR_MARKER;
    public static final Type[] EMPTY_TYPE_ARRAY;
    public static final Set NO_ANNOTATIONS;
    public static final Class a;
    public static final Map b;

    static {
        Class class0;
        f.NO_ANNOTATIONS = Collections.emptySet();
        f.EMPTY_TYPE_ARRAY = new Type[0];
        try {
            class0 = null;
            class0 = Class.forName("kotlin.Metadata");
        }
        catch(ClassNotFoundException unused_ex) {
        }
        f.a = class0;
        f.DEFAULT_CONSTRUCTOR_MARKER = s.class;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(16);
        linkedHashMap0.put(Boolean.TYPE, Boolean.class);
        linkedHashMap0.put(Byte.TYPE, Byte.class);
        linkedHashMap0.put(Character.TYPE, Character.class);
        linkedHashMap0.put(Double.TYPE, Double.class);
        linkedHashMap0.put(Float.TYPE, Float.class);
        linkedHashMap0.put(Integer.TYPE, Integer.class);
        linkedHashMap0.put(Long.TYPE, Long.class);
        linkedHashMap0.put(Short.TYPE, Short.class);
        linkedHashMap0.put(Void.TYPE, Void.class);
        f.b = Collections.unmodifiableMap(linkedHashMap0);
    }

    public static void a(Type type0) {
        if(type0 instanceof Class && ((Class)type0).isPrimitive()) {
            throw new IllegalArgumentException("Unexpected primitive " + type0 + ". Use the boxed type.");
        }
    }

    public static Type b(Type type0, Class class0, Type type1, LinkedHashSet linkedHashSet0) {
        while(type1 instanceof TypeVariable) {
            TypeVariable typeVariable0 = (TypeVariable)type1;
            if(linkedHashSet0.contains(typeVariable0)) {
                return type1;
            }
            linkedHashSet0.add(typeVariable0);
            GenericDeclaration genericDeclaration0 = typeVariable0.getGenericDeclaration();
            Class class1 = genericDeclaration0 instanceof Class ? ((Class)genericDeclaration0) : null;
            if(class1 != null) {
                Type type2 = f.getGenericSupertype(type0, class0, class1);
                if(type2 instanceof ParameterizedType) {
                    TypeVariable[] arr_typeVariable = class1.getTypeParameters();
                    while(v < arr_typeVariable.length) {
                        if(typeVariable0.equals(arr_typeVariable[v])) {
                            type1 = ((ParameterizedType)type2).getActualTypeArguments()[v];
                            goto label_19;
                        }
                        ++v;
                    }
                    throw new NoSuchElementException();
                }
            }
            type1 = typeVariable0;
        label_19:
            v = 0;
            if(type1 == typeVariable0) {
                return type1;
            }
            if(false) {
                break;
            }
        }
        if(type1 instanceof Class && ((Class)type1).isArray()) {
            Class class2 = ((Class)type1).getComponentType();
            Type type3 = f.b(type0, class0, class2, linkedHashSet0);
            return class2 != type3 ? y0.arrayOf(type3) : ((Class)type1);
        }
        if(type1 instanceof GenericArrayType) {
            Type type4 = ((GenericArrayType)type1).getGenericComponentType();
            Type type5 = f.b(type0, class0, type4, linkedHashSet0);
            return type4 == type5 ? ((GenericArrayType)type1) : y0.arrayOf(type5);
        }
        if(type1 instanceof ParameterizedType) {
            Type type6 = ((ParameterizedType)type1).getOwnerType();
            Type type7 = f.b(type0, class0, type6, linkedHashSet0);
            boolean z = type7 != type6;
            Type[] arr_type = ((ParameterizedType)type1).getActualTypeArguments();
            int v1 = arr_type.length;
            while(v < v1) {
                Type type8 = f.b(type0, class0, arr_type[v], linkedHashSet0);
                if(type8 != arr_type[v]) {
                    if(!z) {
                        arr_type = (Type[])arr_type.clone();
                        z = true;
                    }
                    arr_type[v] = type8;
                }
                ++v;
            }
            return z ? new d(type7, ((ParameterizedType)type1).getRawType(), arr_type) : ((ParameterizedType)type1);
        }
        if(type1 instanceof WildcardType) {
            type1 = (WildcardType)type1;
            Type[] arr_type1 = ((WildcardType)type1).getLowerBounds();
            Type[] arr_type2 = ((WildcardType)type1).getUpperBounds();
            if(arr_type1.length == 1) {
                Type type9 = f.b(type0, class0, arr_type1[0], linkedHashSet0);
                if(type9 != arr_type1[0]) {
                    return y0.supertypeOf(type9);
                }
            }
            else if(arr_type2.length == 1) {
                Type type10 = f.b(type0, class0, arr_type2[0], linkedHashSet0);
                if(type10 != arr_type2[0]) {
                    return y0.subtypeOf(type10);
                }
            }
        }
        return type1;
    }

    public static Class boxIfPrimitive(Class class0) {
        Class class1 = (Class)f.b.get(class0);
        return class1 == null ? class0 : class1;
    }

    // 去混淆评级： 低(20)
    public static String c(Type type0) {
        return type0 instanceof Class ? ((Class)type0).getName() : type0.toString();
    }

    public static Type canonicalize(Type type0) {
        if(type0 instanceof Class) {
            return ((Class)type0).isArray() ? new c(f.canonicalize(((Class)type0).getComponentType())) : ((Class)type0);
        }
        if(type0 instanceof ParameterizedType) {
            return type0 instanceof d ? type0 : new d(((ParameterizedType)type0).getOwnerType(), ((ParameterizedType)type0).getRawType(), ((ParameterizedType)type0).getActualTypeArguments());
        }
        if(type0 instanceof GenericArrayType) {
            return type0 instanceof c ? type0 : new c(((GenericArrayType)type0).getGenericComponentType());
        }
        return !(type0 instanceof WildcardType) || type0 instanceof e ? type0 : new e(((WildcardType)type0).getUpperBounds(), ((WildcardType)type0).getLowerBounds());
    }

    public static C generatedAdapter(h0 h00, Type type0, Class class0) {
        Object[] arr_object;
        Constructor constructor0;
        Type[] arr_type;
        Class class4;
        Class class3;
        Class class1 = Type[].class;
        D d0 = (D)class0.getAnnotation(D.class);
        Class class2 = null;
        if(d0 != null && d0.generateAdapter()) {
            String s = y0.generatedJsonAdapterName(class0.getName());
            try {
                class3 = Class.forName(s, true, class0.getClassLoader());
                class4 = h0.class;
                goto label_10;
            }
            catch(ClassNotFoundException classNotFoundException0) {
                throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type0, classNotFoundException0);
            }
            catch(NoSuchMethodException noSuchMethodException0) {
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw new RuntimeException("Failed to access the generated JsonAdapter for " + type0, illegalAccessException0);
            }
            catch(InstantiationException instantiationException0) {
                throw new RuntimeException("Failed to instantiate the generated JsonAdapter for " + type0, instantiationException0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                throw f.rethrowCause(invocationTargetException0);
            }
            throw type0 instanceof ParameterizedType || class2.getTypeParameters().length == 0 ? new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type0, noSuchMethodException0) : new RuntimeException("Failed to find the generated JsonAdapter constructor for \'" + type0 + "\'. Suspiciously, the type was not parameterized but the target class \'" + class2.getCanonicalName() + "\' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", noSuchMethodException0);
        label_10:
            if(type0 instanceof ParameterizedType) {
                try {
                    try {
                        arr_type = ((ParameterizedType)type0).getActualTypeArguments();
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type0, classNotFoundException0);
                    }
                    catch(NoSuchMethodException noSuchMethodException0) {
                        class2 = class3;
                        throw type0 instanceof ParameterizedType || class2.getTypeParameters().length == 0 ? new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type0, noSuchMethodException0) : new RuntimeException("Failed to find the generated JsonAdapter constructor for \'" + type0 + "\'. Suspiciously, the type was not parameterized but the target class \'" + class2.getCanonicalName() + "\' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", noSuchMethodException0);
                    }
                    try {
                        constructor0 = class3.getDeclaredConstructor(class4, class1);
                        arr_object = new Object[]{h00, arr_type};
                        goto label_24;
                    }
                    catch(NoSuchMethodException unused_ex) {
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type0, classNotFoundException0);
                    }
                    try {
                        constructor0 = class3.getDeclaredConstructor(class1);
                        arr_object = new Object[]{arr_type};
                        goto label_24;
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type0, classNotFoundException0);
                    }
                    catch(NoSuchMethodException noSuchMethodException0) {
                        class2 = class3;
                        throw type0 instanceof ParameterizedType || class2.getTypeParameters().length == 0 ? new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type0, noSuchMethodException0) : new RuntimeException("Failed to find the generated JsonAdapter constructor for \'" + type0 + "\'. Suspiciously, the type was not parameterized but the target class \'" + class2.getCanonicalName() + "\' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", noSuchMethodException0);
                    }
                    try {
                    label_18:
                        Constructor constructor1 = class3.getDeclaredConstructor(class4);
                        arr_object = new Object[]{h00};
                        constructor0 = constructor1;
                        goto label_24;
                    }
                    catch(NoSuchMethodException unused_ex) {
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type0, classNotFoundException0);
                    }
                    try {
                        constructor0 = class3.getDeclaredConstructor(null);
                        arr_object = new Object[0];
                    label_24:
                        constructor0.setAccessible(true);
                        return ((C)constructor0.newInstance(arr_object)).nullSafe();
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type0, classNotFoundException0);
                    }
                    catch(NoSuchMethodException noSuchMethodException0) {
                        class2 = class3;
                        throw type0 instanceof ParameterizedType || class2.getTypeParameters().length == 0 ? new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type0, noSuchMethodException0) : new RuntimeException("Failed to find the generated JsonAdapter constructor for \'" + type0 + "\'. Suspiciously, the type was not parameterized but the target class \'" + class2.getCanonicalName() + "\' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", noSuchMethodException0);
                    }
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new RuntimeException("Failed to access the generated JsonAdapter for " + type0, illegalAccessException0);
                }
                catch(InstantiationException instantiationException0) {
                    throw new RuntimeException("Failed to instantiate the generated JsonAdapter for " + type0, instantiationException0);
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw f.rethrowCause(invocationTargetException0);
                }
            }
            else {
                goto label_18;
            }
            goto label_24;
        }
        return null;
    }

    public static Type getGenericSupertype(Type type0, Class class0, Class class1) {
        if(class1 == class0) {
            return type0;
        }
        if(class1.isInterface()) {
            Class[] arr_class = class0.getInterfaces();
            for(int v = 0; v < arr_class.length; ++v) {
                Class class2 = arr_class[v];
                if(class2 == class1) {
                    return class0.getGenericInterfaces()[v];
                }
                if(class1.isAssignableFrom(class2)) {
                    return f.getGenericSupertype(class0.getGenericInterfaces()[v], arr_class[v], class1);
                }
            }
        }
        if(!class0.isInterface()) {
            while(class0 != Object.class) {
                Class class3 = class0.getSuperclass();
                if(class3 == class1) {
                    return class0.getGenericSuperclass();
                }
                if(class1.isAssignableFrom(class3)) {
                    return f.getGenericSupertype(class0.getGenericSuperclass(), class3, class1);
                }
                class0 = class3;
            }
        }
        return class1;
    }

    private static String getKotlinMetadataClassName() [...] // Inlined contents

    public static boolean hasNullable(Annotation[] arr_annotation) {
        for(int v = 0; v < arr_annotation.length; ++v) {
            if(arr_annotation[v].annotationType().getSimpleName().equals("Nullable")) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAnnotationPresent(Set set0, Class class0) {
        if(set0.isEmpty()) {
            return false;
        }
        for(Object object0: set0) {
            if(((Annotation)object0).annotationType() == class0) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static boolean isKotlin(Class class0) {
        return f.a != null && class0.isAnnotationPresent(f.a);
    }

    // 去混淆评级： 低(35)
    public static boolean isPlatformType(Class class0) {
        String s = class0.getName();
        return s.startsWith("android.") || s.startsWith("androidx.") || s.startsWith("java.") || s.startsWith("javax.") || s.startsWith("kotlin.") || s.startsWith("kotlinx.") || s.startsWith("scala.");
    }

    public static Set jsonAnnotations(AnnotatedElement annotatedElement0) {
        return f.jsonAnnotations(annotatedElement0.getAnnotations());
    }

    public static Set jsonAnnotations(Annotation[] arr_annotation) {
        Set set0 = null;
        for(int v = 0; v < arr_annotation.length; ++v) {
            Annotation annotation0 = arr_annotation[v];
            if(annotation0.annotationType().isAnnotationPresent(E.class)) {
                if(set0 == null) {
                    set0 = new LinkedHashSet();
                }
                set0.add(annotation0);
            }
        }
        return set0 == null ? f.NO_ANNOTATIONS : Collections.unmodifiableSet(set0);
    }

    public static Constructor lookupDefaultsConstructor(Class class0) {
        if(f.DEFAULT_CONSTRUCTOR_MARKER == null) {
            throw new IllegalStateException("DefaultConstructorMarker not on classpath. Make sure the Kotlin stdlib is on the classpath.");
        }
        Constructor[] arr_constructor = class0.getDeclaredConstructors();
        for(int v = 0; v < arr_constructor.length; ++v) {
            Constructor constructor0 = arr_constructor[v];
            Class[] arr_class = constructor0.getParameterTypes();
            if(arr_class.length != 0 && arr_class[arr_class.length - 1].equals(f.DEFAULT_CONSTRUCTOR_MARKER)) {
                constructor0.setAccessible(true);
                return constructor0;
            }
        }
        throw new IllegalStateException("No defaults constructor found for " + class0);
    }

    public static JsonDataException missingProperty(String s, String s1, H h0) {
        String s2 = h0.getPath();
        if(s1.equals(s)) {
            return new JsonDataException("Required value \'" + s + "\' missing at " + s2);
        }
        StringBuilder stringBuilder0 = a.w("Required value \'", s, "\' (JSON name \'", s1, "\') missing at ");
        stringBuilder0.append(s2);
        return new JsonDataException(stringBuilder0.toString());
    }

    public static Type removeSubtypeWildcard(Type type0) {
        if(!(type0 instanceof WildcardType)) {
            return type0;
        }
        if(((WildcardType)type0).getLowerBounds().length != 0) {
            return type0;
        }
        Type[] arr_type = ((WildcardType)type0).getUpperBounds();
        if(arr_type.length != 1) {
            throw new IllegalArgumentException();
        }
        return arr_type[0];
    }

    public static Type resolve(Type type0, Class class0, Type type1) {
        return f.b(type0, class0, type1, new LinkedHashSet());
    }

    public static RuntimeException rethrowCause(InvocationTargetException invocationTargetException0) {
        Throwable throwable0 = invocationTargetException0.getTargetException();
        if(throwable0 instanceof RuntimeException) {
            throw (RuntimeException)throwable0;
        }
        if(!(throwable0 instanceof Error)) {
            throw new RuntimeException(throwable0);
        }
        throw (Error)throwable0;
    }

    // 去混淆评级： 低(20)
    public static String typeAnnotatedWithAnnotations(Type type0, Set set0) {
        return type0 + (set0.isEmpty() ? " (with no annotations)" : " annotated " + set0);
    }

    public static boolean typesMatch(Type type0, Type type1) {
        return y0.equals(type0, type1);
    }

    public static JsonDataException unexpectedNull(String s, String s1, H h0) {
        String s2 = h0.getPath();
        if(s1.equals(s)) {
            return new JsonDataException("Non-null value \'" + s + "\' was null at " + s2);
        }
        StringBuilder stringBuilder0 = a.w("Non-null value \'", s, "\' (JSON name \'", s1, "\') was null at ");
        stringBuilder0.append(s2);
        return new JsonDataException(stringBuilder0.toString());
    }
}

