package kotlin.reflect.jvm.internal.impl.name;

import androidx.compose.animation.j0;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.U0;
import kotlin.jvm.internal.A;

public final class l {
    public static final l INSTANCE;
    public static final d a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final c h;
    public static final c i;
    public static final c j;
    public static final c k;
    public static final c l;
    public static final c m;
    public static final c n;
    public static final c o;
    public static final Set p;
    public static final Set q;
    public static final c r;
    public static final c s;
    public static final c t;
    public static final c u;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        d d0 = new d("kotlin");
        l.a = d0;
        d d1 = d0.child(i.identifier("reflect"));
        A.checkNotNullExpressionValue(d1, "BASE_KOTLIN_PACKAGE.chil…me.identifier(\"reflect\"))");
        l.b = d1;
        d d2 = d0.child(i.identifier("collections"));
        A.checkNotNullExpressionValue(d2, "BASE_KOTLIN_PACKAGE.chil…dentifier(\"collections\"))");
        l.c = d2;
        d d3 = d0.child(i.identifier("ranges"));
        A.checkNotNullExpressionValue(d3, "BASE_KOTLIN_PACKAGE.chil…ame.identifier(\"ranges\"))");
        l.d = d3;
        d d4 = d0.child(i.identifier("jvm"));
        A.checkNotNullExpressionValue(d4, "BASE_KOTLIN_PACKAGE.child(Name.identifier(\"jvm\"))");
        A.checkNotNullExpressionValue(d4.child(i.identifier("internal")), "BASE_JVM_PACKAGE.child(N…e.identifier(\"internal\"))");
        d d5 = d0.child(i.identifier("annotation"));
        A.checkNotNullExpressionValue(d5, "BASE_KOTLIN_PACKAGE.chil…identifier(\"annotation\"))");
        l.e = d5;
        d d6 = d0.child(i.identifier("internal"));
        A.checkNotNullExpressionValue(d6, "BASE_KOTLIN_PACKAGE.chil…e.identifier(\"internal\"))");
        A.checkNotNullExpressionValue(d6.child(i.identifier("ir")), "BASE_INTERNAL_PACKAGE.child(Name.identifier(\"ir\"))");
        d d7 = d0.child(i.identifier("coroutines"));
        A.checkNotNullExpressionValue(d7, "BASE_KOTLIN_PACKAGE.chil…identifier(\"coroutines\"))");
        l.f = d7;
        d d8 = d0.child(i.identifier("enums"));
        A.checkNotNullExpressionValue(d8, "BASE_KOTLIN_PACKAGE.chil…Name.identifier(\"enums\"))");
        l.g = d8;
        T0.setOf(new d[]{d0, d2, d3, d5, d1, d6, d7});
        m.access$baseId("Nothing");
        m.access$baseId("Unit");
        m.access$baseId("Any");
        m.access$baseId("Enum");
        m.access$baseId("Annotation");
        l.h = m.access$baseId("Array");
        c c0 = m.access$baseId("Boolean");
        c c1 = m.access$baseId("Char");
        c c2 = m.access$baseId("Byte");
        c c3 = m.access$baseId("Short");
        c c4 = m.access$baseId("Int");
        c c5 = m.access$baseId("Long");
        c c6 = m.access$baseId("Float");
        c c7 = m.access$baseId("Double");
        l.i = m.access$unsignedId(c2);
        l.j = m.access$unsignedId(c3);
        l.k = m.access$unsignedId(c4);
        l.l = m.access$unsignedId(c5);
        m.access$baseId("CharSequence");
        l.m = m.access$baseId("String");
        m.access$baseId("Throwable");
        m.access$baseId("Cloneable");
        m.access$reflectId("KProperty");
        m.access$reflectId("KMutableProperty");
        m.access$reflectId("KProperty0");
        m.access$reflectId("KMutableProperty0");
        m.access$reflectId("KProperty1");
        m.access$reflectId("KMutableProperty1");
        m.access$reflectId("KProperty2");
        m.access$reflectId("KMutableProperty2");
        l.n = m.access$reflectId("KFunction");
        l.o = m.access$reflectId("KClass");
        m.access$reflectId("KCallable");
        m.access$baseId("Comparable");
        m.access$baseId("Number");
        m.access$baseId("Function");
        Set set0 = T0.setOf(new c[]{c0, c1, c2, c3, c4, c5, c6, c7});
        l.p = set0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(set0, 10, 16));
        for(Object object0: set0) {
            i i0 = ((c)object0).getShortClassName();
            A.checkNotNullExpressionValue(i0, "id.shortClassName");
            linkedHashMap0.put(object0, m.access$primitiveArrayId(i0));
        }
        m.access$inverseMap(linkedHashMap0);
        Set set1 = T0.setOf(new c[]{l.i, l.j, l.k, l.l});
        l.q = set1;
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(j0.h(set1, 10, 16));
        for(Object object1: set1) {
            i i1 = ((c)object1).getShortClassName();
            A.checkNotNullExpressionValue(i1, "id.shortClassName");
            linkedHashMap1.put(object1, m.access$primitiveArrayId(i1));
        }
        m.access$inverseMap(linkedHashMap1);
        U0.plus(U0.plus(l.p, l.q), l.m);
        m.access$coroutinesId("Continuation");
        m.access$collectionsId("Iterator");
        m.access$collectionsId("Iterable");
        m.access$collectionsId("Collection");
        m.access$collectionsId("List");
        m.access$collectionsId("ListIterator");
        m.access$collectionsId("Set");
        c c8 = m.access$collectionsId("Map");
        m.access$collectionsId("MutableIterator");
        m.access$collectionsId("CharIterator");
        m.access$collectionsId("MutableIterable");
        m.access$collectionsId("MutableCollection");
        l.r = m.access$collectionsId("MutableList");
        m.access$collectionsId("MutableListIterator");
        l.s = m.access$collectionsId("MutableSet");
        c c9 = m.access$collectionsId("MutableMap");
        l.t = c9;
        A.checkNotNullExpressionValue(c8.createNestedClassId(i.identifier("Entry")), "Map.createNestedClassId(Name.identifier(\"Entry\"))");
        A.checkNotNullExpressionValue(c9.createNestedClassId(i.identifier("MutableEntry")), "MutableMap.createNestedC…entifier(\"MutableEntry\"))");
        m.access$baseId("Result");
        m.access$rangesId("IntRange");
        m.access$rangesId("LongRange");
        m.access$rangesId("CharRange");
        m.access$annotationId("AnnotationRetention");
        m.access$annotationId("AnnotationTarget");
        l.u = m.access$enumsId("EnumEntries");
    }

    public final c getArray() {
        return l.h;
    }

    public final d getBASE_ANNOTATION_PACKAGE() {
        return l.e;
    }

    public final d getBASE_COLLECTIONS_PACKAGE() {
        return l.c;
    }

    public final d getBASE_COROUTINES_PACKAGE() {
        return l.f;
    }

    public final d getBASE_ENUMS_PACKAGE() {
        return l.g;
    }

    public final d getBASE_KOTLIN_PACKAGE() {
        return l.a;
    }

    public final d getBASE_RANGES_PACKAGE() {
        return l.d;
    }

    public final d getBASE_REFLECT_PACKAGE() {
        return l.b;
    }

    public final c getEnumEntries() {
        return l.u;
    }

    public final c getKClass() {
        return l.o;
    }

    public final c getKFunction() {
        return l.n;
    }

    public final c getMutableList() {
        return l.r;
    }

    public final c getMutableMap() {
        return l.t;
    }

    public final c getMutableSet() {
        return l.s;
    }
}

