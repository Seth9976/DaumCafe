package e8;

import T7.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.O;
import kotlin.reflect.jvm.internal.impl.load.kotlin.P;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.S;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static f a(Class class0) {
        int v = 0;
        while(class0.isArray()) {
            ++v;
            class0 = class0.getComponentType();
            A.checkNotNullExpressionValue(class0, "currentClass.componentType");
        }
        if(class0.isPrimitive()) {
            if(A.areEqual(class0, Void.TYPE)) {
                kotlin.reflect.jvm.internal.impl.name.c c0 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(r.unit.toSafe());
                A.checkNotNullExpressionValue(c0, "topLevel(StandardNames.FqNames.unit.toSafe())");
                return new f(c0, v);
            }
            PrimitiveType primitiveType0 = JvmPrimitiveType.get(class0.getName()).getPrimitiveType();
            A.checkNotNullExpressionValue(primitiveType0, "get(currentClass.name).primitiveType");
            if(v > 0) {
                kotlin.reflect.jvm.internal.impl.name.c c1 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(primitiveType0.getArrayTypeFqName());
                A.checkNotNullExpressionValue(c1, "topLevel(primitiveType.arrayTypeFqName)");
                return new f(c1, v - 1);
            }
            kotlin.reflect.jvm.internal.impl.name.c c2 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(primitiveType0.getTypeFqName());
            A.checkNotNullExpressionValue(c2, "topLevel(primitiveType.typeFqName)");
            return new f(c2, v);
        }
        kotlin.reflect.jvm.internal.impl.name.c c3 = ReflectClassUtilKt.getClassId(class0);
        d d0 = c3.asSingleFqName();
        A.checkNotNullExpressionValue(d0, "javaClassId.asSingleFqName()");
        kotlin.reflect.jvm.internal.impl.name.c c4 = kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.mapJavaToKotlin(d0);
        if(c4 != null) {
            c3 = c4;
        }
        return new f(c3, v);
    }

    public static void b(P p0, Annotation annotation0) {
        Class class0 = a.getJavaClass(a.getAnnotationClass(annotation0));
        N n0 = p0.visitAnnotation(ReflectClassUtilKt.getClassId(class0), new b(annotation0));
        if(n0 != null) {
            c.INSTANCE.getClass();
            c.c(n0, annotation0, class0);
        }
    }

    public static void c(N n0, Annotation annotation0, Class class0) {
        Object object0;
        Method[] arr_method = class0.getDeclaredMethods();
        A.checkNotNullExpressionValue(arr_method, "annotationType.declaredMethods");
        for(int v = 0; v < arr_method.length; ++v) {
            Method method0 = arr_method[v];
            try {
                object0 = method0.invoke(annotation0, null);
                A.checkNotNull(object0);
            }
            catch(IllegalAccessException unused_ex) {
                continue;
            }
            i i0 = i.identifier(method0.getName());
            A.checkNotNullExpressionValue(i0, "identifier(method.name)");
            Class class1 = object0.getClass();
            Class class2 = Class.class;
            if(A.areEqual(class1, class2)) {
                A.checkNotNull(object0, "null cannot be cast to non-null type java.lang.Class<*>");
                n0.visitClassLiteral(i0, c.a(((Class)object0)));
            }
            else if(j.access$getTYPES_ELIGIBLE_FOR_SIMPLE_VISIT$p().contains(class1)) {
                n0.visit(i0, object0);
            }
            else if(ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(class1)) {
                if(!class1.isEnum()) {
                    class1 = class1.getEnclosingClass();
                }
                A.checkNotNullExpressionValue(class1, "if (clazz.isEnum) clazz else clazz.enclosingClass");
                kotlin.reflect.jvm.internal.impl.name.c c0 = ReflectClassUtilKt.getClassId(class1);
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Enum<*>");
                i i1 = i.identifier(((Enum)object0).name());
                A.checkNotNullExpressionValue(i1, "identifier((value as Enum<*>).name)");
                n0.visitEnum(i0, c0, i1);
            }
            else {
                Class class3 = Annotation.class;
                if(class3.isAssignableFrom(class1)) {
                    Class[] arr_class = class1.getInterfaces();
                    A.checkNotNullExpressionValue(arr_class, "clazz.interfaces");
                    Class class4 = (Class)b0.single(arr_class);
                    A.checkNotNullExpressionValue(class4, "annotationClass");
                    N n1 = n0.visitAnnotation(i0, ReflectClassUtilKt.getClassId(class4));
                    if(n1 != null) {
                        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Annotation");
                        c.c(n1, ((Annotation)object0), class4);
                    }
                }
                else {
                    if(!class1.isArray()) {
                        throw new UnsupportedOperationException("Unsupported annotation argument value (" + class1 + "): " + object0);
                    }
                    O o0 = n0.visitArray(i0);
                    if(o0 != null) {
                        Class class5 = class1.getComponentType();
                        if(class5.isEnum()) {
                            A.checkNotNullExpressionValue(class5, "componentType");
                            kotlin.reflect.jvm.internal.impl.name.c c1 = ReflectClassUtilKt.getClassId(class5);
                            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] arr_object = (Object[])object0;
                            for(int v1 = 0; v1 < arr_object.length; ++v1) {
                                Object object1 = arr_object[v1];
                                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Enum<*>");
                                i i2 = i.identifier(((Enum)object1).name());
                                A.checkNotNullExpressionValue(i2, "identifier((element as Enum<*>).name)");
                                o0.visitEnum(c1, i2);
                            }
                        }
                        else if(A.areEqual(class5, class2)) {
                            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] arr_object1 = (Object[])object0;
                            for(int v2 = 0; v2 < arr_object1.length; ++v2) {
                                Object object2 = arr_object1[v2];
                                A.checkNotNull(object2, "null cannot be cast to non-null type java.lang.Class<*>");
                                o0.visitClassLiteral(c.a(((Class)object2)));
                            }
                        }
                        else if(class3.isAssignableFrom(class5)) {
                            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] arr_object2 = (Object[])object0;
                            for(int v3 = 0; v3 < arr_object2.length; ++v3) {
                                Object object3 = arr_object2[v3];
                                A.checkNotNullExpressionValue(class5, "componentType");
                                N n2 = o0.visitAnnotation(ReflectClassUtilKt.getClassId(class5));
                                if(n2 != null) {
                                    A.checkNotNull(object3, "null cannot be cast to non-null type kotlin.Annotation");
                                    c.c(n2, ((Annotation)object3), class5);
                                }
                            }
                        }
                        else {
                            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] arr_object3 = (Object[])object0;
                            for(int v4 = 0; v4 < arr_object3.length; ++v4) {
                                o0.visit(arr_object3[v4]);
                            }
                        }
                        o0.visitEnd();
                    }
                }
            }
        }
        n0.visitEnd();
    }

    public final void loadClassAnnotations(Class class0, P p0) {
        A.checkNotNullParameter(class0, "klass");
        A.checkNotNullParameter(p0, "visitor");
        Annotation[] arr_annotation = class0.getDeclaredAnnotations();
        A.checkNotNullExpressionValue(arr_annotation, "klass.declaredAnnotations");
        for(int v = 0; v < arr_annotation.length; ++v) {
            Annotation annotation0 = arr_annotation[v];
            A.checkNotNullExpressionValue(annotation0, "annotation");
            c.b(p0, annotation0);
        }
        p0.visitEnd();
    }

    public final void visitMembers(Class class0, Q q0) {
        int v6;
        Constructor[] arr_constructor1;
        A.checkNotNullParameter(class0, "klass");
        A.checkNotNullParameter(q0, "memberVisitor");
        Method[] arr_method = class0.getDeclaredMethods();
        A.checkNotNullExpressionValue(arr_method, "klass.declaredMethods");
        for(int v = 0; v < arr_method.length; ++v) {
            Method method0 = arr_method[v];
            i i0 = i.identifier(method0.getName());
            A.checkNotNullExpressionValue(i0, "identifier(method.name)");
            A.checkNotNullExpressionValue(method0, "method");
            S s0 = ((kotlin.reflect.jvm.internal.impl.load.kotlin.d)q0).visitMethod(i0, p.INSTANCE.methodDesc(method0));
            if(s0 != null) {
                Annotation[] arr_annotation = method0.getDeclaredAnnotations();
                A.checkNotNullExpressionValue(arr_annotation, "method.declaredAnnotations");
                for(int v1 = 0; v1 < arr_annotation.length; ++v1) {
                    Annotation annotation0 = arr_annotation[v1];
                    A.checkNotNullExpressionValue(annotation0, "annotation");
                    c.b(s0, annotation0);
                }
                Annotation[][] arr2_annotation = method0.getParameterAnnotations();
                A.checkNotNullExpressionValue(arr2_annotation, "method.parameterAnnotations");
                Annotation[][] arr2_annotation1 = arr2_annotation;
                for(int v2 = 0; v2 < arr2_annotation1.length; ++v2) {
                    Annotation[] arr_annotation1 = arr2_annotation1[v2];
                    A.checkNotNullExpressionValue(arr_annotation1, "annotations");
                    for(int v3 = 0; v3 < arr_annotation1.length; ++v3) {
                        Annotation annotation1 = arr_annotation1[v3];
                        Class class1 = a.getJavaClass(a.getAnnotationClass(annotation1));
                        kotlin.reflect.jvm.internal.impl.name.c c0 = ReflectClassUtilKt.getClassId(class1);
                        A.checkNotNullExpressionValue(annotation1, "annotation");
                        N n0 = ((kotlin.reflect.jvm.internal.impl.load.kotlin.b)s0).visitParameterAnnotation(v2, c0, new b(annotation1));
                        if(n0 != null) {
                            c.INSTANCE.getClass();
                            c.c(n0, annotation1, class1);
                        }
                    }
                }
                ((kotlin.reflect.jvm.internal.impl.load.kotlin.c)s0).visitEnd();
            }
        }
        Constructor[] arr_constructor = class0.getDeclaredConstructors();
        A.checkNotNullExpressionValue(arr_constructor, "klass.declaredConstructors");
        int v4 = arr_constructor.length;
        int v5 = 0;
        while(v5 < v4) {
            Constructor constructor0 = arr_constructor[v5];
            A.checkNotNullExpressionValue(constructor0, "constructor");
            String s1 = p.INSTANCE.constructorDesc(constructor0);
            S s2 = ((kotlin.reflect.jvm.internal.impl.load.kotlin.d)q0).visitMethod(k.INIT, s1);
            if(s2 == null) {
                arr_constructor1 = arr_constructor;
                v6 = v4;
            }
            else {
                Annotation[] arr_annotation2 = constructor0.getDeclaredAnnotations();
                A.checkNotNullExpressionValue(arr_annotation2, "constructor.declaredAnnotations");
                for(int v7 = 0; v7 < arr_annotation2.length; ++v7) {
                    Annotation annotation2 = arr_annotation2[v7];
                    A.checkNotNullExpressionValue(annotation2, "annotation");
                    c.b(s2, annotation2);
                }
                Annotation[][] arr2_annotation2 = constructor0.getParameterAnnotations();
                A.checkNotNullExpressionValue(arr2_annotation2, "parameterAnnotations");
                if(arr2_annotation2.length != 0) {
                    int v8 = constructor0.getParameterTypes().length - arr2_annotation2.length;
                    int v9 = arr2_annotation2.length;
                    for(int v10 = 0; v10 < v9; ++v10) {
                        Annotation[] arr_annotation3 = arr2_annotation2[v10];
                        A.checkNotNullExpressionValue(arr_annotation3, "annotations");
                        for(int v11 = 0; v11 < arr_annotation3.length; ++v11) {
                            Annotation annotation3 = arr_annotation3[v11];
                            Class class2 = a.getJavaClass(a.getAnnotationClass(annotation3));
                            kotlin.reflect.jvm.internal.impl.name.c c1 = ReflectClassUtilKt.getClassId(class2);
                            A.checkNotNullExpressionValue(annotation3, "annotation");
                            N n1 = ((kotlin.reflect.jvm.internal.impl.load.kotlin.b)s2).visitParameterAnnotation(v10 + v8, c1, new b(annotation3));
                            if(n1 != null) {
                                c.INSTANCE.getClass();
                                c.c(n1, annotation3, class2);
                            }
                        }
                    }
                }
                arr_constructor1 = arr_constructor;
                v6 = v4;
                ((kotlin.reflect.jvm.internal.impl.load.kotlin.c)s2).visitEnd();
            }
            ++v5;
            arr_constructor = arr_constructor1;
            v4 = v6;
        }
        Field[] arr_field = class0.getDeclaredFields();
        A.checkNotNullExpressionValue(arr_field, "klass.declaredFields");
        for(int v12 = 0; v12 < arr_field.length; ++v12) {
            Field field0 = arr_field[v12];
            i i1 = i.identifier(field0.getName());
            A.checkNotNullExpressionValue(i1, "identifier(field.name)");
            A.checkNotNullExpressionValue(field0, "field");
            P p0 = ((kotlin.reflect.jvm.internal.impl.load.kotlin.d)q0).visitField(i1, p.INSTANCE.fieldDesc(field0), null);
            if(p0 != null) {
                Annotation[] arr_annotation4 = field0.getDeclaredAnnotations();
                A.checkNotNullExpressionValue(arr_annotation4, "field.declaredAnnotations");
                for(int v13 = 0; v13 < arr_annotation4.length; ++v13) {
                    Annotation annotation4 = arr_annotation4[v13];
                    A.checkNotNullExpressionValue(annotation4, "annotation");
                    c.b(p0, annotation4);
                }
                p0.visitEnd();
            }
        }
    }
}

