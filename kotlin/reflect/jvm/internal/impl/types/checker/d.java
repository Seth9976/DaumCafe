package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.types.P0;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.v0;
import x8.a;
import x8.b;
import x8.c;
import x8.e;
import x8.g;
import x8.h;
import x8.i;
import x8.j;
import x8.k;
import x8.l;
import x8.m;
import x8.r;
import x8.t;

public interface d extends P0, r {
    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean areEqualTypeConstructors(l arg1, l arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    int argumentsCount(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    j asArgumentList(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    b asCapturedType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    c asDefinitelyNotNullType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    x8.d asDynamicType(e arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    e asFlexibleType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    h asRawType(e arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i asSimpleType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    k asTypeArgument(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i captureFromArguments(i arg1, CaptureStatus arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    CaptureStatus captureStatus(b arg1);

    g createFlexibleType(i arg1, i arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    List fastCorrespondingSupertypes(i arg1, l arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    k get(j arg1, int arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    k getArgument(g arg1, int arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    k getArgumentOrNull(i arg1, int arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    List getArguments(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    f getClassFqNameUnsafe(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    m getParameter(l arg1, int arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    List getParameters(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    PrimitiveType getPrimitiveArrayType(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    PrimitiveType getPrimitiveType(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    g getRepresentativeUpperBound(m arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    g getType(k arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    m getTypeParameter(t arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    m getTypeParameterClassifier(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    g getUnsubstitutedUnderlyingType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    List getUpperBounds(m arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    TypeVariance getVariance(k arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    TypeVariance getVariance(m arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    boolean hasAnnotation(g arg1, kotlin.reflect.jvm.internal.impl.name.d arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean hasFlexibleNullability(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean hasRecursiveBounds(m arg1, l arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean identicalArguments(i arg1, i arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    g intersectTypes(List arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isAnyConstructor(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isCapturedType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isClassType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isClassTypeConstructor(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isCommonFinalClassConstructor(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isDefinitelyNotNullType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isDenotable(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isDynamic(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isError(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    boolean isInlineClass(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isIntegerLiteralType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isIntegerLiteralTypeConstructor(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isIntersection(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isMarkedNullable(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isMarkedNullable(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isNotNullTypeParameter(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isNothing(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isNothingConstructor(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isNullableType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isOldCapturedType(b arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isPrimitiveType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isProjectionNotNull(b arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isSingleClassifierType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isStarProjection(k arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isStubType(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isStubTypeForBuilderInference(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    boolean isTypeVariableType(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    boolean isUnderKotlinPackage(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i lowerBound(e arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i lowerBoundIfFlexible(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    g lowerType(b arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    g makeDefinitelyNotNullOrNotNull(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0
    g makeNullable(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i original(c arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i originalIfDefinitelyNotNullable(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    int parametersCount(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    Collection possibleIntegerTypes(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    k projection(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    int size(j arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    v0 substitutionSupertypePolicy(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    Collection supertypes(l arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    a typeConstructor(b arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    l typeConstructor(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    l typeConstructor(i arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i upperBound(e arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i upperBoundIfFlexible(g arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    g withNullability(g arg1, boolean arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.types.P0, x8.r
    i withNullability(i arg1, boolean arg2);
}

