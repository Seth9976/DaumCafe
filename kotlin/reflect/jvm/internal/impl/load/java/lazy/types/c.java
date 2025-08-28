package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import i8.C;
import i8.i;
import i8.j;
import i8.v;
import i8.x;
import i8.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.F;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.z;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.load.java.O;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.k;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class c {
    public final g a;
    public final k b;
    public final f c;
    public final TypeParameterUpperBoundEraser d;

    public c(g g0, k k0) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(k0, "typeParameterResolver");
        super();
        this.a = g0;
        this.b = k0;
        f f0 = new f();
        this.c = f0;
        this.d = new TypeParameterUpperBoundEraser(f0, null, 2, null);
    }

    public final T a(p p0, a a0, T t0) {
        E0 e01;
        Iterator iterator1;
        boolean z2;
        E0 e00;
        kotlin.reflect.jvm.internal.impl.descriptors.f f0;
        x0 x00;
        m0 m00;
        if(t0 == null) {
            m00 = n0.toDefaultAttributes(new LazyJavaAnnotations(this.a, p0, false, 4, null));
        }
        else {
            m00 = t0.getAttributes();
            if(m00 == null) {
                m00 = n0.toDefaultAttributes(new LazyJavaAnnotations(this.a, p0, false, 4, null));
            }
        }
        i i0 = p0.getClassifier();
        g g0 = this.a;
        if(i0 == null) {
            x00 = this.b(p0);
        }
        else {
            if(i0 instanceof i8.g) {
                d d0 = ((ReflectJavaClass)(((i8.g)i0))).getFqName();
                if(d0 == null) {
                    throw new AssertionError("Class type should have a FQ name: " + i0);
                }
                if(!a0.isForAnnotationParameter() || !A.areEqual(d0, kotlin.reflect.jvm.internal.impl.load.java.lazy.types.d.access$getJAVA_LANG_CLASS_FQ_NAME$p())) {
                    kotlin.reflect.jvm.internal.impl.builtins.jvm.g g1 = kotlin.reflect.jvm.internal.impl.builtins.jvm.g.INSTANCE;
                    kotlin.reflect.jvm.internal.impl.descriptors.f f1 = kotlin.reflect.jvm.internal.impl.builtins.jvm.g.mapJavaToKotlin$default(g1, d0, g0.getModule().getBuiltIns(), null, 4, null);
                    if(f1 == null) {
                        f0 = null;
                    }
                    else if(!g1.isReadOnly(f1)) {
                        f0 = f1;
                    }
                    else if(a0.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || a0.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) {
                        f0 = g1.convertReadOnlyToMutable(f1);
                    }
                    else if(i8.A.isSuperWildcard(((x)s0.lastOrNull(p0.getTypeArguments())))) {
                        List list0 = g1.convertReadOnlyToMutable(f1).getTypeConstructor().getParameters();
                        A.checkNotNullExpressionValue(list0, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
                        v0 v00 = (v0)s0.lastOrNull(list0);
                        if(v00 == null) {
                            f0 = f1;
                        }
                        else {
                            Variance variance0 = v00.getVariance();
                            f0 = variance0 == null || variance0 == Variance.OUT_VARIANCE ? f1 : g1.convertReadOnlyToMutable(f1);
                        }
                    }
                    else {
                        f0 = f1;
                    }
                }
                else {
                    f0 = g0.getComponents().getReflectionTypes().getKClass();
                }
                if(f0 == null) {
                    f0 = ((kotlin.reflect.jvm.internal.impl.load.java.lazy.i)g0.getComponents().getModuleClassResolver()).resolveClass(((i8.g)i0));
                }
                if(f0 != null) {
                    x00 = f0.getTypeConstructor();
                    if(x00 == null) {
                        x00 = this.b(p0);
                    }
                    goto label_53;
                }
                x00 = this.b(p0);
                goto label_53;
            }
            if(!(i0 instanceof y)) {
                throw new IllegalStateException("Unknown classifier kind: " + i0);
            }
            v0 v01 = this.b.resolveTypeParameter(((y)i0));
            x00 = v01 == null ? null : v01.getTypeConstructor();
        }
    label_53:
        boolean z = false;
        if(x00 == null) {
            return null;
        }
        boolean z1 = a0.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND ? false : !a0.isForAnnotationParameter() && a0.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE;
        if(A.areEqual((t0 == null ? null : t0.getConstructor()), x00) && !p0.isRaw() && z1) {
            return t0.makeNullableAsSpecified(true);
        }
        if(p0.isRaw()) {
            z = true;
        }
        else if(p0.getTypeArguments().isEmpty()) {
            List list1 = x00.getParameters();
            A.checkNotNullExpressionValue(list1, "constructor.parameters");
            if(!list1.isEmpty()) {
                z = true;
            }
        }
        List list2 = x00.getParameters();
        A.checkNotNullExpressionValue(list2, "constructor.parameters");
        if(z) {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
            Iterator iterator0 = list2.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                v0 v02 = (v0)object0;
                if(TypeUtilsKt.hasTypeParameterRecursiveBounds(v02, null, a0.getVisitedTypeParameters())) {
                    e00 = R0.makeStarProjection(v02, a0);
                    z2 = z1;
                    iterator1 = iterator0;
                }
                else {
                    iterator1 = iterator0;
                    z2 = z1;
                    LazyWrappedType lazyWrappedType0 = new LazyWrappedType(g0.getStorageManager(), new JavaTypeResolver.computeRawTypeArguments.1.erasedUpperBound.1(this, v02, a0, x00, p0));
                    a a1 = a0.markIsRaw(p0.isRaw());
                    e00 = this.c.computeProjection(v02, a1, this.d, lazyWrappedType0);
                }
                arrayList0.add(e00);
                iterator0 = iterator1;
                z1 = z2;
            }
            return KotlinTypeFactory.simpleType$default(m00, x00, arrayList0, z1, null, 16, null);
        }
        if(list2.size() != p0.getTypeArguments().size()) {
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
            for(Object object1: list2) {
                String s = ((v0)object1).getName().asString();
                A.checkNotNullExpressionValue(s, "p.name.asString()");
                arrayList1.add(new G0(v8.i.createErrorType(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, new String[]{s})));
            }
            return KotlinTypeFactory.simpleType$default(m00, x00, s0.toList(arrayList1), z1, null, 16, null);
        }
        Iterable iterable0 = s0.withIndex(p0.getTypeArguments());
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object2: iterable0) {
            int v = ((kotlin.collections.x0)object2).component1();
            x x0 = (x)((kotlin.collections.x0)object2).component2();
            v0 v03 = (v0)list2.get(v);
            TypeUsage typeUsage0 = TypeUsage.COMMON;
            a a2 = b.toAttributes$default(typeUsage0, false, false, null, 7, null);
            A.checkNotNullExpressionValue(v03, "parameter");
            if(x0 instanceof C) {
                x x1 = ((F)(((C)x0))).getBound();
                Variance variance1 = ((F)(((C)x0))).isExtends() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
                if(x1 == null || v03.getVariance() != Variance.INVARIANT && variance1 != v03.getVariance()) {
                    e01 = R0.makeStarProjection(v03, a2);
                }
                else {
                    kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d1 = O.extractNullabilityAnnotationOnBoundedWildcard(g0, ((C)x0));
                    L l0 = this.transformJavaType(x1, b.toAttributes$default(typeUsage0, false, false, null, 7, null));
                    if(d1 != null) {
                        List list3 = s0.plus(l0.getAnnotations(), d1);
                        l0 = TypeUtilsKt.replaceAnnotations(l0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.create(list3));
                    }
                    e01 = TypeUtilsKt.createProjection(l0, variance1, v03);
                }
                A.checkNotNullExpressionValue(e01, "{\n                val bo…          }\n            }");
            }
            else {
                L l1 = this.transformJavaType(x0, a2);
                e01 = new G0(Variance.INVARIANT, l1);
            }
            arrayList2.add(e01);
        }
        return KotlinTypeFactory.simpleType$default(m00, x00, s0.toList(arrayList2), z1, null, 16, null);
    }

    public static final TypeParameterUpperBoundEraser access$getTypeParameterUpperBoundEraser$p(c c0) {
        return c0.d;
    }

    public final x0 b(p p0) {
        kotlin.reflect.jvm.internal.impl.name.c c0 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(new d(p0.getClassifierQualifiedName()));
        A.checkNotNullExpressionValue(c0, "topLevel(FqName(javaType.classifierQualifiedName))");
        x0 x00 = this.a.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses().getClass(c0, f0.listOf(0)).getTypeConstructor();
        A.checkNotNullExpressionValue(x00, "c.components.deserialize…istOf(0)).typeConstructor");
        return x00;
    }

    public final L transformArrayType(i8.f f0, a a0, boolean z) {
        A.checkNotNullParameter(f0, "arrayType");
        A.checkNotNullParameter(a0, "attr");
        x x0 = ((n)f0).getComponentType();
        PrimitiveType primitiveType0 = null;
        v v0 = x0 instanceof v ? ((v)x0) : null;
        if(v0 != null) {
            primitiveType0 = ((z)v0).getType();
        }
        g g0 = this.a;
        LazyJavaAnnotations lazyJavaAnnotations0 = new LazyJavaAnnotations(g0, ((n)f0), true);
        if(primitiveType0 != null) {
            T t0 = g0.getModule().getBuiltIns().getPrimitiveArrayKotlinType(primitiveType0);
            A.checkNotNullExpressionValue(t0, "it");
            L l0 = TypeUtilsKt.replaceAnnotations(t0, new CompositeAnnotations(new kotlin.reflect.jvm.internal.impl.descriptors.annotations.i[]{t0.getAnnotations(), lazyJavaAnnotations0}));
            A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            return !a0.isForAnnotationParameter() ? KotlinTypeFactory.flexibleType(((T)l0), ((T)l0).makeNullableAsSpecified(true)) : ((T)l0);
        }
        L l1 = this.transformJavaType(x0, b.toAttributes$default(TypeUsage.COMMON, a0.isForAnnotationParameter(), false, null, 6, null));
        if(a0.isForAnnotationParameter()) {
            L l2 = g0.getModule().getBuiltIns().getArrayType((z ? Variance.OUT_VARIANCE : Variance.INVARIANT), l1, lazyJavaAnnotations0);
            A.checkNotNullExpressionValue(l2, "c.module.builtIns.getArr…mponentType, annotations)");
            return l2;
        }
        T t1 = g0.getModule().getBuiltIns().getArrayType(Variance.INVARIANT, l1, lazyJavaAnnotations0);
        A.checkNotNullExpressionValue(t1, "c.module.builtIns.getArr…mponentType, annotations)");
        return KotlinTypeFactory.flexibleType(t1, g0.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, l1, lazyJavaAnnotations0).makeNullableAsSpecified(true));
    }

    public static L transformArrayType$default(c c0, i8.f f0, a a0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        return c0.transformArrayType(f0, a0, z);
    }

    public final L transformJavaType(x x0, a a0) {
        L l0;
        A.checkNotNullParameter(a0, "attr");
        g g0 = this.a;
        if(x0 instanceof v) {
            PrimitiveType primitiveType0 = ((z)(((v)x0))).getType();
            l0 = primitiveType0 == null ? g0.getModule().getBuiltIns().getUnitType() : g0.getModule().getBuiltIns().getPrimitiveKotlinType(primitiveType0);
            A.checkNotNullExpressionValue(l0, "{\n                val pr…ns.unitType\n            }");
            return l0;
        }
        if(x0 instanceof j) {
            boolean z = ((p)(((j)x0))).isRaw();
            if(!z && (a0.isForAnnotationParameter() || a0.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE)) {
                T t0 = this.a(((p)(((j)x0))), a0, null);
                if(t0 == null) {
                    String[] arr_s = {((p)(((j)x0))).getPresentableText()};
                    return v8.i.createErrorType(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, arr_s);
                }
                return t0;
            }
            T t1 = this.a(((p)(((j)x0))), a0.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
            if(t1 == null) {
                String[] arr_s1 = {((p)(((j)x0))).getPresentableText()};
                return v8.i.createErrorType(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, arr_s1);
            }
            T t2 = this.a(((p)(((j)x0))), a0.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), t1);
            if(t2 == null) {
                String[] arr_s2 = {((p)(((j)x0))).getPresentableText()};
                return v8.i.createErrorType(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, arr_s2);
            }
            return z ? new RawTypeImpl(t1, t2) : KotlinTypeFactory.flexibleType(t1, t2);
        }
        if(x0 instanceof i8.f) {
            return c.transformArrayType$default(this, ((i8.f)x0), a0, false, 4, null);
        }
        if(x0 instanceof C) {
            x x1 = ((F)(((C)x0))).getBound();
            if(x1 != null) {
                l0 = this.transformJavaType(x1, a0);
                if(l0 == null) {
                    l0 = g0.getModule().getBuiltIns().getDefaultBound();
                    A.checkNotNullExpressionValue(l0, "c.module.builtIns.defaultBound");
                    return l0;
                }
                return l0;
            }
            l0 = g0.getModule().getBuiltIns().getDefaultBound();
            A.checkNotNullExpressionValue(l0, "c.module.builtIns.defaultBound");
            return l0;
        }
        if(x0 != null) {
            throw new UnsupportedOperationException("Unsupported type: " + x0);
        }
        l0 = g0.getModule().getBuiltIns().getDefaultBound();
        A.checkNotNullExpressionValue(l0, "c.module.builtIns.defaultBound");
        return l0;
    }
}

