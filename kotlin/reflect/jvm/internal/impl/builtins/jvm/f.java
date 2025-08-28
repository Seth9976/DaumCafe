package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.name.l;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.M;
import kotlin.text.T;

public final class f {
    public static final f INSTANCE;
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final c e;
    public static final d f;
    public static final c g;
    public static final HashMap h;
    public static final HashMap i;
    public static final HashMap j;
    public static final HashMap k;
    public static final HashMap l;
    public static final HashMap m;
    public static final List n;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.a = FunctionClassKind.Function.getPackageFqName().toString() + '.' + FunctionClassKind.Function.getClassNamePrefix();
        f.b = FunctionClassKind.KFunction.getPackageFqName().toString() + '.' + FunctionClassKind.KFunction.getClassNamePrefix();
        f.c = FunctionClassKind.SuspendFunction.getPackageFqName().toString() + '.' + FunctionClassKind.SuspendFunction.getClassNamePrefix();
        f.d = FunctionClassKind.KSuspendFunction.getPackageFqName().toString() + '.' + FunctionClassKind.KSuspendFunction.getClassNamePrefix();
        c c0 = c.topLevel(new d("kotlin.jvm.functions.FunctionN"));
        A.checkNotNullExpressionValue(c0, "topLevel(FqName(\"kotlin.jvm.functions.FunctionN\"))");
        f.e = c0;
        d d0 = c0.asSingleFqName();
        A.checkNotNullExpressionValue(d0, "FUNCTION_N_CLASS_ID.asSingleFqName()");
        f.f = d0;
        f.g = l.INSTANCE.getKFunction();
        l.INSTANCE.getKClass();
        f.e(Class.class);
        f.h = new HashMap();
        f.i = new HashMap();
        f.j = new HashMap();
        f.k = new HashMap();
        f.l = new HashMap();
        f.m = new HashMap();
        c c1 = c.topLevel(r.iterable);
        A.checkNotNullExpressionValue(c1, "topLevel(FqNames.iterable)");
        d d1 = c1.getPackageFqName();
        d d2 = c1.getPackageFqName();
        A.checkNotNullExpressionValue(d2, "kotlinReadOnly.packageFqName");
        c c2 = new c(d1, h.tail(r.mutableIterable, d2), false);
        e e0 = new e(f.e(Iterable.class), c1, c2);
        c c3 = c.topLevel(r.iterator);
        A.checkNotNullExpressionValue(c3, "topLevel(FqNames.iterator)");
        d d3 = c3.getPackageFqName();
        d d4 = c3.getPackageFqName();
        A.checkNotNullExpressionValue(d4, "kotlinReadOnly.packageFqName");
        c c4 = new c(d3, h.tail(r.mutableIterator, d4), false);
        e e1 = new e(f.e(Iterator.class), c3, c4);
        c c5 = c.topLevel(r.collection);
        A.checkNotNullExpressionValue(c5, "topLevel(FqNames.collection)");
        d d5 = c5.getPackageFqName();
        d d6 = c5.getPackageFqName();
        A.checkNotNullExpressionValue(d6, "kotlinReadOnly.packageFqName");
        c c6 = new c(d5, h.tail(r.mutableCollection, d6), false);
        e e2 = new e(f.e(Collection.class), c5, c6);
        c c7 = c.topLevel(r.list);
        A.checkNotNullExpressionValue(c7, "topLevel(FqNames.list)");
        d d7 = c7.getPackageFqName();
        d d8 = c7.getPackageFqName();
        A.checkNotNullExpressionValue(d8, "kotlinReadOnly.packageFqName");
        c c8 = new c(d7, h.tail(r.mutableList, d8), false);
        e e3 = new e(f.e(List.class), c7, c8);
        c c9 = c.topLevel(r.set);
        A.checkNotNullExpressionValue(c9, "topLevel(FqNames.set)");
        d d9 = c9.getPackageFqName();
        d d10 = c9.getPackageFqName();
        A.checkNotNullExpressionValue(d10, "kotlinReadOnly.packageFqName");
        c c10 = new c(d9, h.tail(r.mutableSet, d10), false);
        e e4 = new e(f.e(Set.class), c9, c10);
        c c11 = c.topLevel(r.listIterator);
        A.checkNotNullExpressionValue(c11, "topLevel(FqNames.listIterator)");
        d d11 = c11.getPackageFqName();
        d d12 = c11.getPackageFqName();
        A.checkNotNullExpressionValue(d12, "kotlinReadOnly.packageFqName");
        c c12 = new c(d11, h.tail(r.mutableListIterator, d12), false);
        e e5 = new e(f.e(ListIterator.class), c11, c12);
        c c13 = c.topLevel(r.map);
        A.checkNotNullExpressionValue(c13, "topLevel(FqNames.map)");
        d d13 = c13.getPackageFqName();
        d d14 = c13.getPackageFqName();
        A.checkNotNullExpressionValue(d14, "kotlinReadOnly.packageFqName");
        c c14 = new c(d13, h.tail(r.mutableMap, d14), false);
        e e6 = new e(f.e(Map.class), c13, c14);
        c c15 = c.topLevel(r.map).createNestedClassId(r.mapEntry.shortName());
        A.checkNotNullExpressionValue(c15, "topLevel(FqNames.map).cr…mes.mapEntry.shortName())");
        d d15 = c15.getPackageFqName();
        d d16 = c15.getPackageFqName();
        A.checkNotNullExpressionValue(d16, "kotlinReadOnly.packageFqName");
        c c16 = new c(d15, h.tail(r.mutableMapEntry, d16), false);
        List list0 = h0.listOf(new e[]{e0, e1, e2, e3, e4, e5, e6, new e(f.e(Map.Entry.class), c15, c16)});
        f.n = list0;
        f.d(Object.class, r.any);
        f.d(String.class, r.string);
        f.d(CharSequence.class, r.charSequence);
        f.c(Throwable.class, r.throwable);
        f.d(Cloneable.class, r.cloneable);
        f.d(Number.class, r.number);
        f.c(Comparable.class, r.comparable);
        f.d(Enum.class, r._enum);
        f.c(Annotation.class, r.annotation);
        for(Object object0: list0) {
            f.INSTANCE.getClass();
            c c17 = ((e)object0).component1();
            c c18 = ((e)object0).component2();
            c c19 = ((e)object0).component3();
            f.a(c17, c18);
            d d17 = c19.asSingleFqName();
            A.checkNotNullExpressionValue(d17, "mutableClassId.asSingleFqName()");
            f.b(d17, c17);
            f.l.put(c19, c18);
            f.m.put(c18, c19);
            d d18 = c18.asSingleFqName();
            A.checkNotNullExpressionValue(d18, "readOnlyClassId.asSingleFqName()");
            d d19 = c19.asSingleFqName();
            A.checkNotNullExpressionValue(d19, "mutableClassId.asSingleFqName()");
            kotlin.reflect.jvm.internal.impl.name.f f0 = c19.asSingleFqName().toUnsafe();
            A.checkNotNullExpressionValue(f0, "mutableClassId.asSingleFqName().toUnsafe()");
            f.j.put(f0, d18);
            kotlin.reflect.jvm.internal.impl.name.f f1 = d18.toUnsafe();
            A.checkNotNullExpressionValue(f1, "readOnlyFqName.toUnsafe()");
            f.k.put(f1, d19);
        }
        JvmPrimitiveType[] arr_jvmPrimitiveType = JvmPrimitiveType.values();
        for(int v1 = 0; v1 < arr_jvmPrimitiveType.length; ++v1) {
            JvmPrimitiveType jvmPrimitiveType0 = arr_jvmPrimitiveType[v1];
            c c20 = c.topLevel(jvmPrimitiveType0.getWrapperFqName());
            A.checkNotNullExpressionValue(c20, "topLevel(jvmType.wrapperFqName)");
            PrimitiveType primitiveType0 = jvmPrimitiveType0.getPrimitiveType();
            A.checkNotNullExpressionValue(primitiveType0, "jvmType.primitiveType");
            c c21 = c.topLevel(s.getPrimitiveFqName(primitiveType0));
            A.checkNotNullExpressionValue(c21, "topLevel(StandardNames.g…e(jvmType.primitiveType))");
            f.INSTANCE.getClass();
            f.a(c20, c21);
        }
        for(Object object1: kotlin.reflect.jvm.internal.impl.builtins.d.INSTANCE.allClassesWithIntrinsicCompanions()) {
            c c22 = c.topLevel(new d("kotlin.jvm.internal." + ((c)object1).getShortClassName().asString() + "CompanionObject"));
            A.checkNotNullExpressionValue(c22, "topLevel(FqName(\"kotlin.…g() + \"CompanionObject\"))");
            c c23 = ((c)object1).createNestedClassId(k.DEFAULT_NAME_FOR_COMPANION_OBJECT);
            A.checkNotNullExpressionValue(c23, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
            f.INSTANCE.getClass();
            f.a(c22, c23);
        }
        for(int v2 = 0; v2 < 23; ++v2) {
            c c24 = c.topLevel(new d("kotlin.jvm.functions.Function" + v2));
            A.checkNotNullExpressionValue(c24, "topLevel(FqName(\"kotlin.…m.functions.Function$i\"))");
            c c25 = s.getFunctionClassId(v2);
            f.INSTANCE.getClass();
            f.a(c24, c25);
            f.b(new d(f.b + v2), f.g);
        }
        for(int v = 0; v < 22; ++v) {
            d d20 = new d(FunctionClassKind.KSuspendFunction.getPackageFqName().toString() + '.' + FunctionClassKind.KSuspendFunction.getClassNamePrefix() + v);
            f.INSTANCE.getClass();
            f.b(d20, f.g);
        }
        d d21 = r.nothing.toSafe();
        A.checkNotNullExpressionValue(d21, "nothing.toSafe()");
        f.INSTANCE.getClass();
        f.b(d21, f.e(Void.class));
    }

    public static void a(c c0, c c1) {
        kotlin.reflect.jvm.internal.impl.name.f f0 = c0.asSingleFqName().toUnsafe();
        A.checkNotNullExpressionValue(f0, "javaClassId.asSingleFqName().toUnsafe()");
        f.h.put(f0, c1);
        d d0 = c1.asSingleFqName();
        A.checkNotNullExpressionValue(d0, "kotlinClassId.asSingleFqName()");
        f.b(d0, c0);
    }

    public static void b(d d0, c c0) {
        kotlin.reflect.jvm.internal.impl.name.f f0 = d0.toUnsafe();
        A.checkNotNullExpressionValue(f0, "kotlinFqNameUnsafe.toUnsafe()");
        f.i.put(f0, c0);
    }

    public static void c(Class class0, d d0) {
        c c0 = f.e(class0);
        c c1 = c.topLevel(d0);
        A.checkNotNullExpressionValue(c1, "topLevel(kotlinFqName)");
        f.a(c0, c1);
    }

    public static void d(Class class0, kotlin.reflect.jvm.internal.impl.name.f f0) {
        d d0 = f0.toSafe();
        A.checkNotNullExpressionValue(d0, "kotlinFqName.toSafe()");
        f.c(class0, d0);
    }

    public static c e(Class class0) {
        c c0;
        class0.isPrimitive();
        Class class1 = class0.getDeclaringClass();
        if(class1 == null) {
            c0 = c.topLevel(new d(class0.getCanonicalName()));
            A.checkNotNullExpressionValue(c0, "topLevel(FqName(clazz.canonicalName))");
            return c0;
        }
        c0 = f.e(class1).createNestedClassId(i.identifier(class0.getSimpleName()));
        A.checkNotNullExpressionValue(c0, "classId(outer).createNes…tifier(clazz.simpleName))");
        return c0;
    }

    public static boolean f(kotlin.reflect.jvm.internal.impl.name.f f0, String s) {
        String s1 = f0.asString();
        A.checkNotNullExpressionValue(s1, "kotlinFqName.asString()");
        String s2 = T.substringAfter(s1, s, "");
        if(s2.length() > 0 && !T.startsWith$default(s2, '0', false, 2, null)) {
            Integer integer0 = M.toIntOrNull(s2);
            return integer0 != null && ((int)integer0) >= 23;
        }
        return false;
    }

    public final d getFUNCTION_N_FQ_NAME() {
        return f.f;
    }

    public final List getMutabilityMappings() {
        return f.n;
    }

    public final boolean isMutable(kotlin.reflect.jvm.internal.impl.name.f f0) {
        return f.j.containsKey(f0);
    }

    public final boolean isReadOnly(kotlin.reflect.jvm.internal.impl.name.f f0) {
        return f.k.containsKey(f0);
    }

    public final c mapJavaToKotlin(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        kotlin.reflect.jvm.internal.impl.name.f f0 = d0.toUnsafe();
        return (c)f.h.get(f0);
    }

    public final c mapKotlinToJava(kotlin.reflect.jvm.internal.impl.name.f f0) {
        A.checkNotNullParameter(f0, "kotlinFqName");
        boolean z = f.f(f0, f.a);
        c c0 = f.e;
        if(!z && !f.f(f0, f.c)) {
            return f.f(f0, f.b) || f.f(f0, f.d) ? f.g : ((c)f.i.get(f0));
        }
        return c0;
    }

    public final d mutableToReadOnly(kotlin.reflect.jvm.internal.impl.name.f f0) {
        return (d)f.j.get(f0);
    }

    public final d readOnlyToMutable(kotlin.reflect.jvm.internal.impl.name.f f0) {
        return (d)f.k.get(f0);
    }
}

