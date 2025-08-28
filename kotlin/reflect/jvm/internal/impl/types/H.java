package kotlin.reflect.jvm.internal.impl.types;

import com.google.common.base.z;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.p;
import x8.b;
import x8.c;
import x8.f;
import x8.g;
import x8.i;
import x8.j;
import x8.k;
import x8.l;
import x8.m;
import x8.o;

public final class h {
    public static final h INSTANCE;
    public static boolean RUN_SLOW_ASSERTIONS;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final boolean a(o o0, i i0) {
        if(!o0.isIntegerLiteralType(i0)) {
            if(i0 instanceof b) {
                k k0 = o0.projection(o0.typeConstructor(((b)i0)));
                return !o0.isStarProjection(k0) && o0.isIntegerLiteralType(o0.upperBoundIfFlexible(o0.getType(k0)));
            }
            return false;
        }
        return true;
    }

    public static final boolean b(o o0, w0 w00, i i0, i i1, boolean z) {
        Iterable iterable0 = o0.possibleIntegerTypes(i0);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(A.areEqual(o0.typeConstructor(((g)object0)), o0.typeConstructor(i1)) || z && h.isSubtypeOf$default(h.INSTANCE, w00, i1, ((g)object0), false, 8, null)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public static List c(w0 w00, i i0, l l0) {
        v0 v00;
        o o0 = w00.getTypeSystemContext();
        List list0 = o0.fastCorrespondingSupertypes(i0, l0);
        if(list0 != null) {
            return list0;
        }
        if(!o0.isClassTypeConstructor(l0) && o0.isClassType(i0)) {
            return h0.emptyList();
        }
        if(o0.isCommonFinalClassConstructor(l0)) {
            if(o0.areEqualTypeConstructors(o0.typeConstructor(i0), l0)) {
                i i1 = o0.captureFromArguments(i0, CaptureStatus.FOR_SUBTYPING);
                if(i1 != null) {
                    i0 = i1;
                }
                return f0.listOf(i0);
            }
            return h0.emptyList();
        }
        List list1 = new p();
        w00.initialize();
        ArrayDeque arrayDeque0 = w00.getSupertypesDeque();
        A.checkNotNull(arrayDeque0);
        Set set0 = w00.getSupertypesSet();
        A.checkNotNull(set0);
        arrayDeque0.push(i0);
        while(!arrayDeque0.isEmpty()) {
            if(set0.size() <= 1000) {
                i i2 = (i)arrayDeque0.pop();
                A.checkNotNullExpressionValue(i2, "current");
                if(!set0.add(i2)) {
                    continue;
                }
                i i3 = o0.captureFromArguments(i2, CaptureStatus.FOR_SUBTYPING);
                if(i3 == null) {
                    i3 = i2;
                }
                if(o0.areEqualTypeConstructors(o0.typeConstructor(i3), l0)) {
                    list1.add(i3);
                    v00 = t0.INSTANCE;
                }
                else if(o0.argumentsCount(i3) == 0) {
                    v00 = s0.INSTANCE;
                }
                else {
                    v00 = w00.getTypeSystemContext().substitutionSupertypePolicy(i3);
                }
                if(A.areEqual(v00, t0.INSTANCE)) {
                    v00 = null;
                }
                if(v00 == null) {
                    continue;
                }
                o o1 = w00.getTypeSystemContext();
                for(Object object0: o1.supertypes(o1.typeConstructor(i2))) {
                    arrayDeque0.add(v00.transformType(w00, ((g)object0)));
                }
                continue;
            }
            StringBuilder stringBuilder0 = z.o("Too many supertypes for type: ", i0, ". Supertypes = ");
            stringBuilder0.append(kotlin.collections.s0.joinToString$default(set0, null, null, null, 0, null, null, 0x3F, null));
            throw new IllegalStateException(stringBuilder0.toString().toString());
        }
        w00.clear();
        return list1;
    }

    public static List d(w0 w00, i i0, l l0) {
        List list0 = h.c(w00, i0, l0);
        o o0 = w00.getTypeSystemContext();
        if(list0.size() >= 2) {
            ArrayList arrayList0 = new ArrayList();
            Iterator iterator0 = list0.iterator();
        label_5:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                j j0 = o0.asArgumentList(((i)object0));
                int v = o0.size(j0);
                int v1 = 0;
                while(v1 < v) {
                    if(o0.asFlexibleType(o0.getType(o0.get(j0, v1))) != null) {
                        continue label_5;
                    }
                    ++v1;
                }
                arrayList0.add(object0);
            }
            if(!arrayList0.isEmpty()) {
                return arrayList0;
            }
        }
        return list0;
    }

    public static m e(o o0, g g0, i i0) {
        int v = o0.argumentsCount(g0);
        for(int v1 = 0; true; ++v1) {
            k k0 = null;
            if(v1 >= v) {
                break;
            }
            k k1 = o0.getArgument(g0, v1);
            if(!o0.isStarProjection(k1)) {
                k0 = k1;
            }
            if(k0 != null) {
                g g1 = o0.getType(k0);
                if(g1 != null) {
                    boolean z = o0.isCapturedType(o0.originalIfDefinitelyNotNullable(o0.lowerBoundIfFlexible(g1))) && o0.isCapturedType(o0.originalIfDefinitelyNotNullable(o0.lowerBoundIfFlexible(i0)));
                    if(A.areEqual(g1, i0) || z && A.areEqual(o0.typeConstructor(g1), o0.typeConstructor(i0))) {
                        return o0.getParameter(o0.typeConstructor(g0), v1);
                    }
                    m m0 = h.e(o0, g1, i0);
                    if(m0 != null) {
                        return m0;
                    }
                }
            }
        }
        return null;
    }

    public final TypeVariance effectiveVariance(TypeVariance typeVariance0, TypeVariance typeVariance1) {
        A.checkNotNullParameter(typeVariance0, "declared");
        A.checkNotNullParameter(typeVariance1, "useSite");
        TypeVariance typeVariance2 = TypeVariance.INV;
        if(typeVariance0 == typeVariance2) {
            return typeVariance1;
        }
        if(typeVariance1 == typeVariance2) {
            return typeVariance0;
        }
        return typeVariance0 == typeVariance1 ? typeVariance0 : null;
    }

    public final boolean equalTypes(w0 w00, g g0, g g1) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(g0, "a");
        A.checkNotNullParameter(g1, "b");
        o o0 = w00.getTypeSystemContext();
        if(g0 == g1) {
            return true;
        }
        h h0 = h.INSTANCE;
        h0.getClass();
        if(h.f(o0, g0) && h.f(o0, g1)) {
            g g2 = w00.prepareType(w00.refineType(g0));
            g g3 = w00.prepareType(w00.refineType(g1));
            i i0 = o0.lowerBoundIfFlexible(g2);
            if(!o0.areEqualTypeConstructors(o0.typeConstructor(g2), o0.typeConstructor(g3))) {
                return false;
            }
            return o0.argumentsCount(i0) == 0 ? o0.hasFlexibleNullability(g2) || o0.hasFlexibleNullability(g3) || o0.isMarkedNullable(i0) == o0.isMarkedNullable(o0.lowerBoundIfFlexible(g3)) : h.isSubtypeOf$default(h0, w00, g0, g1, false, 8, null) && h.isSubtypeOf$default(h0, w00, g1, g0, false, 8, null);
        }
        return h.isSubtypeOf$default(h0, w00, g0, g1, false, 8, null) && h.isSubtypeOf$default(h0, w00, g1, g0, false, 8, null);
    }

    // 去混淆评级： 中等(50)
    public static boolean f(o o0, g g0) {
        return o0.isDenotable(o0.typeConstructor(g0)) && !o0.isDynamic(g0) && !o0.isDefinitelyNotNullType(g0) && !o0.isNotNullTypeParameter(g0) && A.areEqual(o0.typeConstructor(o0.lowerBoundIfFlexible(g0)), o0.typeConstructor(o0.upperBoundIfFlexible(g0)));
    }

    public final List findCorrespondingSupertypes(w0 w00, i i0, l l0) {
        t0 t00;
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(i0, "subType");
        A.checkNotNullParameter(l0, "superConstructor");
        o o0 = w00.getTypeSystemContext();
        if(o0.isClassType(i0)) {
            h.INSTANCE.getClass();
            return h.d(w00, i0, l0);
        }
        if(!o0.isClassTypeConstructor(l0) && !o0.isIntegerLiteralTypeConstructor(l0)) {
            h.INSTANCE.getClass();
            return h.c(w00, i0, l0);
        }
        p p0 = new p();
        w00.initialize();
        ArrayDeque arrayDeque0 = w00.getSupertypesDeque();
        A.checkNotNull(arrayDeque0);
        Set set0 = w00.getSupertypesSet();
        A.checkNotNull(set0);
        arrayDeque0.push(i0);
        while(!arrayDeque0.isEmpty()) {
            if(set0.size() <= 1000) {
                i i1 = (i)arrayDeque0.pop();
                A.checkNotNullExpressionValue(i1, "current");
                if(!set0.add(i1)) {
                    continue;
                }
                if(o0.isClassType(i1)) {
                    p0.add(i1);
                    t00 = t0.INSTANCE;
                }
                else {
                    t00 = s0.INSTANCE;
                }
                if(A.areEqual(t00, t0.INSTANCE)) {
                    t00 = null;
                }
                if(t00 == null) {
                    continue;
                }
                o o1 = w00.getTypeSystemContext();
                for(Object object0: o1.supertypes(o1.typeConstructor(i1))) {
                    arrayDeque0.add(t00.transformType(w00, ((g)object0)));
                }
                continue;
            }
            StringBuilder stringBuilder0 = z.o("Too many supertypes for type: ", i0, ". Supertypes = ");
            stringBuilder0.append(kotlin.collections.s0.joinToString$default(set0, null, null, null, 0, null, null, 0x3F, null));
            throw new IllegalStateException(stringBuilder0.toString().toString());
        }
        w00.clear();
        List list0 = new ArrayList();
        for(Object object1: p0) {
            A.checkNotNullExpressionValue(((i)object1), "it");
            h.INSTANCE.getClass();
            n0.addAll(list0, h.d(w00, ((i)object1), l0));
        }
        return list0;
    }

    public static void g(o o0, g g0, g g1) {
        i i0 = o0.asSimpleType(g0);
        if(!(i0 instanceof b) || o0.isOldCapturedType(((b)i0)) || !o0.isStarProjection(o0.projection(o0.typeConstructor(((b)i0)))) || o0.captureStatus(((b)i0)) != CaptureStatus.FOR_SUBTYPING) {
            return;
        }
        o0.typeConstructor(g1);
    }

    public final boolean isSubtypeForSameConstructor(w0 w00, j j0, i i0) {
        boolean z;
        A.checkNotNullParameter(w00, "<this>");
        A.checkNotNullParameter(j0, "capturedSubArguments");
        A.checkNotNullParameter(i0, "superType");
        o o0 = w00.getTypeSystemContext();
        l l0 = o0.typeConstructor(i0);
        int v = o0.size(j0);
        int v1 = o0.parametersCount(l0);
        if(v == v1 && v == o0.argumentsCount(i0)) {
            for(int v2 = 0; v2 < v1; ++v2) {
                k k0 = o0.getArgument(i0, v2);
                if(!o0.isStarProjection(k0)) {
                    g g0 = o0.getType(k0);
                    k k1 = o0.get(j0, v2);
                    o0.getVariance(k1);
                    TypeVariance typeVariance0 = TypeVariance.INV;
                    g g1 = o0.getType(k1);
                    h h0 = h.INSTANCE;
                    TypeVariance typeVariance1 = h0.effectiveVariance(o0.getVariance(o0.getParameter(l0, v2)), o0.getVariance(k0));
                    if(typeVariance1 == null) {
                        return w00.isErrorTypeEqualsToAnything();
                    }
                    if(typeVariance1 == typeVariance0) {
                        h.g(o0, g1, g0);
                        h.g(o0, g0, g1);
                    }
                    if(w00.g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + g1).toString());
                    }
                    ++w00.g;
                    switch(kotlin.reflect.jvm.internal.impl.types.g.$EnumSwitchMapping$0[typeVariance1.ordinal()]) {
                        case 1: {
                            z = h0.equalTypes(w00, g1, g0);
                            break;
                        }
                        case 2: {
                            z = h.isSubtypeOf$default(h0, w00, g1, g0, false, 8, null);
                            break;
                        }
                        case 3: {
                            z = h.isSubtypeOf$default(h0, w00, g0, g1, false, 8, null);
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    --w00.g;
                    if(!z) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean isSubtypeOf(w0 w00, g g0, g g1) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(g0, "subType");
        A.checkNotNullParameter(g1, "superType");
        return h.isSubtypeOf$default(this, w00, g0, g1, false, 8, null);
    }

    public final boolean isSubtypeOf(w0 w00, g g0, g g1, boolean z) {
        Boolean boolean2;
        o o2;
        i i4;
        Boolean boolean0;
        i i3;
        i i2;
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(g0, "subType");
        A.checkNotNullParameter(g1, "superType");
        if(g0 == g1) {
            return true;
        }
        if(!w00.customIsSubtypeOf(g0, g1)) {
            return false;
        }
        o o0 = w00.getTypeSystemContext();
        g g2 = w00.prepareType(w00.refineType(g0));
        g g3 = w00.prepareType(w00.refineType(g1));
        h h0 = h.INSTANCE;
        i i0 = o0.lowerBoundIfFlexible(g2);
        i i1 = o0.upperBoundIfFlexible(g3);
        h0.getClass();
        o o1 = w00.getTypeSystemContext();
        if(o1.isError(i0) || o1.isError(i1)) {
            if(w00.isErrorTypeEqualsToAnything()) {
                boolean0 = Boolean.TRUE;
            }
            else if(!o1.isMarkedNullable(i0) || o1.isMarkedNullable(i1)) {
                i i5 = o1.withNullability(i0, false);
                i i6 = o1.withNullability(i1, false);
                boolean0 = Boolean.valueOf(d.INSTANCE.strictEqualTypes(o1, i5, i6));
            }
            else {
                boolean0 = Boolean.FALSE;
            }
        }
        else if(o1.isStubTypeForBuilderInference(i0) && o1.isStubTypeForBuilderInference(i1)) {
            c c0 = o1.asDefinitelyNotNullType(i0);
            if(c0 == null) {
                i2 = i0;
            }
            else {
                i2 = o1.original(c0);
                if(i2 == null) {
                    i2 = i0;
                }
            }
            c c1 = o1.asDefinitelyNotNullType(i1);
            if(c1 == null) {
                i3 = i1;
            }
            else {
                i3 = o1.original(c1);
                if(i3 == null) {
                    i3 = i1;
                }
            }
            boolean0 = Boolean.valueOf(o1.typeConstructor(i2) == o1.typeConstructor(i3) && (o1.isDefinitelyNotNullType(i0) || !o1.isDefinitelyNotNullType(i1)) && (!o1.isMarkedNullable(i0) || o1.isMarkedNullable(i1)) || w00.isStubTypeEqualsToAnything());
        }
        else if(o1.isStubType(i0) || o1.isStubType(i1)) {
            boolean0 = Boolean.valueOf(w00.isStubTypeEqualsToAnything());
        }
        else {
            c c2 = o1.asDefinitelyNotNullType(i1);
            if(c2 == null) {
                i4 = i1;
            }
            else {
                i4 = o1.original(c2);
                if(i4 == null) {
                    i4 = i1;
                }
            }
            b b0 = o1.asCapturedType(i4);
            g g4 = b0 == null ? null : o1.lowerType(b0);
            if(b0 == null || g4 == null) {
                o2 = o1;
            label_59:
                l l0 = o2.typeConstructor(i1);
                if(o2.isIntersection(l0)) {
                    boolean z1 = true;
                    o2.isMarkedNullable(i1);
                    Iterable iterable0 = o2.supertypes(l0);
                    if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                        for(Object object0: iterable0) {
                            if(!h.isSubtypeOf$default(h.INSTANCE, w00, i0, ((g)object0), false, 8, null)) {
                                z1 = false;
                                break;
                            }
                        }
                    }
                    boolean0 = Boolean.valueOf(z1);
                }
                else {
                    l l1 = o2.typeConstructor(i0);
                    if(i0 instanceof b) {
                    label_83:
                        h.INSTANCE.getClass();
                        m m0 = h.e(w00.getTypeSystemContext(), i1, i0);
                        boolean0 = m0 == null || !o2.hasRecursiveBounds(m0, o2.typeConstructor(i1)) ? null : Boolean.TRUE;
                    }
                    else {
                        if(o2.isIntersection(l1)) {
                            Iterable iterable1 = o2.supertypes(l1);
                            if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                                Iterator iterator1 = iterable1.iterator();
                                while(true) {
                                    if(!iterator1.hasNext()) {
                                        break;
                                    }
                                    Object object1 = iterator1.next();
                                    if(!(((g)object1) instanceof b)) {
                                        boolean0 = null;
                                        goto label_101;
                                    }
                                }
                            }
                        }
                        else {
                            boolean0 = null;
                            goto label_101;
                        }
                        goto label_83;
                    }
                }
            }
            else {
                if(o1.isMarkedNullable(i1)) {
                    g4 = o1.withNullability(g4, true);
                }
                else if(o1.isDefinitelyNotNullType(i1)) {
                    g4 = o1.makeDefinitelyNotNullOrNotNull(g4);
                }
                switch(kotlin.reflect.jvm.internal.impl.types.g.$EnumSwitchMapping$1[w00.getLowerCapturedTypePolicy(i0, b0).ordinal()]) {
                    case 1: {
                        boolean0 = Boolean.valueOf(h.isSubtypeOf$default(h0, w00, i0, g4, false, 8, null));
                        break;
                    }
                    case 2: {
                        o2 = o1;
                        if(h.isSubtypeOf$default(h0, w00, i0, g4, false, 8, null)) {
                            boolean0 = Boolean.TRUE;
                        }
                        else {
                            goto label_59;
                        }
                        break;
                    }
                    default: {
                        o2 = o1;
                        goto label_59;
                    }
                }
            }
        }
    label_101:
        if(boolean0 != null) {
            w00.addSubtypeConstraint(g2, g3, z);
            return boolean0.booleanValue();
        }
        Boolean boolean1 = w00.addSubtypeConstraint(g2, g3, z);
        if(boolean1 != null) {
            return boolean1.booleanValue();
        }
        i i7 = o0.lowerBoundIfFlexible(g2);
        i i8 = o0.upperBoundIfFlexible(g3);
        h.INSTANCE.getClass();
        o o3 = w00.getTypeSystemContext();
        if(h.RUN_SLOW_ASSERTIONS) {
            if(!o3.isSingleClassifierType(i7) && !o3.isIntersection(o3.typeConstructor(i7))) {
                w00.isAllowedTypeVariable(i7);
            }
            if(!o3.isSingleClassifierType(i8)) {
                w00.isAllowedTypeVariable(i8);
            }
        }
        if(!kotlin.reflect.jvm.internal.impl.types.c.INSTANCE.isPossibleSubtype(w00, i7, i8)) {
            return false;
        }
        i i9 = o3.lowerBoundIfFlexible(i7);
        i i10 = o3.upperBoundIfFlexible(i8);
        o o4 = w00.getTypeSystemContext();
        if(!o4.isIntegerLiteralType(i9) && !o4.isIntegerLiteralType(i10)) {
        label_146:
            boolean2 = null;
        }
        else if(h.a(o4, i9) && h.a(o4, i10)) {
            boolean2 = Boolean.TRUE;
        }
        else if(!o4.isIntegerLiteralType(i9)) {
            if(o4.isIntegerLiteralType(i10)) {
                l l2 = o4.typeConstructor(i9);
                if(l2 instanceof f) {
                    Iterable iterable2 = o4.supertypes(l2);
                    if(!(iterable2 instanceof Collection) || !((Collection)iterable2).isEmpty()) {
                        for(Object object2: iterable2) {
                            i i11 = o4.asSimpleType(((g)object2));
                            if(i11 == null || !o4.isIntegerLiteralType(i11)) {
                                continue;
                            }
                            boolean2 = Boolean.TRUE;
                            goto label_147;
                        }
                    }
                }
                boolean2 = h.b(o4, w00, i10, i9, true) ? Boolean.TRUE : null;
            }
            else {
                goto label_146;
            }
        }
        else if(h.b(o4, w00, i9, i10, false)) {
            boolean2 = Boolean.TRUE;
        }
        else {
            goto label_146;
        }
    label_147:
        if(boolean2 != null) {
            w0.addSubtypeConstraint$default(w00, i7, i8, false, 4, null);
            return boolean2.booleanValue();
        }
        l l3 = o3.typeConstructor(i8);
        if((!o3.areEqualTypeConstructors(o3.typeConstructor(i7), l3) || o3.parametersCount(l3) != 0) && !o3.isAnyConstructor(o3.typeConstructor(i8))) {
            Iterable iterable3 = h.INSTANCE.findCorrespondingSupertypes(w00, i7, l3);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable3, 10));
            for(Object object3: iterable3) {
                i i12 = (i)object3;
                i i13 = o3.asSimpleType(w00.prepareType(i12));
                if(i13 != null) {
                    i12 = i13;
                }
                arrayList0.add(i12);
            }
            switch(arrayList0.size()) {
                case 0: {
                    h.INSTANCE.getClass();
                    o o5 = w00.getTypeSystemContext();
                    l l4 = o5.typeConstructor(i7);
                    if(o5.isClassTypeConstructor(l4)) {
                        return o5.isNothingConstructor(l4);
                    }
                    if(!o5.isNothingConstructor(o5.typeConstructor(i7))) {
                        w00.initialize();
                        ArrayDeque arrayDeque0 = w00.getSupertypesDeque();
                        A.checkNotNull(arrayDeque0);
                        Set set0 = w00.getSupertypesSet();
                        A.checkNotNull(set0);
                        arrayDeque0.push(i7);
                        while(!arrayDeque0.isEmpty()) {
                            if(set0.size() <= 1000) {
                                i i15 = (i)arrayDeque0.pop();
                                A.checkNotNullExpressionValue(i15, "current");
                                if(!set0.add(i15)) {
                                    continue;
                                }
                                t0 t00 = o5.isClassType(i15) ? t0.INSTANCE : s0.INSTANCE;
                                if(A.areEqual(t00, t0.INSTANCE)) {
                                    t00 = null;
                                }
                                if(t00 == null) {
                                    continue;
                                }
                                o o6 = w00.getTypeSystemContext();
                                for(Object object5: o6.supertypes(o6.typeConstructor(i15))) {
                                    i i16 = t00.transformType(w00, ((g)object5));
                                    if(o5.isNothingConstructor(o5.typeConstructor(i16))) {
                                        w00.clear();
                                        return true;
                                    }
                                    arrayDeque0.add(i16);
                                }
                                continue;
                            }
                            StringBuilder stringBuilder0 = z.o("Too many supertypes for type: ", i7, ". Supertypes = ");
                            stringBuilder0.append(kotlin.collections.s0.joinToString$default(set0, null, null, null, 0, null, null, 0x3F, null));
                            throw new IllegalStateException(stringBuilder0.toString().toString());
                        }
                        w00.clear();
                        return false;
                    }
                    break;
                }
                case 1: {
                    j j0 = o3.asArgumentList(((i)kotlin.collections.s0.first(arrayList0)));
                    return h.INSTANCE.isSubtypeForSameConstructor(w00, j0, i8);
                }
                default: {
                    ArgumentList argumentList0 = new ArgumentList(o3.parametersCount(l3));
                    int v = o3.parametersCount(l3);
                    boolean z2 = false;
                    for(int v1 = 0; v1 < v; ++v1) {
                        z2 = z2 || o3.getVariance(o3.getParameter(l3, v1)) != TypeVariance.OUT;
                        if(!z2) {
                            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                            for(Object object4: arrayList0) {
                                i i14 = (i)object4;
                                k k0 = o3.getArgumentOrNull(i14, v1);
                                if(k0 == null) {
                                    throw new IllegalStateException(("Incorrect type: " + i14 + ", subType: " + i7 + ", superType: " + i8).toString());
                                }
                                if(o3.getVariance(k0) != TypeVariance.INV) {
                                    k0 = null;
                                }
                                if(k0 == null) {
                                    throw new IllegalStateException(("Incorrect type: " + i14 + ", subType: " + i7 + ", superType: " + i8).toString());
                                }
                                g g5 = o3.getType(k0);
                                if(g5 == null) {
                                    throw new IllegalStateException(("Incorrect type: " + i14 + ", subType: " + i7 + ", superType: " + i8).toString());
                                }
                                arrayList1.add(g5);
                            }
                            argumentList0.add(o3.asTypeArgument(o3.intersectTypes(arrayList1)));
                        }
                    }
                    return !z2 && h.INSTANCE.isSubtypeForSameConstructor(w00, argumentList0, i8) ? true : w00.runForkingPoint(new AbstractTypeChecker.isSubtypeOfForSingleClassifierType.1.4(arrayList0, w00, o3, i8));
                }
            }
        }
        return true;
    }

    public static boolean isSubtypeOf$default(h h0, w0 w00, g g0, g g1, boolean z, int v, Object object0) {
        if((v & 8) != 0) {
            z = false;
        }
        return h0.isSubtypeOf(w00, g0, g1, z);
    }
}

