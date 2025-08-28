package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.utils.a;

public final class r {
    public static final r INSTANCE;
    public static final f _boolean;
    public static final f _byte;
    public static final f _char;
    public static final f _double;
    public static final f _enum;
    public static final f _float;
    public static final f _int;
    public static final f _long;
    public static final f _short;
    public static final d accessibleLateinitPropertyLiteral;
    public static final d annotation;
    public static final d annotationRetention;
    public static final d annotationTarget;
    public static final f any;
    public static final f array;
    public static final Map arrayClassFqNameToPrimitiveType;
    public static final f charSequence;
    public static final f cloneable;
    public static final d collection;
    public static final d comparable;
    public static final d contextFunctionTypeParams;
    public static final d deprecated;
    public static final d deprecatedSinceKotlin;
    public static final d deprecationLevel;
    public static final d extensionFunctionType;
    public static final Map fqNameToPrimitiveType;
    public static final f functionSupertype;
    public static final f intRange;
    public static final d iterable;
    public static final d iterator;
    public static final f kCallable;
    public static final f kClass;
    public static final f kDeclarationContainer;
    public static final f kMutableProperty0;
    public static final f kMutableProperty1;
    public static final f kMutableProperty2;
    public static final f kMutablePropertyFqName;
    public static final c kProperty;
    public static final f kProperty0;
    public static final f kProperty1;
    public static final f kProperty2;
    public static final f kPropertyFqName;
    public static final d list;
    public static final d listIterator;
    public static final f longRange;
    public static final d map;
    public static final d mapEntry;
    public static final d mustBeDocumented;
    public static final d mutableCollection;
    public static final d mutableIterable;
    public static final d mutableIterator;
    public static final d mutableList;
    public static final d mutableListIterator;
    public static final d mutableMap;
    public static final d mutableMapEntry;
    public static final d mutableSet;
    public static final f nothing;
    public static final f number;
    public static final d parameterName;
    public static final c parameterNameClassId;
    public static final Set primitiveArrayTypeShortNames;
    public static final Set primitiveTypeShortNames;
    public static final d publishedApi;
    public static final d repeatable;
    public static final c repeatableClassId;
    public static final d replaceWith;
    public static final d retention;
    public static final c retentionClassId;
    public static final d set;
    public static final f string;
    public static final d suppress;
    public static final d target;
    public static final c targetClassId;
    public static final d throwable;
    public static final c uByte;
    public static final d uByteArrayFqName;
    public static final d uByteFqName;
    public static final c uInt;
    public static final d uIntArrayFqName;
    public static final d uIntFqName;
    public static final c uLong;
    public static final d uLongArrayFqName;
    public static final d uLongFqName;
    public static final c uShort;
    public static final d uShortArrayFqName;
    public static final d uShortFqName;
    public static final f unit;
    public static final d unsafeVariance;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        r.any = r.d("Any");
        r.nothing = r.d("Nothing");
        r.cloneable = r.d("Cloneable");
        r.suppress = r.c("Suppress");
        r.unit = r.d("Unit");
        r.charSequence = r.d("CharSequence");
        r.string = r.d("String");
        r.array = r.d("Array");
        r._boolean = r.d("Boolean");
        r._char = r.d("Char");
        r._byte = r.d("Byte");
        r._short = r.d("Short");
        r._int = r.d("Int");
        r._long = r.d("Long");
        r._float = r.d("Float");
        r._double = r.d("Double");
        r.number = r.d("Number");
        r._enum = r.d("Enum");
        r.functionSupertype = r.d("Function");
        r.throwable = r.c("Throwable");
        r.comparable = r.c("Comparable");
        i i0 = i.identifier("IntRange");
        f f0 = s.RANGES_PACKAGE_FQ_NAME.child(i0).toUnsafe();
        A.checkNotNullExpressionValue(f0, "RANGES_PACKAGE_FQ_NAME.c…r(simpleName)).toUnsafe()");
        r.intRange = f0;
        i i1 = i.identifier("LongRange");
        f f1 = s.RANGES_PACKAGE_FQ_NAME.child(i1).toUnsafe();
        A.checkNotNullExpressionValue(f1, "RANGES_PACKAGE_FQ_NAME.c…r(simpleName)).toUnsafe()");
        r.longRange = f1;
        r.deprecated = r.c("Deprecated");
        r.deprecatedSinceKotlin = r.c("DeprecatedSinceKotlin");
        r.deprecationLevel = r.c("DeprecationLevel");
        r.replaceWith = r.c("ReplaceWith");
        r.extensionFunctionType = r.c("ExtensionFunctionType");
        r.contextFunctionTypeParams = r.c("ContextFunctionTypeParams");
        d d0 = r.c("ParameterName");
        r.parameterName = d0;
        c c0 = c.topLevel(d0);
        A.checkNotNullExpressionValue(c0, "topLevel(parameterName)");
        r.parameterNameClassId = c0;
        r.annotation = r.c("Annotation");
        d d1 = r.a("Target");
        r.target = d1;
        c c1 = c.topLevel(d1);
        A.checkNotNullExpressionValue(c1, "topLevel(target)");
        r.targetClassId = c1;
        r.annotationTarget = r.a("AnnotationTarget");
        r.annotationRetention = r.a("AnnotationRetention");
        d d2 = r.a("Retention");
        r.retention = d2;
        c c2 = c.topLevel(d2);
        A.checkNotNullExpressionValue(c2, "topLevel(retention)");
        r.retentionClassId = c2;
        d d3 = r.a("Repeatable");
        r.repeatable = d3;
        c c3 = c.topLevel(d3);
        A.checkNotNullExpressionValue(c3, "topLevel(repeatable)");
        r.repeatableClassId = c3;
        r.mustBeDocumented = r.a("MustBeDocumented");
        r.unsafeVariance = r.c("UnsafeVariance");
        r.publishedApi = r.c("PublishedApi");
        i i2 = i.identifier("AccessibleLateinitPropertyLiteral");
        d d4 = s.KOTLIN_INTERNAL_FQ_NAME.child(i2);
        A.checkNotNullExpressionValue(d4, "KOTLIN_INTERNAL_FQ_NAME.…e.identifier(simpleName))");
        r.accessibleLateinitPropertyLiteral = d4;
        r.iterator = r.b("Iterator");
        r.iterable = r.b("Iterable");
        r.collection = r.b("Collection");
        r.list = r.b("List");
        r.listIterator = r.b("ListIterator");
        r.set = r.b("Set");
        d d5 = r.b("Map");
        r.map = d5;
        d d6 = d5.child(i.identifier("Entry"));
        A.checkNotNullExpressionValue(d6, "map.child(Name.identifier(\"Entry\"))");
        r.mapEntry = d6;
        r.mutableIterator = r.b("MutableIterator");
        r.mutableIterable = r.b("MutableIterable");
        r.mutableCollection = r.b("MutableCollection");
        r.mutableList = r.b("MutableList");
        r.mutableListIterator = r.b("MutableListIterator");
        r.mutableSet = r.b("MutableSet");
        d d7 = r.b("MutableMap");
        r.mutableMap = d7;
        d d8 = d7.child(i.identifier("MutableEntry"));
        A.checkNotNullExpressionValue(d8, "mutableMap.child(Name.identifier(\"MutableEntry\"))");
        r.mutableMapEntry = d8;
        r.kClass = r.reflect("KClass");
        r.kCallable = r.reflect("KCallable");
        r.kProperty0 = r.reflect("KProperty0");
        r.kProperty1 = r.reflect("KProperty1");
        r.kProperty2 = r.reflect("KProperty2");
        r.kMutableProperty0 = r.reflect("KMutableProperty0");
        r.kMutableProperty1 = r.reflect("KMutableProperty1");
        r.kMutableProperty2 = r.reflect("KMutableProperty2");
        f f2 = r.reflect("KProperty");
        r.kPropertyFqName = f2;
        r.kMutablePropertyFqName = r.reflect("KMutableProperty");
        c c4 = c.topLevel(f2.toSafe());
        A.checkNotNullExpressionValue(c4, "topLevel(kPropertyFqName.toSafe())");
        r.kProperty = c4;
        r.kDeclarationContainer = r.reflect("KDeclarationContainer");
        d d9 = r.c("UByte");
        r.uByteFqName = d9;
        d d10 = r.c("UShort");
        r.uShortFqName = d10;
        d d11 = r.c("UInt");
        r.uIntFqName = d11;
        d d12 = r.c("ULong");
        r.uLongFqName = d12;
        c c5 = c.topLevel(d9);
        A.checkNotNullExpressionValue(c5, "topLevel(uByteFqName)");
        r.uByte = c5;
        c c6 = c.topLevel(d10);
        A.checkNotNullExpressionValue(c6, "topLevel(uShortFqName)");
        r.uShort = c6;
        c c7 = c.topLevel(d11);
        A.checkNotNullExpressionValue(c7, "topLevel(uIntFqName)");
        r.uInt = c7;
        c c8 = c.topLevel(d12);
        A.checkNotNullExpressionValue(c8, "topLevel(uLongFqName)");
        r.uLong = c8;
        r.uByteArrayFqName = r.c("UByteArray");
        r.uShortArrayFqName = r.c("UShortArray");
        r.uIntArrayFqName = r.c("UIntArray");
        r.uLongArrayFqName = r.c("ULongArray");
        HashSet hashSet0 = a.newHashSetWithExpectedSize(PrimitiveType.values().length);
        PrimitiveType[] arr_primitiveType = PrimitiveType.values();
        for(int v1 = 0; v1 < arr_primitiveType.length; ++v1) {
            hashSet0.add(arr_primitiveType[v1].getTypeName());
        }
        r.primitiveTypeShortNames = hashSet0;
        HashSet hashSet1 = a.newHashSetWithExpectedSize(PrimitiveType.values().length);
        PrimitiveType[] arr_primitiveType1 = PrimitiveType.values();
        for(int v2 = 0; v2 < arr_primitiveType1.length; ++v2) {
            hashSet1.add(arr_primitiveType1[v2].getArrayTypeName());
        }
        r.primitiveArrayTypeShortNames = hashSet1;
        HashMap hashMap0 = a.newHashMapWithExpectedSize(PrimitiveType.values().length);
        PrimitiveType[] arr_primitiveType2 = PrimitiveType.values();
        for(int v3 = 0; v3 < arr_primitiveType2.length; ++v3) {
            PrimitiveType primitiveType0 = arr_primitiveType2[v3];
            String s = primitiveType0.getTypeName().asString();
            A.checkNotNullExpressionValue(s, "primitiveType.typeName.asString()");
            r.INSTANCE.getClass();
            hashMap0.put(r.d(s), primitiveType0);
        }
        r.fqNameToPrimitiveType = hashMap0;
        HashMap hashMap1 = a.newHashMapWithExpectedSize(PrimitiveType.values().length);
        PrimitiveType[] arr_primitiveType3 = PrimitiveType.values();
        for(int v = 0; v < arr_primitiveType3.length; ++v) {
            PrimitiveType primitiveType1 = arr_primitiveType3[v];
            String s1 = primitiveType1.getArrayTypeName().asString();
            A.checkNotNullExpressionValue(s1, "primitiveType.arrayTypeName.asString()");
            r.INSTANCE.getClass();
            hashMap1.put(r.d(s1), primitiveType1);
        }
        r.arrayClassFqNameToPrimitiveType = hashMap1;
    }

    public static d a(String s) {
        i i0 = i.identifier(s);
        d d0 = s.ANNOTATION_PACKAGE_FQ_NAME.child(i0);
        A.checkNotNullExpressionValue(d0, "ANNOTATION_PACKAGE_FQ_NA…e.identifier(simpleName))");
        return d0;
    }

    public static d b(String s) {
        i i0 = i.identifier(s);
        d d0 = s.COLLECTIONS_PACKAGE_FQ_NAME.child(i0);
        A.checkNotNullExpressionValue(d0, "COLLECTIONS_PACKAGE_FQ_N…e.identifier(simpleName))");
        return d0;
    }

    public static d c(String s) {
        i i0 = i.identifier(s);
        d d0 = s.BUILT_INS_PACKAGE_FQ_NAME.child(i0);
        A.checkNotNullExpressionValue(d0, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(simpleName))");
        return d0;
    }

    public static f d(String s) {
        f f0 = r.c(s).toUnsafe();
        A.checkNotNullExpressionValue(f0, "fqName(simpleName).toUnsafe()");
        return f0;
    }

    public static final f reflect(String s) {
        A.checkNotNullParameter(s, "simpleName");
        i i0 = i.identifier(s);
        f f0 = s.KOTLIN_REFLECT_FQ_NAME.child(i0).toUnsafe();
        A.checkNotNullExpressionValue(f0, "KOTLIN_REFLECT_FQ_NAME.c…r(simpleName)).toUnsafe()");
        return f0;
    }
}

