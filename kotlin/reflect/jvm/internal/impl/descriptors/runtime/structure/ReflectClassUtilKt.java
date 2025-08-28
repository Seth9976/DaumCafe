package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import T7.a;
import U7.b;
import U7.c;
import U7.e;
import U7.f;
import U7.g;
import U7.h;
import U7.i;
import U7.j;
import U7.k;
import U7.l;
import U7.m;
import U7.n;
import U7.o;
import U7.p;
import U7.q;
import U7.r;
import U7.s;
import U7.u;
import U7.v;
import U7.w;
import androidx.compose.animation.j0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.t;
import kotlin.text.N;

public abstract class ReflectClassUtilKt {
    public static final List a;
    public static final Map b;
    public static final Map c;
    public static final Map d;

    static {
        d d0 = G.getOrCreateKotlinClass(Boolean.TYPE);
        d d1 = G.getOrCreateKotlinClass(Byte.TYPE);
        d d2 = G.getOrCreateKotlinClass(Character.TYPE);
        d d3 = G.getOrCreateKotlinClass(Double.TYPE);
        d d4 = G.getOrCreateKotlinClass(Float.TYPE);
        d d5 = G.getOrCreateKotlinClass(Integer.TYPE);
        d d6 = G.getOrCreateKotlinClass(Long.TYPE);
        d d7 = G.getOrCreateKotlinClass(Short.TYPE);
        d[] arr_d = new d[8];
        int v = 0;
        arr_d[0] = d0;
        arr_d[1] = d1;
        arr_d[2] = d2;
        arr_d[3] = d3;
        arr_d[4] = d4;
        arr_d[5] = d5;
        arr_d[6] = d6;
        arr_d[7] = d7;
        List list0 = h0.listOf(arr_d);
        ReflectClassUtilKt.a = list0;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(t.to(a.getJavaObjectType(((d)object0)), a.getJavaPrimitiveType(((d)object0))));
        }
        ReflectClassUtilKt.b = G0.toMap(arrayList0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(ReflectClassUtilKt.a, 10));
        for(Object object1: ReflectClassUtilKt.a) {
            arrayList1.add(t.to(a.getJavaPrimitiveType(((d)object1)), a.getJavaObjectType(((d)object1))));
        }
        ReflectClassUtilKt.c = G0.toMap(arrayList1);
        Iterable iterable0 = h0.listOf(new Class[]{U7.a.class, l.class, p.class, q.class, r.class, s.class, U7.t.class, u.class, v.class, w.class, b.class, c.class, U7.d.class, e.class, f.class, g.class, h.class, i.class, j.class, k.class, m.class, n.class, o.class});
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object2: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList2.add(t.to(((Class)object2), v));
            ++v;
        }
        ReflectClassUtilKt.d = G0.toMap(arrayList2);
    }

    public static final kotlin.reflect.jvm.internal.impl.name.c getClassId(Class class0) {
        kotlin.reflect.jvm.internal.impl.name.c c1;
        A.checkNotNullParameter(class0, "<this>");
        if(class0.isPrimitive()) {
            throw new IllegalArgumentException("Can\'t compute ClassId for primitive type: " + class0);
        }
        if(class0.isArray()) {
            throw new IllegalArgumentException("Can\'t compute ClassId for array type: " + class0);
        }
        if(class0.getEnclosingMethod() == null && class0.getEnclosingConstructor() == null) {
            String s = class0.getSimpleName();
            A.checkNotNullExpressionValue(s, "simpleName");
            if(s.length() != 0) {
                Class class1 = class0.getDeclaringClass();
                if(class1 == null) {
                    c1 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(new kotlin.reflect.jvm.internal.impl.name.d(class0.getName()));
                }
                else {
                    kotlin.reflect.jvm.internal.impl.name.c c0 = ReflectClassUtilKt.getClassId(class1);
                    if(c0 == null) {
                        c1 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(new kotlin.reflect.jvm.internal.impl.name.d(class0.getName()));
                    }
                    else {
                        c1 = c0.createNestedClassId(kotlin.reflect.jvm.internal.impl.name.i.identifier(class0.getSimpleName()));
                        if(c1 == null) {
                            c1 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(new kotlin.reflect.jvm.internal.impl.name.d(class0.getName()));
                        }
                    }
                }
                A.checkNotNullExpressionValue(c1, "declaringClass?.classId?…Id.topLevel(FqName(name))");
                return c1;
            }
        }
        kotlin.reflect.jvm.internal.impl.name.d d0 = new kotlin.reflect.jvm.internal.impl.name.d(class0.getName());
        return new kotlin.reflect.jvm.internal.impl.name.c(d0.parent(), kotlin.reflect.jvm.internal.impl.name.d.topLevel(d0.shortName()), true);
    }

    public static final String getDesc(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        if(class0.isPrimitive()) {
            switch(class0.getName()) {
                case "boolean": {
                    return "Z";
                }
                case "byte": {
                    return "B";
                }
                case "char": {
                    return "C";
                }
                case "double": {
                    return "D";
                }
                case "float": {
                    return "F";
                }
                case "int": {
                    return "I";
                }
                case "long": {
                    return "J";
                }
                case "short": {
                    return "S";
                }
                case "void": {
                    return "V";
                }
                default: {
                    throw new IllegalArgumentException("Unsupported primitive type: " + class0);
                }
            }
        }
        if(class0.isArray()) {
            String s = class0.getName();
            A.checkNotNullExpressionValue(s, "name");
            return N.replace$default(s, '.', '/', false, 4, null);
        }
        StringBuilder stringBuilder0 = new StringBuilder("L");
        String s1 = class0.getName();
        A.checkNotNullExpressionValue(s1, "name");
        return j0.q(stringBuilder0, N.replace$default(s1, '.', '/', false, 4, null), ';');
    }

    public static final Integer getFunctionClassArity(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        return (Integer)ReflectClassUtilKt.d.get(class0);
    }

    public static final List getParameterizedTypeArguments(Type type0) {
        A.checkNotNullParameter(type0, "<this>");
        if(!(type0 instanceof ParameterizedType)) {
            return h0.emptyList();
        }
        if(((ParameterizedType)type0).getOwnerType() == null) {
            Type[] arr_type = ((ParameterizedType)type0).getActualTypeArguments();
            A.checkNotNullExpressionValue(arr_type, "actualTypeArguments");
            return b0.toList(arr_type);
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMap(SequencesKt__SequencesKt.generateSequence(type0, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.1.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.2.INSTANCE));

        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ParameterizedType)object0));
            }

            public final ParameterizedType invoke(ParameterizedType parameterizedType0) {
                A.checkNotNullParameter(parameterizedType0, "it");
                Type type0 = parameterizedType0.getOwnerType();
                return type0 instanceof ParameterizedType ? ((ParameterizedType)type0) : null;
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.parameterizedTypeArguments.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ParameterizedType)object0));
            }

            public final kotlin.sequences.t invoke(ParameterizedType parameterizedType0) {
                A.checkNotNullParameter(parameterizedType0, "it");
                Type[] arr_type = parameterizedType0.getActualTypeArguments();
                A.checkNotNullExpressionValue(arr_type, "it.actualTypeArguments");
                return b0.asSequence(arr_type);
            }
        }

    }

    public static final Class getPrimitiveByWrapper(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        return (Class)ReflectClassUtilKt.b.get(class0);
    }

    public static final ClassLoader getSafeClassLoader(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        ClassLoader classLoader0 = class0.getClassLoader();
        if(classLoader0 == null) {
            classLoader0 = ClassLoader.getSystemClassLoader();
            A.checkNotNullExpressionValue(classLoader0, "getSystemClassLoader()");
        }
        return classLoader0;
    }

    public static final Class getWrapperByPrimitive(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        return (Class)ReflectClassUtilKt.c.get(class0);
    }

    public static final boolean isEnumClassOrSpecializedEnumEntryClass(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        return Enum.class.isAssignableFrom(class0);
    }
}

