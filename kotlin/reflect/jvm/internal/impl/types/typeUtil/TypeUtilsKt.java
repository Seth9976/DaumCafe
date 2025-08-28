package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.i;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.T0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.b0;
import kotlin.reflect.jvm.internal.impl.types.checker.q;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.s;
import kotlin.reflect.jvm.internal.impl.types.x0;
import v8.g;

public abstract class TypeUtilsKt {
    public static final boolean a(L l0, x0 x00, Set set0) {
        boolean z;
        if(A.areEqual(l0.getConstructor(), x00)) {
            return true;
        }
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        i i0 = h0 instanceof i ? ((i)h0) : null;
        List list0 = i0 == null ? null : i0.getDeclaredTypeParameters();
        Iterable iterable0 = s0.withIndex(l0.getArguments());
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                int v = ((kotlin.collections.x0)object0).component1();
                E0 e00 = (E0)((kotlin.collections.x0)object0).component2();
                v0 v00 = list0 == null ? null : ((v0)s0.getOrNull(list0, v));
                if((v00 == null || set0 == null || !set0.contains(v00)) && !e00.isStarProjection()) {
                    L l1 = e00.getType();
                    A.checkNotNullExpressionValue(l1, "argument.type");
                    z = TypeUtilsKt.a(l1, x00, set0);
                }
                else {
                    z = false;
                }
                if(z) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public static final E0 asTypeProjection(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return new G0(l0);
    }

    public static final void b(L l0, L l1, LinkedHashSet linkedHashSet0, Set set0) {
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        if(h0 instanceof v0) {
            if(!A.areEqual(l0.getConstructor(), l1.getConstructor())) {
                linkedHashSet0.add(h0);
                return;
            }
            for(Object object0: ((v0)h0).getUpperBounds()) {
                A.checkNotNullExpressionValue(((L)object0), "upperBound");
                TypeUtilsKt.b(((L)object0), l1, linkedHashSet0, set0);
            }
            return;
        }
        h h1 = l0.getConstructor().getDeclarationDescriptor();
        i i0 = h1 instanceof i ? ((i)h1) : null;
        List list0 = i0 == null ? null : i0.getDeclaredTypeParameters();
        int v = 0;
        for(Object object1: l0.getArguments()) {
            E0 e00 = (E0)object1;
            v0 v00 = list0 == null ? null : ((v0)s0.getOrNull(list0, v));
            if((v00 == null || set0 == null || !set0.contains(v00)) && !e00.isStarProjection() && !s0.contains(linkedHashSet0, e00.getType().getConstructor().getDeclarationDescriptor()) && !A.areEqual(e00.getType().getConstructor(), l1.getConstructor())) {
                L l2 = e00.getType();
                A.checkNotNullExpressionValue(l2, "argument.type");
                TypeUtilsKt.b(l2, l1, linkedHashSet0, set0);
            }
            ++v;
        }
    }

    public static final boolean contains(L l0, l l1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "predicate");
        return R0.contains(l0, l1);
    }

    public static final boolean containsTypeAliasParameters(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return TypeUtilsKt.contains(l0, kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1();
            }

            public kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1() {
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                A.checkNotNullParameter(u00, "it");
                h h0 = u00.getConstructor().getDeclarationDescriptor();
                return h0 == null ? false : Boolean.valueOf(TypeUtilsKt.isTypeAliasParameter(h0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        }

    }

    public static final boolean containsTypeParameter(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return R0.contains(l0, kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeParameter.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeParameter.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeParameter.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeParameter.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeParameter.1();
            }

            public kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeParameter.1() {
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                return Boolean.valueOf(R0.isTypeParameter(u00));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        }

    }

    public static final E0 createProjection(L l0, Variance variance0, v0 v00) {
        A.checkNotNullParameter(l0, "type");
        A.checkNotNullParameter(variance0, "projectionKind");
        if((v00 == null ? null : v00.getVariance()) == variance0) {
            variance0 = Variance.INVARIANT;
        }
        return new G0(variance0, l0);
    }

    public static final Set extractTypeParametersFromUpperBounds(L l0, Set set0) {
        A.checkNotNullParameter(l0, "<this>");
        Set set1 = new LinkedHashSet();
        TypeUtilsKt.b(l0, l0, ((LinkedHashSet)set1), set0);
        return set1;
    }

    public static final n getBuiltIns(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        n n0 = l0.getConstructor().getBuiltIns();
        A.checkNotNullExpressionValue(n0, "constructor.builtIns");
        return n0;
    }

    public static final L getRepresentativeUpperBound(v0 v00) {
        Object object0;
        A.checkNotNullParameter(v00, "<this>");
        List list0 = v00.getUpperBounds();
        A.checkNotNullExpressionValue(list0, "upperBounds");
        list0.isEmpty();
        List list1 = v00.getUpperBounds();
        A.checkNotNullExpressionValue(list1, "upperBounds");
        Iterator iterator0 = list1.iterator();
        while(true) {
            object0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object1 = iterator0.next();
            h h0 = ((L)object1).getConstructor().getDeclarationDescriptor();
            if(h0 instanceof f) {
                object0 = (f)h0;
            }
            if(object0 != null && ((f)object0).getKind() != ClassKind.INTERFACE && ((f)object0).getKind() != ClassKind.ANNOTATION_CLASS) {
                object0 = object1;
                break;
            }
        }
        if(((L)object0) == null) {
            List list2 = v00.getUpperBounds();
            A.checkNotNullExpressionValue(list2, "upperBounds");
            Object object2 = s0.first(list2);
            A.checkNotNullExpressionValue(object2, "upperBounds.first()");
            return (L)object2;
        }
        return (L)object0;
    }

    public static final boolean hasTypeParameterRecursiveBounds(v0 v00) {
        A.checkNotNullParameter(v00, "typeParameter");
        return TypeUtilsKt.hasTypeParameterRecursiveBounds$default(v00, null, null, 6, null);
    }

    public static final boolean hasTypeParameterRecursiveBounds(v0 v00, x0 x00, Set set0) {
        A.checkNotNullParameter(v00, "typeParameter");
        List list0 = v00.getUpperBounds();
        A.checkNotNullExpressionValue(list0, "typeParameter.upperBounds");
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
            for(Object object0: list0) {
                A.checkNotNullExpressionValue(((L)object0), "upperBound");
                if(TypeUtilsKt.a(((L)object0), v00.getDefaultType().getConstructor(), set0) && (x00 == null || A.areEqual(((L)object0).getConstructor(), x00))) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public static boolean hasTypeParameterRecursiveBounds$default(v0 v00, x0 x00, Set set0, int v, Object object0) {
        if((v & 2) != 0) {
            x00 = null;
        }
        if((v & 4) != 0) {
            set0 = null;
        }
        return TypeUtilsKt.hasTypeParameterRecursiveBounds(v00, x00, set0);
    }

    public static final boolean isBoolean(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return n.isBoolean(l0);
    }

    public static final boolean isNothing(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return n.isNothing(l0);
    }

    public static final boolean isStubType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return l0 instanceof kotlin.reflect.jvm.internal.impl.types.f || l0 instanceof s && ((s)l0).getOriginal() instanceof kotlin.reflect.jvm.internal.impl.types.f;
    }

    public static final boolean isStubTypeForBuilderInference(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return l0 instanceof b0 || l0 instanceof s && ((s)l0).getOriginal() instanceof b0;
    }

    public static final boolean isSubtypeOf(L l0, L l1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "superType");
        return ((q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).isSubtypeOf(l0, l1);
    }

    public static final boolean isTypeAliasParameter(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return h0 instanceof v0 && ((v0)h0).getContainingDeclaration() instanceof u0;
    }

    public static final boolean isTypeParameter(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return R0.isTypeParameter(l0);
    }

    public static final boolean isUnresolvedType(L l0) {
        A.checkNotNullParameter(l0, "type");
        return l0 instanceof g && ((g)l0).getKind().isUnresolved();
    }

    public static final L makeNotNullable(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        L l1 = R0.makeNotNullable(l0);
        A.checkNotNullExpressionValue(l1, "makeNotNullable(this)");
        return l1;
    }

    public static final L makeNullable(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        L l1 = R0.makeNullable(l0);
        A.checkNotNullExpressionValue(l1, "makeNullable(this)");
        return l1;
    }

    public static final L replaceAnnotations(L l0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(i0, "newAnnotations");
        return l0.getAnnotations().isEmpty() && i0.isEmpty() ? l0 : l0.unwrap().replaceAttributes(n0.replaceAnnotations(l0.getAttributes(), i0));
    }

    public static final L replaceArgumentsWithStarProjections(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        U0 u00 = l0.unwrap();
        if(u00 instanceof E) {
            T t0 = ((E)u00).getLowerBound();
            if(!t0.getConstructor().getParameters().isEmpty() && t0.getConstructor().getDeclarationDescriptor() != null) {
                List list0 = t0.getConstructor().getParameters();
                A.checkNotNullExpressionValue(list0, "constructor.parameters");
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    arrayList0.add(new StarProjectionImpl(((v0)object0)));
                }
                t0 = L0.replace$default(t0, arrayList0, null, 2, null);
            }
            T t1 = ((E)u00).getUpperBound();
            if(!t1.getConstructor().getParameters().isEmpty() && t1.getConstructor().getDeclarationDescriptor() != null) {
                List list1 = t1.getConstructor().getParameters();
                A.checkNotNullExpressionValue(list1, "constructor.parameters");
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
                for(Object object1: list1) {
                    arrayList1.add(new StarProjectionImpl(((v0)object1)));
                }
                t1 = L0.replace$default(t1, arrayList1, null, 2, null);
            }
            return T0.inheritEnhancement(KotlinTypeFactory.flexibleType(t0, t1), u00);
        }
        if(!(u00 instanceof T)) {
            throw new NoWhenBranchMatchedException();
        }
        U0 u01 = (T)u00;
        if(!u01.getConstructor().getParameters().isEmpty() && u01.getConstructor().getDeclarationDescriptor() != null) {
            List list2 = u01.getConstructor().getParameters();
            A.checkNotNullExpressionValue(list2, "constructor.parameters");
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
            for(Object object2: list2) {
                arrayList2.add(new StarProjectionImpl(((v0)object2)));
            }
            u01 = L0.replace$default(((T)u01), arrayList2, null, 2, null);
        }
        return T0.inheritEnhancement(u01, u00);
    }

    public static final boolean requiresTypeAliasExpansion(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return TypeUtilsKt.contains(l0, kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1();
            }

            public kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1() {
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                A.checkNotNullParameter(u00, "it");
                h h0 = u00.getConstructor().getDeclarationDescriptor();
                return Boolean.valueOf(h0 != null && (h0 instanceof u0 || h0 instanceof v0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        }

    }

    public static final boolean shouldBeUpdated(L l0) {
        return l0 == null || TypeUtilsKt.contains(l0, kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1();
            }

            public kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1() {
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                A.checkNotNullParameter(u00, "it");
                if(!(u00 instanceof b0)) {
                    u00.getConstructor();
                    return N.isError(u00);
                }
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        }

    }
}

